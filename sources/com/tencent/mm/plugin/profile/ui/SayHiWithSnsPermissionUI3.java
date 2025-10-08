package com.tencent.mm.plugin.profile.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PostSnsTagMemberOptionEvent;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.j1;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.plugin.profile.ui.widget.SayHiItemView;
import com.tencent.mm.plugin.profile.w0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.t6;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.tools.q3;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.dialog.g0;
import cw3.q0;
import d05.z;
import di5.l;
import dl.qo;
import dq4.r;
import h80.s;
import i80.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import je0.c;
import kz2.b;
import lz2.a;
import nt0.b2;
import nt0.n8;
import nt0.w1;
import nz0.k;
import oh5.n;
import p61.h;
import r53.i3;
import rd5.t0;
import sz2.m;
import u70.k2;
import w90.e;
import yf3.bg;
import yf3.cg;
import yf3.dg;
import yf3.jf;
import yf3.kf;
import yf3.lf;
import yf3.lg;
import yf3.of;
import yf3.pf;
import yf3.qb;
import yf3.ud;
import yf3.v1;
import yf3.vf;
import yf3.wf;
import yf3.xf;
import yf3.yf;
import yv0.w;
import zf3.f;

/* loaded from: classes13.dex */
public class SayHiWithSnsPermissionUI3 extends MMActivity implements u0, w3 {
    public static final /* synthetic */ int K1 = 0;
    public int A;
    public boolean B;
    public boolean D;
    public View G1;
    public MMLimitedClearEditText H1;
    public String I1;
    public View J1;
    public z3 Q;
    public SayHiItemView S;
    public SayHiItemView T;
    public Button U;
    public Boolean V;
    public String Z;

    /* renamed from: e */
    public MMLimitedClearEditText f145084e;

    /* renamed from: f */
    public String f145085f;

    /* renamed from: g */
    public TextView f145086g;

    /* renamed from: h */
    public TextView f145087h;

    /* renamed from: i */
    public MMLimitedClearEditText f145088i;

    /* renamed from: l1 */
    public int f145089l1;

    /* renamed from: m */
    public View f145090m;

    /* renamed from: n */
    public TextView f145091n;

    /* renamed from: o */
    public View f145092o;

    /* renamed from: p */
    public MMSwitchBtn f145093p;

    /* renamed from: p0 */
    public String f145094p0;

    /* renamed from: p1 */
    public int f145095p1;

    /* renamed from: q */
    public MMSwitchBtn f145096q;

    /* renamed from: r */
    public ImageView f145098r;

    /* renamed from: s */
    public ImageView f145100s;

    /* renamed from: t */
    public TextView f145102t;

    /* renamed from: v */
    public String f145106v;

    /* renamed from: w */
    public String f145108w;

    /* renamed from: x */
    public String f145110x;

    /* renamed from: y */
    public String f145113y;

    /* renamed from: y0 */
    public boolean f145114y0;

    /* renamed from: z */
    public String f145116z;

    /* renamed from: u */
    public ProgressDialog f145104u = null;
    public boolean C = false;
    public final int[] E = new int[8];
    public final int[] F = new int[6];
    public int[] G = new int[3];
    public boolean H = false;
    public boolean I = false;

    /* renamed from: J */
    public boolean f145083J = false;
    public boolean K = false;
    public boolean L = false;
    public List M = new ArrayList();
    public ArrayList N = new ArrayList();
    public final ArrayList P = new ArrayList();
    public final ArrayList R = new ArrayList();
    public boolean W = false;
    public boolean X = false;
    public boolean Y = false;

    /* renamed from: x0 */
    public int f145111x0 = 0;

    /* renamed from: q1 */
    public String f145097q1 = "";

    /* renamed from: r1 */
    public List f145099r1 = new ArrayList();

    /* renamed from: s1 */
    public final HashSet f145101s1 = new HashSet();

    /* renamed from: t1 */
    public final HashSet f145103t1 = new HashSet();

    /* renamed from: u1 */
    public final HashSet f145105u1 = new HashSet();

    /* renamed from: v1 */
    public final HashSet f145107v1 = new HashSet();

    /* renamed from: w1 */
    public boolean f145109w1 = false;

    /* renamed from: x1 */
    public CharSequence f145112x1 = null;

    /* renamed from: y1 */
    public final boolean[] f145115y1 = {true};

    /* renamed from: z1 */
    public final boolean[] f145117z1 = {false};
    public final TextWatcher A1 = new jf(this);
    public final long B1 = System.currentTimeMillis();
    public int C1 = 0;
    public int D1 = 0;
    public int E1 = 0;
    public g0 F1 = null;

    public final void K6(List list) {
        t6 t6VarD1 = w.da().d1(this.f145108w);
        d3 d3VarN = ((o3) n8.b().r()).n(this.f145108w, true);
        if (list == null || !list.contains(this.f145108w)) {
            return;
        }
        boolean z16 = !d3VarN.u2();
        m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "buildContact userName:%s contact.getContactID():%s type:%s isNewContact:%s", this.f145108w, Integer.valueOf((int) d3VarN.f61774x2), Integer.valueOf(d3VarN.getType()), Boolean.valueOf(z16));
        if (((int) d3VarN.f61774x2) == 0) {
            d3VarN = r.e(t6VarD1);
            d3VarN.c2(this.f145108w);
            if (!(((o3) n8.b().r()).i0(d3VarN) > 0)) {
                m2.e("MicroMsg.SayHiWithSnsPermissionUI3", "canAddContact fail, insert fail", null);
                return;
            }
        }
        b2.k0(d3VarN);
        ((x) n8.f()).h();
        w.aa().m1(this.f145108w, 1);
        if (z16) {
            r.k(this.f145108w, this.A, "sayhiui1");
        }
    }

    public void L6() {
        this.U.setEnabled(false);
        this.U.setTextColor(getResources().getColor(R.color.BW_0_Alpha_0_2));
        this.U.setBackground(getDrawable(R.drawable.jy));
    }

    public void M6() {
        this.U.setEnabled(true);
        this.U.setTextColor(getResources().getColor(R.color.io));
        this.U.setBackground(getDrawable(R.drawable.jk));
    }

    public final boolean N6(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(list);
        arrayList2.addAll(list2);
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        return !arrayList.equals(arrayList2);
    }

    public final void O6() {
        if (this.B) {
            String strTrim = this.f145084e.getText().toString().trim();
            if (x8.K0(strTrim) || strTrim.equals(this.f145112x1) || !x8.K0(this.f145106v)) {
                n8.b().q().w(294913, "");
            } else {
                n8.b().q().w(294913, strTrim);
            }
        }
    }

    public final void P6() {
        m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "dismissTipDialog", null);
        ProgressDialog progressDialog = this.f145104u;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f145104u = null;
        }
    }

    public void Q6(long j16) {
        if (j16 == 1) {
            ((k2) z.f207384a.a(this).a(k2.class)).M3(R6(), ((qb) z.f207384a.a(this).a(qb.class)).D3(), null);
            ((v1) component(v1.class)).B3();
        }
        ((t0) t0.f344539d).g(new vf(this, j16));
    }

    public final String R6() {
        String string = this.f145088i.getText() != null ? this.f145088i.getText().toString() : "";
        return (x8.K0(string) || string.length() <= 50) ? string : string.substring(0, 50);
    }

    public final String S6() {
        String strTrim = this.f145084e.getText().toString().trim();
        return q3.e(this.f145084e.getText().toString(), com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2) <= 100 ? strTrim : strTrim.substring(0, 100);
    }

    public final ArrayList T6() {
        v9 v9VarG0;
        if (this.N == null) {
            return null;
        }
        v9 v9VarG02 = ((x9) n8.b().C()).G0(this.f145108w);
        String str = v9VarG02 != null ? v9VarG02.field_contactLabels : null;
        if (x8.K0(str)) {
            d3 d3VarN = ((o3) n8.b().r()).n(this.f145108w, true);
            if (d3VarN != null) {
                String strQ0 = d3VarN.Q0();
                if (!x8.K0(strQ0) && (v9VarG0 = ((x9) n8.b().C()).G0(strQ0)) != null) {
                    str = v9VarG0.field_contactLabels;
                }
                if (x8.K0(str)) {
                    v9 v9VarG03 = ((x9) n8.b().C()).G0(d3VarN.h1());
                    if (v9VarG03 != null) {
                        str = v9VarG03.field_contactLabels;
                    }
                }
            }
        }
        return (ArrayList) ((b) a.a()).f(str);
    }

    public void U6(boolean z16, String str) {
        Intent intent = new Intent(this, (Class<?>) SayHiWithSnsPermissionUI3.class);
        intent.putExtras(getIntent().getExtras());
        intent.putExtra("Contact_IsForceVerifyFriend", true);
        int i16 = X6() ? 8 : 1;
        if (z16) {
            if (str != null && !str.isEmpty()) {
                intent.putExtra("AntispamTicket", str);
            }
            intent.putExtra("sayhi_with_sns_perm_send_verify", true);
        }
        intent.putExtra("Contact_default_permission", i16);
        intent.putExtra("Contact_RemarkName", R6());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "gotoSelfPageWithoutDialog", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "gotoSelfPageWithoutDialog", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    public final boolean V6() {
        this.F[0] = 1;
        t6 t6VarD1 = w.da().d1(this.f145108w);
        if (t6VarD1 == null) {
            return false;
        }
        r rVarB = r.b(this, t6VarD1);
        if (x8.K0(rVarB.f215594b) || rVarB.f215594b.equals(getString(R.string.fbh))) {
            return false;
        }
        final String str = rVarB.f215594b;
        if (((s) ((o) n0.c(o.class))).fa(1)) {
            ((k2) z.f207384a.a(this).a(k2.class)).K3(this.f145108w, new di5.a() { // from class: yf3.gf$$i
                @Override // di5.a
                public final Object invoke() {
                    return this.f435593d.f145088i.getEditText();
                }
            }, new di5.a() { // from class: yf3.gf$$j
                @Override // di5.a
                public final Object invoke() {
                    int i16 = SayHiWithSnsPermissionUI3.K1;
                    SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435594d;
                    sayHiWithSnsPermissionUI3.getClass();
                    return ((qb) d05.z.f207384a.a(sayHiWithSnsPermissionUI3).a(qb.class)).D3();
                }
            }, new di5.a() { // from class: yf3.gf$$k
                @Override // di5.a
                public final Object invoke() {
                    int i16 = SayHiWithSnsPermissionUI3.K1;
                    SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435595d;
                    sayHiWithSnsPermissionUI3.getClass();
                    if (((qb) d05.z.f207384a.a(sayHiWithSnsPermissionUI3).a(qb.class)).f435866d != null) {
                        return Boolean.valueOf(!r0.f());
                    }
                    kotlin.jvm.internal.o.o("editPhoneNumberView");
                    throw null;
                }
            }, new l() { // from class: yf3.gf$$b
                @Override // di5.l
                public final Object invoke(Object obj) {
                    int i16 = SayHiWithSnsPermissionUI3.K1;
                    SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435585d;
                    sayHiWithSnsPermissionUI3.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "onclick AddPhone", null);
                    return Boolean.valueOf(((qb) d05.z.f207384a.a(sayHiWithSnsPermissionUI3).a(qb.class)).B3((String) obj));
                }
            }, null, new di5.a() { // from class: yf3.gf$$d
                @Override // di5.a
                public final Object invoke() {
                    int i16 = SayHiWithSnsPermissionUI3.K1;
                    this.f435587d.Y6(str);
                    return null;
                }
            });
        } else {
            Y6(str);
        }
        this.E[3] = 3;
        this.C = true;
        return true;
    }

    public final boolean W6() {
        return ((Boolean) this.f145100s.getTag()).booleanValue();
    }

    public final boolean X6() {
        return ((Boolean) this.f145098r.getTag()).booleanValue();
    }

    public final void Y6(String str) {
        View view = this.f145090m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "setRecomRemarkTipSelect", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "setRecomRemarkTipSelect", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f145091n;
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        String string = getString(R.string.bh9, str);
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        float textSize = this.f145091n.getTextSize();
        ((e) xVar).getClass();
        textView.setText(a0.j(this, string, textSize));
        d0 d0Var = new d0(getString(R.string.la7));
        d0Var.b(new lg(this, str), 0, d0Var.length(), 17);
        this.f145091n.append(" ");
        this.f145091n.append(d0Var);
        this.f145091n.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void Z6() {
        String str;
        SayHiItemView sayHiItemView = (SayHiItemView) ((n) ((og3.c) z.f207384a.a(this).a(og3.c.class)).f319480d).getValue();
        boolean z16 = (sayHiItemView != null ? sayHiItemView.getContent() : null) != null;
        int[] iArr = this.F;
        if (z16) {
            iArr[5] = 1;
        }
        d3 d3VarN = ((o3) n8.b().r()).n(this.f145108w, true);
        v9 v9VarG0 = ((x9) n8.b().C()).G0(this.f145108w);
        if (v9VarG0 == null || (str = v9VarG0.field_conDescription) == null) {
            str = "";
        }
        if (x8.K0(str) && d3VarN != null) {
            str = d3VarN.f248410r1;
        }
        if (this.T != null) {
            iArr[4] = q3.g(str);
            this.T.setImageDrawable(j1.f144791a.c(d3VarN, this));
            this.T.setContent(str);
        }
    }

    public final void a7(List list) {
        ArrayList arrayList = (ArrayList) ((m) component(m.class)).K3(list);
        if (arrayList.isEmpty()) {
            this.S.setContent("");
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        while (i16 < arrayList.size()) {
            sb6.append((String) arrayList.get(i16));
            sb6.append(i16 < arrayList.size() + (-1) ? "\uff0c" : "");
            i16++;
        }
        this.S.setContent(sb6.toString());
    }

    public final void b7(boolean z16) {
        this.f145100s.setVisibility(0);
        this.f145098r.setVisibility(0);
        if (z16) {
            ss1.n.a(this.f145100s, "checkbox_cell_on");
            ss1.n.a(this.f145098r, "checkbox_cell_off");
            this.f145100s.setTag(Boolean.TRUE);
            this.f145098r.setTag(Boolean.FALSE);
            return;
        }
        ss1.n.a(this.f145100s, "checkbox_cell_off");
        ss1.n.a(this.f145098r, "checkbox_cell_on");
        this.f145100s.setTag(Boolean.FALSE);
        this.f145098r.setTag(Boolean.TRUE);
    }

    public final void c7() {
        ImageView imageView = this.f145100s;
        if (imageView != null) {
            imageView.setContentDescription(!W6() ? getResources().getString(R.string.i8m) : getResources().getString(R.string.i8l));
        }
        ImageView imageView2 = this.f145098r;
        if (imageView2 != null) {
            imageView2.setContentDescription(!X6() ? getResources().getString(R.string.i8m) : getResources().getString(R.string.i8l));
        }
    }

    public final void d7() {
        Resources resources;
        int i16;
        this.V = Boolean.valueOf((this.f145083J || this.I) ? false : true);
        this.f145098r.setVisibility(0);
        this.f145100s.setVisibility(0);
        b7(this.V.booleanValue());
        ((View) this.f145098r.getParent()).setOnClickListener(new kf(this));
        ((View) this.f145100s.getParent()).setOnClickListener(this.I ? null : new lf(this));
        View viewFindViewById = findViewById(R.id.kds);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = (TextView) findViewById(R.id.na3);
        if (this.I) {
            resources = getResources();
            i16 = R.color.tk;
        } else {
            resources = getResources();
            i16 = R.color.a0c;
        }
        textView.setTextColor(resources.getColor(i16));
        if (this.I) {
            this.f145102t.setVisibility(0);
        }
        this.f145083J = false;
    }

    public final void e7(String str, int i16, long j16) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        PostSnsTagMemberOptionEvent postSnsTagMemberOptionEvent = new PostSnsTagMemberOptionEvent();
        qo qoVar = postSnsTagMemberOptionEvent.f51969g;
        qoVar.f213939e = linkedList;
        qoVar.f213935a = i16;
        qoVar.f213936b = j16;
        postSnsTagMemberOptionEvent.e();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.chm;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet(super.importUIComponents());
        hashSet.add(f.class);
        hashSet.add(qb.class);
        hashSet.add(k2.class);
        hashSet.add(ud.class);
        hashSet.add(og3.c.class);
        hashSet.add(m.class);
        hashSet.add(v1.class);
        hashSet.add(u70.b.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        SpannableString spannableStringJ;
        d3 d3VarN;
        boolean z16 = false;
        this.B = getIntent().getBooleanExtra("sayhi_with_sns_perm_send_verify", false);
        this.D = getIntent().getBooleanExtra("sayhi_with_sns_perm_add_remark", false);
        this.f145108w = getIntent().getStringExtra("Contact_User");
        this.A = getIntent().getIntExtra("Contact_Scene", 9);
        this.f145106v = getIntent().getStringExtra("room_name");
        String stringExtra = getIntent().getStringExtra("Contact_RemarkName");
        this.f145116z = stringExtra;
        this.f145094p0 = stringExtra;
        this.f145113y = getIntent().getStringExtra("Contact_Nick");
        this.f145110x = getIntent().getStringExtra("Contact_RoomNickname");
        this.f145090m = findViewById(R.id.jp7);
        this.f145091n = (TextView) findViewById(R.id.jp8);
        this.U = (Button) findViewById(R.id.g68);
        boolean z17 = w0.d(this.f145108w) && !getIntent().getBooleanExtra("Contact_IsForceVerifyFriend", false);
        this.W = z17;
        this.X = !z17 && this.B;
        this.T = (SayHiItemView) findViewById(R.id.tt2);
        SayHiItemView sayHiItemView = (SayHiItemView) findViewById(R.id.tt7);
        this.S = sayHiItemView;
        if (sayHiItemView != null) {
            sayHiItemView.getUi().b().setId(R.id.tba);
            if (d3.d4(this.f145108w)) {
                m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "initLabelPanelAll, isOpenIM, userName: %s.", this.f145108w);
                this.S.setVisibility(8);
                SayHiItemView sayHiItemView2 = this.T;
                if (sayHiItemView2 != null) {
                    sayHiItemView2.setVisibility(8);
                }
            } else {
                this.S.setOnClickListener(new View.OnClickListener() { // from class: yf3.gf$$e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i16 = SayHiWithSnsPermissionUI3.K1;
                        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435589d;
                        sayHiWithSnsPermissionUI3.getClass();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", sayHiWithSnsPermissionUI3, array);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "cpan[All startContactLabelUI].", null);
                        Intent intent = new Intent();
                        ArrayList<String> arrayList2 = sayHiWithSnsPermissionUI3.N;
                        if (arrayList2 != null) {
                            intent.putStringArrayListExtra("label_str_list", arrayList2);
                        }
                        sayHiWithSnsPermissionUI3.f145114y0 = true;
                        intent.putExtra("save_label_to_contact_on_prepage", false);
                        intent.putExtra("label_username", sayHiWithSnsPermissionUI3.f145108w);
                        intent.putExtra("is_stranger", true);
                        ((sz2.m) sayHiWithSnsPermissionUI3.component(sz2.m.class)).J3(600, intent, false, sayHiWithSnsPermissionUI3.N);
                        ie0.a.h(sayHiWithSnsPermissionUI3, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                this.T.setOnClickListener(new View.OnClickListener() { // from class: yf3.gf$$f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i16 = SayHiWithSnsPermissionUI3.K1;
                        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435590d;
                        sayHiWithSnsPermissionUI3.getClass();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", sayHiWithSnsPermissionUI3, array);
                        Intent intent = new Intent();
                        intent.setClass(sayHiWithSnsPermissionUI3.getContext(), AddDescriptionUI.class);
                        intent.putExtra("Contact_User", sayHiWithSnsPermissionUI3.f145108w);
                        j15.c cVar = new j15.c();
                        cVar.d(intent);
                        cVar.f276078a.f276079a = sayHiWithSnsPermissionUI3;
                        cVar.a(AddDescriptionUI.class.getName());
                        cVar.g(100);
                        HashMap map = new HashMap();
                        map.put("note_sid", (String) ((oh5.n) ((v1) sayHiWithSnsPermissionUI3.component(v1.class)).f436013e).getValue());
                        map.put("add_username", sayHiWithSnsPermissionUI3.f145108w);
                        map.put("view_id", "add_describe_float");
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_exp", map, 33926);
                        ie0.a.h(sayHiWithSnsPermissionUI3, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                this.M = kz2.r.aa().v1();
                ArrayList arrayListT6 = T6();
                if (arrayListT6 != null) {
                    this.N.addAll(arrayListT6);
                    ArrayList arrayList = this.P;
                    ArrayList arrayList2 = this.N;
                    ArrayList arrayList3 = new ArrayList();
                    if (arrayList2 != null) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(kz2.r.aa().K1((String) it.next()));
                        }
                    }
                    arrayList.addAll(arrayList3);
                }
                List list = this.M;
                if (list != null) {
                    this.f145089l1 = list.size();
                }
                if (arrayListT6 != null) {
                    this.f145095p1 = arrayListT6.size();
                    this.f145099r1.addAll(arrayListT6);
                }
                a7(arrayListT6);
            }
        }
        m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "isCurrentHappenChatting = " + this.W, null);
        boolean z18 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMSocialBlackListFlag", 1) == 1;
        this.H = z18;
        if (!z18) {
            View viewFindViewById = findViewById(R.id.nxt);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        rg0.j1.i();
        d3 d3VarN2 = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f145108w, true);
        this.f145083J = rg0.j1.u().d().r(y2.USERINFO_EXCEED_FRIEND_LIMIT_FLAG_INT_SYNC, 0) == 1;
        this.f145093p = (MMSwitchBtn) findViewById(R.id.kdq).findViewById(R.id.kdu);
        getIntent().getBooleanExtra("sayhi_with_sns_permission", false);
        this.f145093p.setCheck(d3VarN2.A2());
        this.f145098r = (ImageView) findViewById(R.id.nxq);
        ImageView imageView = (ImageView) findViewById(R.id.n_y);
        this.f145100s = imageView;
        imageView.setVisibility(0);
        this.f145098r.setVisibility(0);
        ss1.n.a(this.f145100s, "checkbox_cell_off");
        ss1.n.a(this.f145098r, "checkbox_cell_off");
        ImageView imageView2 = this.f145100s;
        Boolean bool = Boolean.FALSE;
        imageView2.setTag(bool);
        this.f145098r.setTag(bool);
        this.f145102t = (TextView) findViewById(R.id.nxr);
        this.f145096q = (MMSwitchBtn) findViewById(R.id.n6q).findViewById(R.id.ke3);
        this.f145096q.setCheck(((com.tencent.mm.plugin.sns.storage.m2) q0.f()).d1(this.f145108w, 5L));
        z zVar = z.f207384a;
        ((qb) zVar.a(this).a(qb.class)).F3();
        findViewById(R.id.at4).setOnClickListener(new pf(this));
        Z6();
        int i16 = d3VarN2.I;
        TextView textView = (TextView) findViewById(R.id.kdv);
        if (i16 == 1) {
            textView.setText(R.string.jdc);
        } else if (i16 == 2) {
            textView.setText(R.string.jdb);
        }
        TextView textView2 = (TextView) findViewById(R.id.ke4);
        if (i16 == 1) {
            textView2.setText(R.string.j9h);
        } else if (i16 == 2) {
            textView2.setText(R.string.j9g);
        }
        boolean zD4 = d3.d4(this.f145108w);
        this.L = zD4;
        if (zD4) {
            View viewFindViewById2 = findViewById(R.id.nxt);
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = findViewById(R.id.kds);
            if (viewFindViewById3 != null) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            ((View) this.f145098r.getParent()).setOnClickListener(new wf(this));
            ((View) this.f145100s.getParent()).setOnClickListener(this.I ? null : new xf(this));
            int intExtra = getIntent().getIntExtra("Contact_default_permission", -1);
            if (intExtra > 0) {
                if ((intExtra & 8) == 8) {
                    this.V = bool;
                    b7(false);
                } else {
                    this.V = Boolean.TRUE;
                    b7(true);
                }
            }
        }
        if (this.L) {
            this.f145096q.setCheck(true);
        }
        if (this.B) {
            this.f145084e = (MMLimitedClearEditText) findViewById(R.id.m9y);
            this.f145086g = (TextView) findViewById(R.id.mnm);
            this.f145087h = (TextView) findViewById(R.id.c8o);
            if (this.X) {
                ((ud) component(ud.class)).J3(new di5.a() { // from class: yf3.gf$$h
                    @Override // di5.a
                    public final Object invoke() {
                        this.f435592d.K = true;
                        return null;
                    }
                });
            }
            String strM = w1.m();
            String string = getString(R.string.iih);
            if (string.length() + strM.length() > 50) {
                strM = strM.substring(0, 50 - string.length());
            }
            if (x8.K0(this.f145106v) || (d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f145106v, true)) == null || x8.K0(d3VarN.S0())) {
                spannableStringJ = null;
            } else {
                String strI0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(this.f145106v).I0(w1.s());
                if (x8.J0(strI0)) {
                    strI0 = strM;
                }
                m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "chatroomName:%s nick:%s", this.f145106v, d3VarN.S0());
                x90.x xVar = (x90.x) n0.c(x90.x.class);
                AppCompatActivity context = getContext();
                String string2 = getResources().getString(R.string.iii, d3VarN.S0(), strI0);
                float textSize = this.f145084e.getTextSize();
                ((e) xVar).getClass();
                spannableStringJ = a0.j(context, string2, textSize);
                this.f145112x1 = spannableStringJ;
            }
            if (x8.J0(this.f145112x1)) {
                x90.x xVar2 = (x90.x) n0.c(x90.x.class);
                AppCompatActivity context2 = getContext();
                String str = String.format(string, strM);
                float textSize2 = this.f145084e.getTextSize();
                ((e) xVar2).getClass();
                this.f145112x1 = a0.j(context2, str, textSize2);
            }
            if (x8.J0(spannableStringJ)) {
                this.f145084e.setText(this.f145112x1);
            } else {
                x90.x xVar3 = (x90.x) n0.c(x90.x.class);
                AppCompatActivity context3 = getContext();
                float textSize3 = this.f145084e.getTextSize();
                ((e) xVar3).getClass();
                this.f145084e.setText(a0.j(context3, spannableStringJ, textSize3));
            }
            this.f145085f = this.f145084e.getText().toString();
            this.f145084e.b(new yf(this));
        }
        MMLimitedClearEditText mMLimitedClearEditText = this.f145084e;
        if (mMLimitedClearEditText == null || !(mMLimitedClearEditText.getParent() instanceof LinearLayout)) {
            m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "updateSayHiContextVisiable", null);
        } else {
            m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "updateSayHiContextVisiable, needVerify = %s, sayHiContent= %s, isNeedSendSayHiContext= %s.", Boolean.valueOf(this.B), Boolean.valueOf(this.W), Boolean.valueOf(this.X));
            if (this.X) {
                ((LinearLayout) this.f145084e.getParent()).setVisibility(0);
            } else {
                ((LinearLayout) this.f145084e.getParent()).setVisibility(8);
            }
        }
        if (this.D) {
            MMLimitedClearEditText mMLimitedClearEditText2 = (MMLimitedClearEditText) findViewById(R.id.m_1);
            this.f145088i = mMLimitedClearEditText2;
            ((LinearLayout) mMLimitedClearEditText2.getParent()).setVisibility(0);
            this.f145092o = findViewById(R.id.trv);
            this.f145088i.b(this.A1);
            if (!this.B) {
                this.f145088i.clearFocus();
            }
            if (this.B) {
                setMMTitle(R.string.hny);
            } else {
                setMMTitle(R.string.hnq);
                this.E[0] = 1;
            }
            if (x8.K0(this.f145116z)) {
                if (!x8.K0(this.f145113y)) {
                    MMLimitedClearEditText mMLimitedClearEditText3 = this.f145088i;
                    x90.x xVar4 = (x90.x) n0.c(x90.x.class);
                    AppCompatActivity context4 = getContext();
                    String str2 = this.f145113y;
                    float textSize4 = this.f145088i.getTextSize();
                    ((e) xVar4).getClass();
                    mMLimitedClearEditText3.setHint(a0.j(context4, str2, textSize4));
                    this.f145088i.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yf3.gf$$c
                        @Override // android.view.View.OnFocusChangeListener
                        public final void onFocusChange(View view, boolean z19) {
                            SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435586d;
                            if (z19) {
                                sayHiWithSnsPermissionUI3.Y = true;
                            } else {
                                int i17 = SayHiWithSnsPermissionUI3.K1;
                                sayHiWithSnsPermissionUI3.getClass();
                            }
                        }
                    });
                }
                switch (this.A) {
                    case 8:
                    case 14:
                        if (!x8.K0(this.f145110x) && !this.f145110x.equals(this.f145088i.getText().toString())) {
                            this.F[0] = 2;
                            View view = this.f145090m;
                            ArrayList arrayList7 = new ArrayList();
                            ThreadLocal threadLocal3 = c.f279565a;
                            arrayList7.add(0);
                            Collections.reverse(arrayList7);
                            ie0.a.d(view, arrayList7.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "initChatroomNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList7.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "initChatroomNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            TextView textView3 = this.f145091n;
                            x90.x xVar5 = (x90.x) n0.c(x90.x.class);
                            String string3 = getString(R.string.bh6, this.f145110x);
                            String str3 = string3 != null ? string3 : "";
                            float textSize5 = this.f145091n.getTextSize();
                            ((e) xVar5).getClass();
                            textView3.setText(a0.j(this, str3, textSize5));
                            d0 d0Var = new d0(getString(R.string.la6));
                            d0Var.b(new lg(this, this.f145110x), 0, d0Var.length(), 17);
                            this.f145091n.append(" ");
                            this.f145091n.append(d0Var);
                            this.f145091n.setMovementMethod(LinkMovementMethod.getInstance());
                            this.E[3] = 2;
                            z16 = true;
                            break;
                        }
                        break;
                    case 10:
                    case 11:
                    case 13:
                        rz0.a aVarG = k.aa().g(this.f145108w);
                        if (aVarG != null && !x8.K0(aVarG.h()) && !aVarG.h().equals(this.f145088i.getText().toString())) {
                            View view2 = this.f145090m;
                            ArrayList arrayList8 = new ArrayList();
                            ThreadLocal threadLocal4 = c.f279565a;
                            arrayList8.add(0);
                            Collections.reverse(arrayList8);
                            ie0.a.d(view2, arrayList8.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "initMobileNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList8.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "initMobileNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            TextView textView4 = this.f145091n;
                            x90.x xVar6 = (x90.x) n0.c(x90.x.class);
                            String string4 = getString(R.string.bh7, aVarG.h());
                            if (string4 == null) {
                                string4 = "";
                            }
                            float textSize6 = this.f145091n.getTextSize();
                            ((e) xVar6).getClass();
                            textView4.setText(a0.j(this, string4, textSize6));
                            d0 d0Var2 = new d0(getString(R.string.la6));
                            d0Var2.b(new lg(this, aVarG.h()), 0, d0Var2.length(), 17);
                            this.f145091n.append(" ");
                            this.f145091n.append(d0Var2);
                            this.f145091n.setMovementMethod(LinkMovementMethod.getInstance());
                            this.E[3] = 1;
                            String strF = aVarG.f();
                            if (strF == null) {
                                strF = "";
                            }
                            this.f145097q1 = strF.replace(" ", "");
                            z16 = true;
                            break;
                        }
                        break;
                }
                if (!this.B && !z16) {
                    V6();
                }
            } else {
                MMLimitedClearEditText mMLimitedClearEditText4 = this.f145088i;
                x90.x xVar7 = (x90.x) n0.c(x90.x.class);
                AppCompatActivity context5 = getContext();
                String str4 = this.f145116z;
                float textSize7 = this.f145088i.getTextSize();
                ((e) xVar7).getClass();
                mMLimitedClearEditText4.setText(a0.j(context5, str4, textSize7));
                this.E[6] = 1;
                if (!this.B && ((s) ((o) n0.c(o.class))).fa(1)) {
                    V6();
                }
            }
            if (this.f145088i.getHint() != null && !x8.K0(this.f145088i.getHint().toString())) {
                this.Z = this.f145088i.getHint().toString();
            }
            if (this.f145088i.getText() != null && !x8.K0(this.f145088i.getText().toString())) {
                this.Z = this.f145088i.getText().toString();
            }
        }
        if (!this.L && !this.B && ((s) ((o) n0.c(o.class))).fa(1)) {
            ((qb) zVar.a(this).a(qb.class)).G3(this.f145108w, this.f145097q1);
        }
        String string5 = getString(R.string.ya);
        if (!this.B) {
            string5 = getString(R.string.v5);
        }
        if (this.W) {
            string5 = getString(R.string.v5);
        }
        String strA = xc3.l.a(3);
        this.U.setText(string5);
        this.U.setOnClickListener(new bg(this, strA));
        this.U.setOnTouchListener(new cg(this, strA));
        setBackBtn(new dg(this));
        L6();
        if (!this.H) {
            M6();
        }
        z3 z3Var = new z3(this);
        this.Q = z3Var;
        z3Var.f197543b = this;
        if (this.W) {
            setMMTitle(R.string.hnr);
        }
        int intExtra2 = getIntent().getIntExtra("Contact_default_permission", -1);
        if (!this.L && intExtra2 > 0) {
            M6();
        }
        c7();
        if (this.f145088i.c()) {
            L6();
        } else {
            M6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean isHideVKBWhenScroll() {
        return true;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "height:%s", Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 100) {
            if (intent != null && intent.hasExtra("Contact_get_desc_report_data")) {
                this.G = intent.getIntArrayExtra("Contact_get_desc_report_data");
            }
            Z6();
            return;
        }
        if (i17 == -1 && intent != null && i16 == 600) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("result_label_id_list");
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>();
            }
            ((m) component(m.class)).B3(stringArrayListExtra, intent.getIntExtra("recommend_label_adopt_count", 0));
            List<String> listC = ((b) a.a()).c();
            if (N6(stringArrayListExtra, this.N) || N6(listC, this.M)) {
                m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "cpan[All onActivityResult], labelLists: %s", stringArrayListExtra);
                if (listC == null) {
                    listC = new ArrayList();
                }
                if (this.M == null) {
                    this.M = new ArrayList();
                }
                for (String str : listC) {
                    if (!this.M.contains(str)) {
                        ArrayList arrayList = this.R;
                        if (!arrayList.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                }
                this.M = listC;
                Iterator<String> it = stringArrayListExtra.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (this.M.contains(next)) {
                        this.M.remove(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(this.M);
                this.M.clear();
                this.M.addAll(stringArrayListExtra);
                this.M.addAll(arrayList2);
                this.N.clear();
                this.N.addAll(stringArrayListExtra);
                ArrayList arrayList3 = this.P;
                arrayList3.clear();
                ArrayList arrayList4 = this.N;
                ArrayList arrayList5 = new ArrayList();
                if (arrayList4 != null) {
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        arrayList5.add(kz2.r.aa().K1((String) it5.next()));
                    }
                }
                arrayList3.addAll(arrayList5);
                ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("contact_search_label_new_list");
                if (stringArrayListExtra2 != null) {
                    this.f145101s1.addAll(stringArrayListExtra2);
                }
                ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("contact_search_label_add_list");
                if (stringArrayListExtra3 != null) {
                    this.f145103t1.addAll(stringArrayListExtra3);
                }
                ArrayList<String> stringArrayListExtra4 = intent.getStringArrayListExtra("contact_select_label_add_list");
                if (stringArrayListExtra4 != null) {
                    this.f145107v1.addAll(stringArrayListExtra4);
                }
                ArrayList<String> stringArrayListExtra5 = intent.getStringArrayListExtra("contact_select_label_new_list");
                if (stringArrayListExtra5 != null) {
                    this.f145105u1.addAll(stringArrayListExtra5);
                }
                m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "cpan[All onActivityResult], labelLists: %s, mCurrentSelectLabelStrList: %s,mAllCanShowLabelStrList:%s.", stringArrayListExtra, this.N, this.M);
                a7(this.N);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        hideActionbarLine();
        ((k2) component(k2.class)).f370520i = true;
        initView();
        rg0.j1.i();
        xf3.c.f423002a.a("page_in", this.f145106v, ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f145108w, true), 50101);
        n8.e().a(30, this);
        n8.e().a(243, this);
        n8.e().a(h.CTRL_INDEX, this);
        ((m) component(m.class)).E3(this.f145108w, true, this.S.getUi().b(), new di5.a() { // from class: yf3.gf$$a
            @Override // di5.a
            public final Object invoke() {
                int i16 = SayHiWithSnsPermissionUI3.K1;
                SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435584d;
                sayHiWithSnsPermissionUI3.a7(sayHiWithSnsPermissionUI3.T6());
                return null;
            }
        });
        if (getIntent().getBooleanExtra("sayhi_with_sns_perm_send_verify", false)) {
            ((v1) component(v1.class)).C3(qq1.c.WeChatFriendRequestPage);
        } else {
            ((v1) component(v1.class)).C3(qq1.c.WeChatFriendVerificationProcessPge);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        n8.e().s(30, this);
        n8.e().s(243, this);
        n8.e().s(h.CTRL_INDEX, this);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int[] iArr = this.E;
        g0Var.c(14036, Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(iArr[2]), Integer.valueOf(iArr[3]), Integer.valueOf(iArr[4]), Integer.valueOf(iArr[5]), Integer.valueOf(iArr[6]), Integer.valueOf(iArr[7]), this.f145108w);
        super.onDestroy();
        removeAllOptionMenu();
        xc3.r.INSTANCE.W6("ie_ver_usr");
        z3 z3Var = this.Q;
        if (z3Var != null) {
            z3Var.d();
        }
        MMLimitedClearEditText mMLimitedClearEditText = this.f145088i;
        if (mMLimitedClearEditText != null) {
            mMLimitedClearEditText.e(this.A1);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        this.E[0] = 1;
        finish();
        ((t0) t0.f344539d).p(new of(this, false));
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n8.e().s(g61.c.CTRL_INDEX, this);
        z3 z3Var = this.Q;
        if (z3Var != null) {
            z3Var.d();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        n8.e().a(g61.c.CTRL_INDEX, this);
        z3 z3Var = this.Q;
        if (z3Var != null) {
            z3Var.e();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02d4 A[Catch: all -> 0x0102, Exception -> 0x0104, TryCatch #1 {Exception -> 0x0104, blocks: (B:163:0x0037, B:165:0x0040, B:174:0x007d, B:179:0x008f, B:181:0x00b1, B:183:0x00b5, B:185:0x00cf, B:187:0x00db, B:194:0x0106, B:196:0x010a, B:199:0x0116, B:201:0x0175, B:203:0x017d, B:209:0x0193, B:211:0x019c, B:218:0x01c2, B:220:0x01c6, B:222:0x01f5, B:224:0x01fc, B:228:0x022a, B:230:0x0251, B:223:0x01f9, B:212:0x01b0, B:214:0x01b4, B:205:0x0183, B:207:0x018b, B:208:0x0190, B:231:0x0286, B:233:0x02a6, B:235:0x02aa, B:237:0x02b3, B:239:0x02c6, B:245:0x02d4, B:251:0x02e2, B:256:0x02ee, B:257:0x0302, B:259:0x031d, B:260:0x0331, B:262:0x0337, B:264:0x033d, B:273:0x034c, B:275:0x0354, B:277:0x035d, B:281:0x039f, B:283:0x03a5, B:285:0x03b5, B:293:0x03d7, B:295:0x03dd, B:296:0x03ea, B:301:0x03f4, B:305:0x0406, B:307:0x040a, B:309:0x0424, B:310:0x0429, B:311:0x0454, B:168:0x0059, B:170:0x0062, B:173:0x0078), top: B:318:0x0037, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02e2 A[Catch: all -> 0x0102, Exception -> 0x0104, TryCatch #1 {Exception -> 0x0104, blocks: (B:163:0x0037, B:165:0x0040, B:174:0x007d, B:179:0x008f, B:181:0x00b1, B:183:0x00b5, B:185:0x00cf, B:187:0x00db, B:194:0x0106, B:196:0x010a, B:199:0x0116, B:201:0x0175, B:203:0x017d, B:209:0x0193, B:211:0x019c, B:218:0x01c2, B:220:0x01c6, B:222:0x01f5, B:224:0x01fc, B:228:0x022a, B:230:0x0251, B:223:0x01f9, B:212:0x01b0, B:214:0x01b4, B:205:0x0183, B:207:0x018b, B:208:0x0190, B:231:0x0286, B:233:0x02a6, B:235:0x02aa, B:237:0x02b3, B:239:0x02c6, B:245:0x02d4, B:251:0x02e2, B:256:0x02ee, B:257:0x0302, B:259:0x031d, B:260:0x0331, B:262:0x0337, B:264:0x033d, B:273:0x034c, B:275:0x0354, B:277:0x035d, B:281:0x039f, B:283:0x03a5, B:285:0x03b5, B:293:0x03d7, B:295:0x03dd, B:296:0x03ea, B:301:0x03f4, B:305:0x0406, B:307:0x040a, B:309:0x0424, B:310:0x0429, B:311:0x0454, B:168:0x0059, B:170:0x0062, B:173:0x0078), top: B:318:0x0037, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02ec  */
    /* JADX WARN: Type inference failed for: r27v0, types: [android.app.Activity, android.content.Context, androidx.appcompat.app.AppCompatActivity, com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity] */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.util.List] */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r28, int r29, java.lang.String r30, com.tencent.mm.modelbase.n1 r31) {
        /*
            Method dump skipped, instructions count: 1189
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        z3 z3Var = this.Q;
        if (z3Var == null || !z16) {
            return;
        }
        z3Var.e();
    }
}
