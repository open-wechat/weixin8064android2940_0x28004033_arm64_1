package com.tencent.mm.plugin.qqmail.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import bh3.a0;
import bh3.b0;
import bh3.c0;
import bh3.d0;
import bh3.i0;
import bh3.j0;
import bh3.k;
import bh3.k0;
import bh3.l;
import bh3.l0;
import bh3.m;
import bh3.m0;
import bh3.m3;
import bh3.n;
import bh3.o0;
import bh3.p;
import bh3.s1;
import bh3.v;
import bv4.n0;
import co.a;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.p0;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.xweb.z0;
import i70.e;
import j70.o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oa.b;
import p55.d;
import rg0.j1;
import tw4.d5;
import tw4.e1;
import ug3.s;
import xb0.f4;
import xg3.i;
import xg3.j;
import xg3.q0;
import xg3.t;
import xg3.u;
import xg3.v0;
import xg3.y;
import xg3.z;
import yb0.l3;

@d(0)
/* loaded from: classes6.dex */
public class ComposeUI extends MMActivity implements u0 {

    /* renamed from: p1 */
    public static List f145617p1;
    public r3 B;
    public String D;
    public String E;
    public d5 F;
    public String Q;
    public List R;
    public List S;
    public final String T;
    public final String U;
    public final String V;
    public boolean W;
    public final e4 X;
    public final e4 Y;
    public final y Z;

    /* renamed from: e */
    public ScrollView f145619e;

    /* renamed from: f */
    public MailAddrsViewControl f145620f;

    /* renamed from: g */
    public ImageView f145621g;

    /* renamed from: h */
    public LinearLayout f145622h;

    /* renamed from: i */
    public LinearLayout f145623i;

    /* renamed from: l1 */
    public final View.OnClickListener f145624l1;

    /* renamed from: m */
    public MailAddrsViewControl f145625m;

    /* renamed from: n */
    public ImageView f145626n;

    /* renamed from: o */
    public LinearLayout f145627o;

    /* renamed from: p */
    public MailAddrsViewControl f145628p;

    /* renamed from: p0 */
    public final View.OnClickListener f145629p0;

    /* renamed from: q */
    public ImageView f145630q;

    /* renamed from: r */
    public EditText f145631r;

    /* renamed from: s */
    public LinearLayout f145632s;

    /* renamed from: t */
    public TextView f145633t;

    /* renamed from: u */
    public ImageView f145634u;

    /* renamed from: v */
    public LinearLayout f145635v;

    /* renamed from: w */
    public EditText f145636w;

    /* renamed from: x */
    public MMWebView f145637x;

    /* renamed from: x0 */
    public final View.OnClickListener f145638x0;

    /* renamed from: y */
    public z f145639y;

    /* renamed from: y0 */
    public final MenuItem.OnMenuItemClickListener f145640y0;

    /* renamed from: z */
    public s1 f145641z;
    public final m3 A = new m3(this);
    public int C = 1;
    public final boolean G = true;
    public final boolean H = true;
    public final String I = "(function() { \nvar imgList = document.getElementsByTagName('img');var result = ''; \nfor (var i = 0; i < imgList.length; i++) {var img = imgList[i];var info = img.id + '@@' + img.src;result += info + '&&'}return result;})()";

    /* renamed from: J */
    public final String f145618J = "document.getElementById('history').innerHTML";
    public final String K = "<div id=\"htmlContent\" contenteditable=\"true\" >";
    public final String L = "</div>";
    public String M = null;
    public int N = 20;
    public final Map P = new HashMap();

    public ComposeUI() {
        s sVar = (s) ((t) n0.c(t.class));
        sVar.getClass();
        j1.b().c();
        if (sVar.f372908e == null) {
            sVar.f372908e = new q0();
        }
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = "weixin://get_img_info/";
        this.U = "weixin://get_mail_content/";
        this.V = "weixin://img_onclick/";
        this.W = false;
        this.X = new e4(new a0(this), true);
        this.Y = new e4(new b0(this), true);
        this.Z = new c0(this);
        this.f145629p0 = new p(this);
        this.f145638x0 = new bh3.s(this);
        this.f145640y0 = new v(this);
        this.f145624l1 = new bh3.y(this);
    }

    public static boolean K6(ComposeUI composeUI, boolean z16) {
        if (z16 && composeUI.f145620f.getMailAddrs().size() == 0 && composeUI.f145625m.getMailAddrs().size() == 0 && composeUI.f145628p.getMailAddrs().size() == 0 && !composeUI.f145620f.d() && !composeUI.f145625m.d() && !composeUI.f145628p.d()) {
            return false;
        }
        int i16 = composeUI.N;
        if (i16 == 20) {
            if (composeUI.f145631r.getText().toString().trim().length() == 0 && composeUI.f145641z.e().size() == 0 && composeUI.f145636w.getText().length() == 0) {
                return false;
            }
        } else if (i16 == 21 && composeUI.f145631r.getText().toString().trim().length() == 0 && composeUI.f145641z.e().size() == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String L6(com.tencent.mm.plugin.qqmail.ui.ComposeUI r22) {
        /*
            Method dump skipped, instructions count: 1033
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.qqmail.ui.ComposeUI.L6(com.tencent.mm.plugin.qqmail.ui.ComposeUI):java.lang.String");
    }

    public final void M6() {
        this.f145620f.clearFocus();
        this.f145625m.clearFocus();
        this.f145628p.clearFocus();
    }

    public final void N6(String str, String str2) {
        m2.j("MicroMsg.Mail.ComposeUI", "comfirmToUpload() called with: path = [" + str + "], title = [" + str2 + "]", null);
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.m()) {
            if (((HashMap) this.f145641z.f16109h).containsKey(str)) {
                e1.i(getContext(), R.string.hkp, R.string.yv);
                return;
            }
            int iZ = (int) r6Var.z();
            if (iZ > 20971520) {
                e1.m(this, R.string.hkq, R.string.yv, null);
            } else {
                e1.t(this, getString(R.string.hks, x8.e0(iZ)), getString(R.string.yv), new bh3.z(this, iZ, r6Var, str, str2), null);
            }
        }
    }

    public final String O6() {
        StringBuilder sb6 = new StringBuilder(this.f145636w.getText().toString());
        l3 l3Var = (l3) n0.c(l3.class);
        MMWebView mMWebView = this.f145637x;
        ((f4) l3Var).getClass();
        z8.i(mMWebView, this.U, this.f145618J, true);
        if (!x8.K0(this.Q)) {
            String str = this.Q;
            String str2 = this.K;
            int iIndexOf = str.indexOf(str2);
            String str3 = this.Q;
            String str4 = this.L;
            int iLastIndexOf = str3.lastIndexOf(str4);
            if (iIndexOf == -1 || iLastIndexOf == -1) {
                sb6.append("\n");
                sb6.append(this.Q);
            } else {
                String strSubstring = this.Q.substring(iIndexOf + str2.length(), iLastIndexOf + str4.length());
                sb6.append("\n");
                sb6.append(strSubstring);
            }
        }
        return sb6.toString();
    }

    public final void P6() {
        MMWebView mMWebView = this.f145637x;
        if (mMWebView != null) {
            mMWebView.clearFocus();
            z0 settings = this.f145637x.getSettings();
            settings.E(true);
            settings.h(true);
            this.f145637x.setWebViewClient(new o0(this, null));
            this.f145637x.setWebChromeClient(new bh3.n0(this, null));
            this.f145637x.setOnTouchListener(new n(this));
        }
    }

    public final List Q6(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        if (strArr != null) {
            for (String str : strArr) {
                u uVar = null;
                if (!x8.K0(str)) {
                    String strTrim = str.trim();
                    int iLastIndexOf = strTrim.trim().lastIndexOf(" ");
                    if (iLastIndexOf != -1) {
                        uVar = new u();
                        uVar.f423518e = strTrim.substring(0, iLastIndexOf);
                        uVar.f423519f = strTrim.substring(iLastIndexOf + 1);
                    }
                }
                if (uVar != null) {
                    arrayList.add(uVar);
                }
            }
        }
        return arrayList;
    }

    public final ArrayList R6(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u uVar = (u) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("item_addr", uVar.f423519f);
            bundle.putString(b.ITEM_NAME, uVar.f423518e);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public final void S6() {
        o oVar = (o) n0.c(o.class);
        String strM = vj0.b.m();
        String str = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
        ((e) oVar).getClass();
        if (g7.k(this, strM, str, 3)) {
            return;
        }
        a.makeText(this, getString(R.string.igw), 1).show();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cbg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        j jVar;
        int i16;
        this.f145619e = (ScrollView) findViewById(R.id.leb);
        this.f145620f = (MailAddrsViewControl) findViewById(R.id.le8);
        this.f145621g = (ImageView) findViewById(R.id.le3);
        this.f145622h = (LinearLayout) findViewById(R.id.lea);
        this.f145623i = (LinearLayout) findViewById(R.id.le7);
        this.f145625m = (MailAddrsViewControl) findViewById(R.id.le6);
        this.f145626n = (ImageView) findViewById(R.id.le2);
        this.f145627o = (LinearLayout) findViewById(R.id.le5);
        this.f145628p = (MailAddrsViewControl) findViewById(R.id.le4);
        this.f145630q = (ImageView) findViewById(R.id.le1);
        this.f145631r = (EditText) findViewById(R.id.lef);
        this.f145632s = (LinearLayout) findViewById(R.id.le0);
        this.f145636w = (EditText) findViewById(R.id.lec);
        MMWebView mMWebView = (MMWebView) findViewById(R.id.led);
        mMWebView.getClass();
        this.f145637x = mMWebView;
        this.f145633t = (TextView) findViewById(R.id.le_);
        this.f145634u = (ImageView) findViewById(R.id.le9);
        this.f145635v = (LinearLayout) findViewById(R.id.ky3);
        this.f145620f.setEditable(true);
        this.f145625m.setEditable(true);
        this.f145628p.setEditable(true);
        String stringExtra = getIntent().getStringExtra("mail_content");
        this.R = getIntent().getParcelableArrayListExtra("mail_attach");
        this.S = getIntent().getStringArrayListExtra("mail_attach_file");
        i iVar = ((s) ((t) n0.c(t.class))).aa().f423475c;
        byte[] bArrO = w6.O(iVar.f423454a.f423514a + iVar.a(this.D, this.C), 0, -1);
        if (bArrO == null || bArrO.length == 0) {
            jVar = null;
        } else {
            try {
                jVar = (j) new j().parseFrom(bArrO);
            } catch (IOException e16) {
                m2.n("MicroMsg.DraftBoxMgr", e16, "", new Object[0]);
            }
        }
        this.f145641z = new s1(this, this.f145633t, this.f145634u, this.f145635v);
        if (!x8.K0(stringExtra)) {
            int i17 = this.N;
            if (i17 == 21) {
                P6();
                this.f145620f.requestFocus();
                String str = String.format(this.M, stringExtra);
                this.Q = str;
                this.f145637x.loadDataWithBaseURL("", str, "text/html", ProtocolPackage.ServerEncoding, "");
                this.f145637x.setVisibility(0);
            } else if (i17 == 20) {
                this.f145636w.setVisibility(0);
                this.f145637x.setVisibility(8);
                if (stringExtra.indexOf("<div>") != -1) {
                    m2.j("MicroMsg.Mail.ComposeUI", "set content in html format", null);
                    this.f145636w.setText(Html.fromHtml(stringExtra));
                } else {
                    this.f145636w.setText(stringExtra);
                }
            }
        } else if (jVar == null || this.N != 21) {
            m2.j("MicroMsg.Mail.ComposeUI", "no extra or draf mail content", null);
            int i18 = this.N;
            if (i18 == 21) {
                P6();
                this.f145620f.requestFocus();
                String str2 = String.format(this.M, "");
                this.Q = str2;
                this.f145637x.loadDataWithBaseURL("", str2, "text/html", ProtocolPackage.ServerEncoding, "");
                this.f145636w.setVisibility(8);
                this.f145637x.setVisibility(0);
            } else if (i18 == 20) {
                this.f145637x.setVisibility(8);
                this.f145636w.setVisibility(0);
            }
        } else {
            m2.j("MicroMsg.Mail.ComposeUI", "read mail from draftMail", null);
            this.f145620f.c(jVar.f423460f, false);
            this.f145625m.c(jVar.f423461g, false);
            this.f145628p.c(jVar.f423462h, false);
            this.f145631r.setText(jVar.f423464m);
            String str3 = jVar.f423465n;
            this.N = 20;
            if (str3.indexOf("<div>") != -1) {
                m2.j("MicroMsg.Mail.ComposeUI", "set content in html format", null);
                this.f145636w.setText(Html.fromHtml(str3));
            } else {
                this.f145636w.setText(str3);
            }
            this.f145641z.h(jVar.f423463i);
            this.f145641z.b();
            this.f145637x.setVisibility(8);
            this.f145636w.setVisibility(0);
        }
        if (this.C != 1) {
            String[] stringArrayExtra = getIntent().getStringArrayExtra("toList");
            String[] stringArrayExtra2 = getIntent().getStringArrayExtra("ccList");
            String[] stringArrayExtra3 = getIntent().getStringArrayExtra("bccList");
            String stringExtra2 = getIntent().getStringExtra("subject");
            this.f145620f.c(Q6(stringArrayExtra), false);
            this.f145625m.c(Q6(stringArrayExtra2), false);
            this.f145628p.c(Q6(stringArrayExtra3), false);
            if (!x8.K0(stringExtra2)) {
                EditText editText = this.f145631r;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.C == 2 ? "Re:" : "Fwd:");
                sb6.append(stringExtra2);
                editText.setText(sb6.toString());
            }
            if (this.R != null) {
                ArrayList arrayList = new ArrayList();
                for (Bundle bundle : this.R) {
                    v0 v0Var = new v0();
                    v0Var.f423524e = bundle.getString("attach_name");
                    v0Var.f423523d = ((s) ((t) n0.c(t.class))).aa().d() + v0Var.f423524e;
                    v0Var.f423526g = 2;
                    v0Var.f423525f = (long) bundle.getInt("attach_size");
                    v0Var.f423528i = bundle.getString("attach_fileId");
                    arrayList.add(v0Var);
                }
                if (!arrayList.isEmpty()) {
                    this.f145641z.h(arrayList);
                }
            }
        } else {
            String stringExtra3 = getIntent().getStringExtra("subject");
            if (!x8.K0(stringExtra3)) {
                this.f145631r.setText(stringExtra3);
            }
            List list = this.S;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    N6((String) it.next(), "");
                }
            }
        }
        if (this.f145625m.getMailAddrs().size() > 0 || this.f145628p.getMailAddrs().size() > 0) {
            this.f145622h.setVisibility(8);
            this.f145623i.setVisibility(0);
            this.f145627o.setVisibility(0);
        }
        if (this.C == 2 && (i16 = this.N) != 21 && i16 == 20) {
            this.f145636w.requestFocus();
            this.f145636w.setSelection(0);
            this.f145619e.postDelayed(new d0(this), 1000L);
        }
        this.f145620f.setOnActionListener(new bh3.q0(this, this.f145621g, 0));
        this.f145625m.setOnActionListener(new bh3.q0(this, this.f145626n, 1));
        this.f145628p.setOnActionListener(new bh3.q0(this, this.f145630q, 2));
        i0 i0Var = new i0(this);
        this.f145620f.setInvalidMailAddrListener(i0Var);
        this.f145625m.setInvalidMailAddrListener(i0Var);
        this.f145628p.setInvalidMailAddrListener(i0Var);
        this.f145621g.setOnClickListener(new j0(this));
        this.f145626n.setOnClickListener(new k0(this));
        this.f145630q.setOnClickListener(new l0(this));
        this.f145622h.setOnClickListener(this.f145629p0);
        ImageView imageView = (ImageView) findViewById(R.id.lee);
        if (this.H && this.f145631r.getText().length() > 0) {
            imageView.setVisibility(0);
        }
        this.f145631r.setOnFocusChangeListener(new m0(this));
        this.f145631r.addTextChangedListener(new k(this, imageView));
        imageView.setOnClickListener(new l(this));
        this.f145632s.setOnClickListener(this.f145638x0);
        setMMTitle(R.string.hk8);
        setBackBtn(this.f145640y0);
        addTextOptionMenu(0, getString(R.string.ya), new m(this));
        enableOptionMenu(false);
        M6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String strB;
        if (i17 != -1) {
            return;
        }
        if (i16 == 0) {
            MailAddrsViewControl mailAddrsViewControl = this.f145620f;
            List<u> list = f145617p1;
            if (list != null) {
                mailAddrsViewControl.setMailAdds(list);
            }
            showVKB();
            return;
        }
        if (i16 == 1) {
            MailAddrsViewControl mailAddrsViewControl2 = this.f145625m;
            List<u> list2 = f145617p1;
            if (list2 != null) {
                mailAddrsViewControl2.setMailAdds(list2);
            }
            showVKB();
            return;
        }
        if (i16 == 2) {
            MailAddrsViewControl mailAddrsViewControl3 = this.f145628p;
            List<u> list3 = f145617p1;
            if (list3 != null) {
                mailAddrsViewControl3.setMailAdds(list3);
            }
            showVKB();
            return;
        }
        if (i16 == 3) {
            o oVar = (o) n0.c(o.class);
            String strA = py2.a.a();
            ((e) oVar).getClass();
            String strB2 = g7.b(this, intent, strA);
            if (strB2 == null) {
                return;
            }
            N6(strB2, "");
            M6();
            return;
        }
        if (i16 == 4) {
            if (intent == null || (strB = p0.b(this, intent, py2.a.a())) == null || strB.length() <= 0) {
                return;
            }
            N6(strB, "");
            M6();
            return;
        }
        if (i16 == 6 && intent != null) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("selected_file_lst");
            ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("selected_file_title_lst");
            if (x8.L0(stringArrayListExtra) || x8.L0(stringArrayListExtra2)) {
                return;
            }
            N6(stringArrayListExtra.get(0), stringArrayListExtra2.get(0));
            M6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        this.M = this.K + "%s" + this.L;
        this.W = false;
        this.C = getIntent().getIntExtra("composeType", 1);
        String stringExtra = getIntent().getStringExtra("mailid");
        this.D = stringExtra;
        if (stringExtra == null) {
            this.D = "";
        }
        this.N = getIntent().getIntExtra("mail_mode", 20);
        initView();
        z zVar = ((s) ((t) n0.c(t.class))).aa().f423474b;
        this.f145639y = zVar;
        zVar.b(this.Z);
        this.f145639y.d();
        this.Y.c(180000L, 180000L);
        j1.d().a(11166, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (f145617p1 != null) {
            f145617p1 = null;
        }
        this.f145641z.a();
        s1 s1Var = this.f145641z;
        s1Var.getClass();
        j1.n().f345592b.s(11665, s1Var);
        this.f145639y.f(this.Z);
        m3 m3Var = this.A;
        m3Var.getClass();
        j1.n().f345592b.s(138, m3Var);
        j1.d().s(11166, this);
        this.Y.d();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) throws Resources.NotFoundException {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f145640y0;
        getContext().getResources().getColor(R.color.FG_0);
        v vVar = (v) onMenuItemClickListener;
        ComposeUI composeUI = vVar.f16131d;
        if ((K6(composeUI, false) && composeUI.N == 20) || composeUI.N == 21) {
            e1.z(composeUI.getContext(), composeUI.getString(R.string.hk4), "", composeUI.getString(R.string.hk6), composeUI.getString(R.string.sg), new bh3.u(vVar), null);
            return true;
        }
        composeUI.setResult(0);
        composeUI.finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        hideVKB();
        this.X.d();
        d5 d5Var = this.F;
        if (d5Var != null) {
            d5Var.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.Mail.ComposeUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.Mail.ComposeUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 16) {
            return;
        }
        if (iArr[0] == 0) {
            S6();
        } else {
            e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new bh3.t(this), null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.X.c(1500L, 1500L);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.Mail.ComposeUI", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (!((zg3.e) n1Var).f444712f.equals(this.E)) {
            m2.s("MicroMsg.Mail.ComposeUI", "not current request, ignore", null);
            return;
        }
        r3 r3Var = this.B;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            if (x8.K0(str)) {
                str = getString(R.string.hjo);
            }
            a.makeText(this, str, 1).show();
            return;
        }
        a.makeText(this, R.string.hjq, 1).show();
        i iVar = ((s) ((t) n0.c(t.class))).aa().f423475c;
        r6 r6Var = new r6(iVar.f423454a.f423514a + iVar.a(this.D, this.C));
        if (r6Var.m()) {
            r6Var.l();
        }
        this.f145639y.c(this.f145620f.getMailAddrs());
        this.f145639y.c(this.f145625m.getMailAddrs());
        this.f145639y.c(this.f145628p.getMailAddrs());
        setResult(-1);
        finish();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
    }
}
