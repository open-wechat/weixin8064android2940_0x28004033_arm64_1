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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PostSnsTagMemberOptionEvent;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.half_screen.permission_view.PermissionView;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.plugin.profile.ui.widget.SayHiItemView;
import com.tencent.mm.plugin.profile.w0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.d0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.m9;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.t6;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.w7;
import com.tencent.mm.storage.x9;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.tools.q3;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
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
import oh5.n;
import p55.d;
import p61.h;
import r53.i3;
import rd5.t0;
import rg0.j1;
import sf3.k;
import sz2.m;
import u70.k2;
import w90.e;
import yf3.ff;
import yf3.oe;
import yf3.pe;
import yf3.qb;
import yf3.qe;
import yf3.te;
import yf3.ud;
import yf3.ue;
import yf3.v1;
import yf3.ve;
import yf3.we;
import yv0.w;
import zf3.f;

@d(0)
/* loaded from: classes13.dex */
public class SayHiWithSnsPermissionUI extends MMActivity implements u0, w3 {
    public static final /* synthetic */ int H1 = 0;
    public String C;
    public View D1;
    public MMLimitedClearEditText E1;
    public String F1;
    public View G1;
    public z3 N;
    public SayHiItemView Q;
    public SayHiItemView R;
    public Button S;
    public String U;
    public String V;
    public boolean X;
    public int Y;
    public int Z;

    /* renamed from: e */
    public MMLimitedClearEditText f145049e;

    /* renamed from: f */
    public String f145050f;

    /* renamed from: g */
    public TextView f145051g;

    /* renamed from: h */
    public TextView f145052h;

    /* renamed from: i */
    public MMLimitedClearEditText f145053i;

    /* renamed from: m */
    public View f145055m;

    /* renamed from: n */
    public TextView f145056n;

    /* renamed from: o */
    public View f145057o;

    /* renamed from: q */
    public String f145061q;

    /* renamed from: r */
    public String f145063r;

    /* renamed from: s */
    public String f145065s;

    /* renamed from: t */
    public String f145067t;

    /* renamed from: u */
    public String f145069u;

    /* renamed from: v */
    public int f145071v;

    /* renamed from: w */
    public boolean f145073w;

    /* renamed from: x */
    public boolean f145075x;

    /* renamed from: y */
    public boolean f145078y;

    /* renamed from: p */
    public ProgressDialog f145058p = null;

    /* renamed from: z */
    public final int[] f145081z = new int[8];
    public final int[] A = new int[6];
    public int[] B = new int[3];
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public boolean G = false;
    public boolean H = false;
    public boolean I = false;

    /* renamed from: J */
    public boolean f145048J = false;
    public List K = new ArrayList();
    public ArrayList L = new ArrayList();
    public final ArrayList M = new ArrayList();
    public final ArrayList P = new ArrayList();
    public boolean T = false;
    public int W = 0;

    /* renamed from: p0 */
    public String f145059p0 = "";

    /* renamed from: x0 */
    public List f145076x0 = new ArrayList();

    /* renamed from: y0 */
    public final HashSet f145079y0 = new HashSet();

    /* renamed from: l1 */
    public final HashSet f145054l1 = new HashSet();

    /* renamed from: p1 */
    public final HashSet f145060p1 = new HashSet();

    /* renamed from: q1 */
    public final HashSet f145062q1 = new HashSet();

    /* renamed from: r1 */
    public boolean f145064r1 = false;

    /* renamed from: s1 */
    public CharSequence f145066s1 = null;

    /* renamed from: t1 */
    public final boolean[] f145068t1 = {true};

    /* renamed from: u1 */
    public final boolean[] f145070u1 = {false};

    /* renamed from: v1 */
    public final TextWatcher f145072v1 = new we(this);

    /* renamed from: w1 */
    public final long f145074w1 = System.currentTimeMillis();

    /* renamed from: x1 */
    public int f145077x1 = 0;

    /* renamed from: y1 */
    public int f145080y1 = 1;

    /* renamed from: z1 */
    public int f145082z1 = 1;
    public int A1 = 11;
    public int B1 = 0;
    public g0 C1 = null;

    public final void K6(List list) {
        t6 t6VarD1 = w.da().d1(this.f145063r);
        d3 d3VarE0 = ((o3) n8.b().r()).e0(this.f145063r);
        if (list == null || !list.contains(this.f145063r)) {
            return;
        }
        boolean z16 = !d3VarE0.u2();
        m2.j("MicroMsg.SayHiWithSnsPermissionUI", "buildContact userName:%s contact.getContactID():%s type:%s isNewContact:%s", this.f145063r, Integer.valueOf((int) d3VarE0.f61774x2), Integer.valueOf(d3VarE0.getType()), Boolean.valueOf(z16));
        if (((int) d3VarE0.f61774x2) == 0) {
            d3VarE0 = r.e(t6VarD1);
            d3VarE0.c2(this.f145063r);
            if (!(((o3) n8.b().r()).i0(d3VarE0) > 0)) {
                m2.e("MicroMsg.SayHiWithSnsPermissionUI", "canAddContact fail, insert fail", null);
                return;
            }
        }
        b2.k0(d3VarE0);
        ((x) n8.f()).h();
        w.aa().m1(this.f145063r, 1);
        if (z16) {
            r.k(this.f145063r, this.f145071v, "sayhiui1");
        }
    }

    public void L6() {
        this.S.setEnabled(false);
        this.S.setTextColor(getResources().getColor(R.color.BW_0_Alpha_0_2));
        this.S.setBackground(getDrawable(R.drawable.jy));
    }

    public void M6() {
        this.S.setEnabled(true);
        this.S.setTextColor(getResources().getColor(R.color.io));
        this.S.setBackground(getDrawable(R.drawable.jk));
    }

    public final boolean N6() {
        return ((s) ((o) n0.c(o.class))).fa(1);
    }

    public final boolean O6(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(list);
        arrayList2.addAll(list2);
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        return !arrayList.equals(arrayList2);
    }

    public final void P6() {
        PermissionView permissionView = ((og3.d) z.f207384a.a(this).a(og3.d.class)).f319482d;
        boolean z16 = false;
        if (permissionView != null) {
            if ((permissionView.permission & 2) != 0) {
                z16 = true;
            }
        }
        if (this.H && z16) {
            if (!((com.tencent.mm.plugin.sns.storage.m2) q0.f()).d1(this.f145063r, 5L)) {
                d3 d3VarN = ((o3) n8.b().r()).n(this.f145063r, true);
                LinkedList linkedList = new LinkedList();
                linkedList.add(d3VarN.h1());
                PostSnsTagMemberOptionEvent postSnsTagMemberOptionEvent = new PostSnsTagMemberOptionEvent();
                qo qoVar = postSnsTagMemberOptionEvent.f51969g;
                qoVar.f213939e = linkedList;
                qoVar.f213935a = 1;
                qoVar.f213936b = 5L;
                qoVar.f213938d = true;
                postSnsTagMemberOptionEvent.e();
            }
        }
        if (this.f145073w) {
            String strTrim = this.f145049e.getText().toString().trim();
            if (x8.K0(strTrim) || strTrim.equals(this.f145066s1) || !x8.K0(this.f145061q)) {
                n8.b().q().w(294913, "");
            } else {
                n8.b().q().w(294913, strTrim);
            }
        }
    }

    public final void Q6() {
        if (m2.k()) {
            StringBuilder sb6 = new StringBuilder("dismissTipDialog ");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.j("MicroMsg.SayHiWithSnsPermissionUI", sb6.toString(), null);
        } else {
            m2.j("MicroMsg.SayHiWithSnsPermissionUI", "dismissTipDialog", null);
        }
        ProgressDialog progressDialog = this.f145058p;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f145058p = null;
        }
    }

    public void R6(long j16) {
        if (j16 == 1) {
            ((k2) z.f207384a.a(this).a(k2.class)).M3(T6(), ((qb) z.f207384a.a(this).a(qb.class)).D3(), null);
            ((v1) component(v1.class)).B3();
        }
        ((t0) t0.f344539d).g(new oe(this, j16));
    }

    public final List S6(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                arrayList2.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            } catch (Exception e16) {
                m2.e("MicroMsg.SayHiWithSnsPermissionUI", "getLabelIdList, %s", e16.getMessage());
            }
        }
        return arrayList2;
    }

    public final String T6() {
        MMLimitedClearEditText mMLimitedClearEditText = this.f145053i;
        String string = (mMLimitedClearEditText == null || mMLimitedClearEditText.getText() == null) ? "" : this.f145053i.getText().toString();
        return (x8.K0(string) || string.length() <= 50) ? string : string.substring(0, 50);
    }

    public final String U6() {
        String strTrim = this.f145049e.getText().toString().trim();
        return q3.e(this.f145049e.getText().toString(), com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2) <= 100 ? strTrim : strTrim.substring(0, 100);
    }

    public final ArrayList V6() {
        v9 v9VarG0;
        if (this.L == null) {
            return null;
        }
        v9 v9VarG02 = ((x9) n8.b().C()).G0(this.f145063r);
        String str = v9VarG02 != null ? v9VarG02.field_contactLabels : null;
        if (x8.K0(str)) {
            d3 d3VarN = ((o3) n8.b().r()).n(this.f145063r, true);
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

    public void W6(boolean z16, String str) {
        Intent intent = new Intent(this, (Class<?>) SayHiWithSnsPermissionUI.class);
        intent.putExtras(getIntent().getExtras());
        intent.putExtra("Contact_IsForceVerifyFriend", true);
        int iB3 = ((og3.d) z.f207384a.a(this).a(og3.d.class)).B3();
        if (z16) {
            if (str != null && !str.isEmpty()) {
                intent.putExtra("AntispamTicket", str);
            }
            intent.putExtra("sayhi_with_sns_perm_send_verify", true);
        }
        intent.putExtra("Contact_default_permission", iB3);
        intent.putExtra("Contact_RemarkName", T6());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "gotoSelfPageWithoutDialog", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "gotoSelfPageWithoutDialog", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    public final boolean X6() {
        this.A[0] = 1;
        t6 t6VarD1 = w.da().d1(this.f145063r);
        if (t6VarD1 == null) {
            return false;
        }
        r rVarB = r.b(this, t6VarD1);
        if (x8.K0(rVarB.f215594b) || rVarB.f215594b.equals(getString(R.string.fbh))) {
            return false;
        }
        final String str = rVarB.f215594b;
        this.C = str;
        if (N6()) {
            ((k2) z.f207384a.a(this).a(k2.class)).K3(this.f145063r, new di5.a() { // from class: yf3.ge$$i
                @Override // di5.a
                public final Object invoke() {
                    return this.f435581d.f145053i.getEditText();
                }
            }, new di5.a() { // from class: yf3.ge$$j
                @Override // di5.a
                public final Object invoke() {
                    int i16 = SayHiWithSnsPermissionUI.H1;
                    SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435582d;
                    sayHiWithSnsPermissionUI.getClass();
                    return ((qb) d05.z.f207384a.a(sayHiWithSnsPermissionUI).a(qb.class)).D3();
                }
            }, new di5.a() { // from class: yf3.ge$$k
                @Override // di5.a
                public final Object invoke() {
                    int i16 = SayHiWithSnsPermissionUI.H1;
                    SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435583d;
                    sayHiWithSnsPermissionUI.getClass();
                    if (((qb) d05.z.f207384a.a(sayHiWithSnsPermissionUI).a(qb.class)).f435866d != null) {
                        return Boolean.valueOf(!r0.f());
                    }
                    kotlin.jvm.internal.o.o("editPhoneNumberView");
                    throw null;
                }
            }, new l() { // from class: yf3.ge$$b
                @Override // di5.l
                public final Object invoke(Object obj) {
                    int i16 = SayHiWithSnsPermissionUI.H1;
                    SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435573d;
                    sayHiWithSnsPermissionUI.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "onclick AddPhone", null);
                    return Boolean.valueOf(((qb) d05.z.f207384a.a(sayHiWithSnsPermissionUI).a(qb.class)).B3((String) obj));
                }
            }, null, new di5.a() { // from class: yf3.ge$$g
                @Override // di5.a
                public final Object invoke() {
                    int i16 = SayHiWithSnsPermissionUI.H1;
                    this.f435578d.Z6(str);
                    return null;
                }
            });
        } else {
            Z6(str);
        }
        this.f145081z[3] = 3;
        this.f145075x = true;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y6(boolean r9) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI.Y6(boolean):void");
    }

    public final void Z6(String str) {
        View view = this.f145055m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "setRecomRemarkTipSelect", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "setRecomRemarkTipSelect", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f145056n;
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        String string = getString(R.string.bh9, str);
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        float textSize = this.f145056n.getTextSize();
        ((e) xVar).getClass();
        textView.setText(a0.j(this, string, textSize));
        d0 d0Var = new d0(getString(R.string.la7));
        d0Var.b(new ff(this, str), 0, d0Var.length(), 17);
        this.f145056n.append(" ");
        this.f145056n.append(d0Var);
        this.f145056n.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void a7() {
        String str;
        SayHiItemView sayHiItemView = (SayHiItemView) ((n) ((og3.c) z.f207384a.a(this).a(og3.c.class)).f319480d).getValue();
        boolean z16 = (sayHiItemView != null ? sayHiItemView.getContent() : null) != null;
        int[] iArr = this.A;
        if (z16) {
            iArr[5] = 1;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f145063r, true);
        v9 v9VarG0 = ((x9) ((u1) ((i3) j1.s(i3.class))).Ra()).G0(this.f145063r);
        if (v9VarG0 == null || (str = v9VarG0.field_conDescription) == null) {
            str = "";
        }
        if (x8.K0(str) && d3VarN != null) {
            str = d3VarN.f248410r1;
        }
        if (this.R != null) {
            iArr[4] = q3.g(str);
            this.R.setImageDrawable(com.tencent.mm.plugin.profile.j1.f144791a.c(d3VarN, this));
            this.R.setContent(str);
        }
    }

    public final void b7(List list) {
        ArrayList arrayList = (ArrayList) ((m) component(m.class)).K3(list);
        if (arrayList.isEmpty()) {
            this.Q.setContent("");
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        while (i16 < arrayList.size()) {
            sb6.append((String) arrayList.get(i16));
            sb6.append(i16 < arrayList.size() + (-1) ? "\uff0c" : "");
            i16++;
        }
        this.Q.setContent(sb6.toString());
    }

    public final void c7(String str, int i16, long j16) {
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
        return R.layout.chk;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet(super.importUIComponents());
        hashSet.add(f.class);
        hashSet.add(qb.class);
        hashSet.add(k2.class);
        hashSet.add(ud.class);
        hashSet.add(m.class);
        hashSet.add(og3.d.class);
        hashSet.add(k.class);
        hashSet.add(og3.c.class);
        hashSet.add(v1.class);
        hashSet.add(u70.b.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        SpannableString spannableStringJ;
        d3 d3VarN;
        boolean z16 = false;
        this.f145073w = getIntent().getBooleanExtra("sayhi_with_sns_perm_send_verify", false);
        this.f145078y = getIntent().getBooleanExtra("sayhi_with_sns_perm_add_remark", false);
        this.f145063r = getIntent().getStringExtra("Contact_User");
        this.f145071v = getIntent().getIntExtra("Contact_Scene", 9);
        this.f145061q = getIntent().getStringExtra("room_name");
        String stringExtra = getIntent().getStringExtra("Contact_RemarkName");
        this.f145069u = stringExtra;
        this.V = stringExtra;
        this.f145067t = getIntent().getStringExtra("Contact_Nick");
        this.f145065s = getIntent().getStringExtra("Contact_RoomNickname");
        this.f145055m = findViewById(R.id.jp7);
        this.f145056n = (TextView) findViewById(R.id.jp8);
        this.S = (Button) findViewById(R.id.g68);
        boolean z17 = w0.d(this.f145063r) && !getIntent().getBooleanExtra("Contact_IsForceVerifyFriend", false);
        this.I = z17;
        this.f145048J = !z17 && this.f145073w;
        this.R = (SayHiItemView) findViewById(R.id.tt2);
        SayHiItemView sayHiItemView = (SayHiItemView) findViewById(R.id.tt7);
        this.Q = sayHiItemView;
        if (sayHiItemView != null) {
            sayHiItemView.getUi().b().setId(R.id.tba);
            if (d3.d4(this.f145063r)) {
                m2.j("MicroMsg.SayHiWithSnsPermissionUI", "initLabelPanelAll, isOpenIM, userName: %s.", this.f145063r);
                this.Q.setVisibility(8);
                SayHiItemView sayHiItemView2 = this.R;
                if (sayHiItemView2 != null) {
                    sayHiItemView2.setVisibility(8);
                }
            } else {
                this.Q.setOnClickListener(new View.OnClickListener() { // from class: yf3.ge$$d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i16 = SayHiWithSnsPermissionUI.H1;
                        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435575d;
                        sayHiWithSnsPermissionUI.getClass();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", sayHiWithSnsPermissionUI, array);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "cpan[All startContactLabelUI].", null);
                        Intent intent = new Intent();
                        ArrayList<String> arrayList2 = sayHiWithSnsPermissionUI.L;
                        if (arrayList2 != null) {
                            intent.putStringArrayListExtra("label_str_list", arrayList2);
                        }
                        sayHiWithSnsPermissionUI.X = true;
                        intent.putExtra("save_label_to_contact_on_prepage", false);
                        intent.putExtra("label_username", sayHiWithSnsPermissionUI.f145063r);
                        intent.putExtra("is_stranger", true);
                        ((sz2.m) sayHiWithSnsPermissionUI.component(sz2.m.class)).J3(600, intent, false, sayHiWithSnsPermissionUI.L);
                        ie0.a.h(sayHiWithSnsPermissionUI, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                this.R.setOnClickListener(new View.OnClickListener() { // from class: yf3.ge$$e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i16 = SayHiWithSnsPermissionUI.H1;
                        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435576d;
                        sayHiWithSnsPermissionUI.getClass();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", sayHiWithSnsPermissionUI, array);
                        Intent intent = new Intent();
                        intent.setClass(sayHiWithSnsPermissionUI.getContext(), AddDescriptionUI.class);
                        intent.putExtra("Contact_User", sayHiWithSnsPermissionUI.f145063r);
                        intent.putExtra("Contact_verify_string", sayHiWithSnsPermissionUI.C);
                        j15.c cVar = new j15.c();
                        cVar.d(intent);
                        cVar.f276078a.f276079a = sayHiWithSnsPermissionUI;
                        cVar.a(AddDescriptionUI.class.getName());
                        cVar.g(100);
                        HashMap map = new HashMap();
                        map.put("note_sid", (String) ((oh5.n) ((u70.b) sayHiWithSnsPermissionUI.component(u70.b.class)).f370432d).getValue());
                        map.put("add_username", sayHiWithSnsPermissionUI.f145063r);
                        map.put("view_id", "add_describe_float");
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_exp", map, 33926);
                        ie0.a.h(sayHiWithSnsPermissionUI, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                this.K = kz2.r.aa().v1();
                ArrayList arrayListV6 = V6();
                if (arrayListV6 != null) {
                    this.L.addAll(arrayListV6);
                    ArrayList arrayList = this.M;
                    ArrayList arrayList2 = this.L;
                    ArrayList arrayList3 = new ArrayList();
                    if (arrayList2 != null) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(kz2.r.aa().K1((String) it.next()));
                        }
                    }
                    arrayList.addAll(arrayList3);
                }
                List list = this.K;
                if (list != null) {
                    this.Y = list.size();
                }
                if (arrayListV6 != null) {
                    this.Z = arrayListV6.size();
                    this.f145076x0.addAll(arrayListV6);
                }
                b7(arrayListV6);
            }
        }
        m2.j("MicroMsg.SayHiWithSnsPermissionUI", "onCreate isCurrentHappenChatting:%s needVerify:%s", Boolean.valueOf(this.I), Boolean.valueOf(this.f145073w));
        this.D = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("MMSocialBlackListFlag", 1) == 1;
        d3 d3VarN2 = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f145063r, true);
        j1.u().d().r(y2.USERINFO_EXCEED_FRIEND_LIMIT_FLAG_INT_SYNC, 0);
        z zVar = z.f207384a;
        ((qb) zVar.a(this).a(qb.class)).F3();
        findViewById(R.id.at4).setOnClickListener(new pe(this));
        this.R.setContent(d3VarN2.f248410r1);
        a7();
        this.H = d3.d4(this.f145063r);
        ((og3.d) zVar.a(this).a(og3.d.class)).getClass();
        if (this.f145073w) {
            this.f145049e = (MMLimitedClearEditText) findViewById(R.id.m9y);
            this.f145051g = (TextView) findViewById(R.id.mnm);
            this.f145052h = (TextView) findViewById(R.id.c8o);
            if (this.f145048J) {
                ((ud) component(ud.class)).J3(new di5.a() { // from class: yf3.ge$$h
                    @Override // di5.a
                    public final Object invoke() {
                        this.f435580d.G = true;
                        return null;
                    }
                });
            }
            String strM = w1.m();
            String string = getString(R.string.iih);
            if (string.length() + strM.length() > 50) {
                strM = strM.substring(0, 50 - string.length());
            }
            if (x8.K0(this.f145061q) || (d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f145061q, true)) == null || x8.K0(d3VarN.S0())) {
                spannableStringJ = null;
            } else {
                String strI0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().g1(this.f145061q).I0(w1.s());
                if (x8.J0(strI0)) {
                    strI0 = strM;
                }
                m2.j("MicroMsg.SayHiWithSnsPermissionUI", "chatroomName:%s nick:%s", this.f145061q, d3VarN.S0());
                x90.x xVar = (x90.x) n0.c(x90.x.class);
                AppCompatActivity context = getContext();
                String string2 = getResources().getString(R.string.iii, d3VarN.S0(), strI0);
                float textSize = this.f145049e.getTextSize();
                ((e) xVar).getClass();
                spannableStringJ = a0.j(context, string2, textSize);
                this.f145066s1 = spannableStringJ;
            }
            if (x8.J0(this.f145066s1)) {
                x90.x xVar2 = (x90.x) n0.c(x90.x.class);
                AppCompatActivity context2 = getContext();
                String str = String.format(string, strM);
                float textSize2 = this.f145049e.getTextSize();
                ((e) xVar2).getClass();
                this.f145066s1 = a0.j(context2, str, textSize2);
            }
            if (x8.J0(spannableStringJ)) {
                this.f145049e.setText(this.f145066s1);
            } else {
                x90.x xVar3 = (x90.x) n0.c(x90.x.class);
                AppCompatActivity context3 = getContext();
                float textSize3 = this.f145049e.getTextSize();
                ((e) xVar3).getClass();
                this.f145049e.setText(a0.j(context3, spannableStringJ, textSize3));
            }
            this.f145050f = this.f145049e.getText().toString();
            this.f145049e.b(new qe(this));
        }
        MMLimitedClearEditText mMLimitedClearEditText = this.f145049e;
        if (mMLimitedClearEditText == null || !(mMLimitedClearEditText.getParent() instanceof LinearLayout)) {
            m2.j("MicroMsg.SayHiWithSnsPermissionUI", "updateSayHiContextVisiable", null);
        } else {
            m2.j("MicroMsg.SayHiWithSnsPermissionUI", "updateSayHiContextVisiable, needVerify = %s, sayHiContent= %s, isNeedSendSayHiContext= %s.", Boolean.valueOf(this.f145073w), Boolean.valueOf(this.I), Boolean.valueOf(this.f145048J));
            if (this.f145048J) {
                ((LinearLayout) this.f145049e.getParent()).setVisibility(0);
            } else {
                ((LinearLayout) this.f145049e.getParent()).setVisibility(8);
            }
        }
        if (this.f145078y) {
            MMLimitedClearEditText mMLimitedClearEditText2 = (MMLimitedClearEditText) findViewById(R.id.m_1);
            this.f145053i = mMLimitedClearEditText2;
            ((LinearLayout) mMLimitedClearEditText2.getParent()).setVisibility(0);
            this.f145057o = findViewById(R.id.trv);
            this.f145053i.b(this.f145072v1);
            if (!this.f145073w) {
                this.f145053i.clearFocus();
            }
            if (this.f145073w) {
                setMMTitle(R.string.hny);
            } else {
                setMMTitle(R.string.hnq);
                this.f145081z[0] = 1;
            }
            if (x8.K0(this.f145069u)) {
                if (!x8.K0(this.f145067t)) {
                    MMLimitedClearEditText mMLimitedClearEditText3 = this.f145053i;
                    x90.x xVar4 = (x90.x) n0.c(x90.x.class);
                    AppCompatActivity context4 = getContext();
                    String str2 = this.f145067t;
                    float textSize4 = this.f145053i.getTextSize();
                    ((e) xVar4).getClass();
                    mMLimitedClearEditText3.setHint(a0.j(context4, str2, textSize4));
                    this.f145053i.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yf3.ge$$c
                        @Override // android.view.View.OnFocusChangeListener
                        public final void onFocusChange(View view, boolean z18) {
                            SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435574d;
                            if (z18) {
                                sayHiWithSnsPermissionUI.T = true;
                            } else {
                                int i16 = SayHiWithSnsPermissionUI.H1;
                                sayHiWithSnsPermissionUI.getClass();
                            }
                        }
                    });
                }
                switch (this.f145071v) {
                    case 8:
                    case 14:
                        if (!x8.K0(this.f145065s) && !this.f145065s.equals(this.f145053i.getText().toString())) {
                            this.A[0] = 2;
                            View view = this.f145055m;
                            ArrayList arrayList4 = new ArrayList();
                            ThreadLocal threadLocal = c.f279565a;
                            arrayList4.add(0);
                            Collections.reverse(arrayList4);
                            ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "initChatroomNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList4.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "initChatroomNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            TextView textView = this.f145056n;
                            x90.x xVar5 = (x90.x) n0.c(x90.x.class);
                            String string3 = getString(R.string.bh6, this.f145065s);
                            String str3 = string3 != null ? string3 : "";
                            float textSize5 = this.f145056n.getTextSize();
                            ((e) xVar5).getClass();
                            textView.setText(a0.j(this, str3, textSize5));
                            d0 d0Var = new d0(getString(R.string.la6));
                            d0Var.b(new ff(this, this.f145065s), 0, d0Var.length(), 17);
                            this.f145056n.append(" ");
                            this.f145056n.append(d0Var);
                            this.f145056n.setMovementMethod(LinkMovementMethod.getInstance());
                            this.f145081z[3] = 2;
                            z16 = true;
                            break;
                        }
                        break;
                    case 10:
                    case 11:
                    case 13:
                        rz0.a aVarG = nz0.k.aa().g(this.f145063r);
                        if (aVarG != null && !x8.K0(aVarG.h()) && !aVarG.h().equals(this.f145053i.getText().toString())) {
                            View view2 = this.f145055m;
                            ArrayList arrayList5 = new ArrayList();
                            ThreadLocal threadLocal2 = c.f279565a;
                            arrayList5.add(0);
                            Collections.reverse(arrayList5);
                            ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "initMobileNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "initMobileNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            TextView textView2 = this.f145056n;
                            x90.x xVar6 = (x90.x) n0.c(x90.x.class);
                            String string4 = getString(R.string.bh7, aVarG.h());
                            if (string4 == null) {
                                string4 = "";
                            }
                            float textSize6 = this.f145056n.getTextSize();
                            ((e) xVar6).getClass();
                            textView2.setText(a0.j(this, string4, textSize6));
                            d0 d0Var2 = new d0(getString(R.string.la6));
                            d0Var2.b(new ff(this, aVarG.h()), 0, d0Var2.length(), 17);
                            this.f145056n.append(" ");
                            this.f145056n.append(d0Var2);
                            this.f145056n.setMovementMethod(LinkMovementMethod.getInstance());
                            this.f145081z[3] = 1;
                            String strF = aVarG.f();
                            if (strF == null) {
                                strF = "";
                            }
                            this.f145059p0 = strF.replace(" ", "");
                            z16 = true;
                            break;
                        }
                        break;
                    case 18:
                        this.A[0] = 1;
                        w7[] w7VarArrS0 = w.fa().S0(this.f145063r, 1);
                        w7 w7Var = w7VarArrS0 != null ? w7VarArrS0[0] : null;
                        if (w7Var != null) {
                            String str4 = w7Var.field_sayhicontent;
                            this.C = str4;
                            if (!x8.K0(str4) && !N6()) {
                                Z6(str4);
                                this.f145081z[3] = 3;
                                this.f145075x = true;
                                z16 = true;
                                break;
                            }
                        }
                        break;
                    case 22:
                    case 23:
                    case 24:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                        this.A[0] = 1;
                        m9[] m9VarArrO0 = w.ga().O0(this.f145063r, 1);
                        m9 m9Var = m9VarArrO0 != null ? m9VarArrO0[0] : null;
                        if (m9Var != null) {
                            String str5 = r.c(this, m9Var).f215594b;
                            this.C = str5;
                            if (!x8.K0(str5) && !N6()) {
                                Z6(str5);
                                this.f145081z[3] = 3;
                                this.f145075x = true;
                                z16 = true;
                                break;
                            }
                        }
                        break;
                }
                if (!this.f145073w && !z16) {
                    X6();
                }
            } else {
                MMLimitedClearEditText mMLimitedClearEditText4 = this.f145053i;
                x90.x xVar7 = (x90.x) n0.c(x90.x.class);
                AppCompatActivity context5 = getContext();
                String str6 = this.f145069u;
                float textSize7 = this.f145053i.getTextSize();
                ((e) xVar7).getClass();
                mMLimitedClearEditText4.setText(a0.j(context5, str6, textSize7));
                this.f145081z[6] = 1;
                if (!this.f145073w && N6()) {
                    X6();
                }
            }
            if (this.f145053i.getHint() != null && !x8.K0(this.f145053i.getHint().toString())) {
                this.U = this.f145053i.getHint().toString();
            }
            if (this.f145053i.getText() != null && !x8.K0(this.f145053i.getText().toString())) {
                this.U = this.f145053i.getText().toString();
            }
        }
        if (!this.H && !this.f145073w && N6()) {
            ((qb) zVar.a(this).a(qb.class)).G3(this.f145063r, this.f145059p0);
        }
        String string5 = getString(R.string.ya);
        if (!this.f145073w) {
            string5 = getString(R.string.v5);
        }
        if (this.I) {
            string5 = getString(R.string.v5);
        }
        String strA = xc3.l.a(3);
        this.S.setText(string5);
        this.S.setOnClickListener(new te(this, strA));
        this.S.setOnTouchListener(new ue(this, strA));
        M6();
        setBackBtn(new ve(this));
        z3 z3Var = new z3(this);
        this.N = z3Var;
        z3Var.f197543b = this;
        if (this.I) {
            setMMTitle(R.string.hnr);
        }
        if (this.f145053i.c()) {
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
        m2.j("MicroMsg.SayHiWithSnsPermissionUI", "height:%s", Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 100) {
            if (intent != null && intent.hasExtra("Contact_get_desc_report_data")) {
                this.B = intent.getIntArrayExtra("Contact_get_desc_report_data");
            }
            a7();
            return;
        }
        if ((i17 == -1 || intent == null) && i16 == 600 && intent != null) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("result_label_id_list");
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>();
            }
            ((m) component(m.class)).B3(stringArrayListExtra, intent.getIntExtra("recommend_label_adopt_count", 0));
            List<String> listC = ((b) a.a()).c();
            if (O6(stringArrayListExtra, this.L) || O6(listC, this.K)) {
                m2.j("MicroMsg.SayHiWithSnsPermissionUI", "cpan[All onActivityResult], labelLists: %s", stringArrayListExtra);
                if (listC == null) {
                    listC = new ArrayList();
                }
                if (this.K == null) {
                    this.K = new ArrayList();
                }
                for (String str : listC) {
                    if (!this.K.contains(str)) {
                        ArrayList arrayList = this.P;
                        if (!arrayList.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                }
                this.K = listC;
                Iterator<String> it = stringArrayListExtra.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (this.K.contains(next)) {
                        this.K.remove(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(this.K);
                this.K.clear();
                this.K.addAll(stringArrayListExtra);
                this.K.addAll(arrayList2);
                this.L.clear();
                this.L.addAll(stringArrayListExtra);
                ArrayList arrayList3 = this.M;
                arrayList3.clear();
                ArrayList arrayList4 = this.L;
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
                    this.f145079y0.addAll(stringArrayListExtra2);
                }
                ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("contact_search_label_add_list");
                if (stringArrayListExtra3 != null) {
                    this.f145054l1.addAll(stringArrayListExtra3);
                }
                ArrayList<String> stringArrayListExtra4 = intent.getStringArrayListExtra("contact_select_label_add_list");
                if (stringArrayListExtra4 != null) {
                    this.f145062q1.addAll(stringArrayListExtra4);
                }
                ArrayList<String> stringArrayListExtra5 = intent.getStringArrayListExtra("contact_select_label_new_list");
                if (stringArrayListExtra5 != null) {
                    this.f145060p1.addAll(stringArrayListExtra5);
                }
                m2.j("MicroMsg.SayHiWithSnsPermissionUI", "cpan[All onActivityResult], labelLists: %s, mCurrentSelectLabelStrList: %s,mAllCanShowLabelStrList:%s.", stringArrayListExtra, this.L, this.K);
                b7(this.L);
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
        j1.i();
        xf3.c.f423002a.a("page_in", this.f145061q, ((u1) ((i3) j1.s(i3.class))).fa().n(this.f145063r, true), 50101);
        n8.e().a(30, this);
        n8.e().a(243, this);
        n8.e().a(h.CTRL_INDEX, this);
        ((m) component(m.class)).E3(this.f145063r, true, this.Q.getUi().b(), new di5.a() { // from class: yf3.ge$$a
            @Override // di5.a
            public final Object invoke() {
                int i16 = SayHiWithSnsPermissionUI.H1;
                SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435572d;
                sayHiWithSnsPermissionUI.b7(sayHiWithSnsPermissionUI.V6());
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
        int[] iArr = this.f145081z;
        g0Var.c(14036, Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(iArr[2]), Integer.valueOf(iArr[3]), Integer.valueOf(iArr[4]), Integer.valueOf(iArr[5]), Integer.valueOf(iArr[6]), Integer.valueOf(iArr[7]), this.f145063r);
        super.onDestroy();
        removeAllOptionMenu();
        xc3.r.INSTANCE.W6("ie_ver_usr");
        z3 z3Var = this.N;
        if (z3Var != null) {
            z3Var.d();
        }
        MMLimitedClearEditText mMLimitedClearEditText = this.f145053i;
        if (mMLimitedClearEditText != null) {
            mMLimitedClearEditText.e(this.f145072v1);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        this.f145081z[0] = 1;
        finish();
        Y6(false);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n8.e().s(g61.c.CTRL_INDEX, this);
        z3 z3Var = this.N;
        if (z3Var != null) {
            z3Var.d();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        n8.e().a(g61.c.CTRL_INDEX, this);
        z3 z3Var = this.N;
        if (z3Var != null) {
            z3Var.e();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0260 A[Catch: all -> 0x02fe, Exception -> 0x0306, TRY_ENTER, TryCatch #5 {Exception -> 0x0306, blocks: (B:225:0x0041, B:248:0x00b8, B:258:0x00d2, B:263:0x00e1, B:280:0x0158, B:282:0x015c, B:298:0x01e5, B:310:0x0218, B:320:0x0263, B:319:0x0260, B:302:0x0202, B:291:0x01d5, B:297:0x01e3, B:247:0x00b3), top: B:435:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x028a A[Catch: all -> 0x04f5, Exception -> 0x04f8, TryCatch #1 {all -> 0x04f5, blocks: (B:430:0x051d, B:324:0x0282, B:326:0x028a, B:334:0x0299, B:338:0x029f, B:340:0x02c2, B:350:0x030e, B:352:0x032e, B:354:0x0332, B:356:0x033b, B:358:0x034e, B:364:0x035c, B:370:0x036a, B:375:0x0376, B:376:0x038a, B:378:0x039c, B:383:0x03bb, B:385:0x03c3, B:387:0x03cc, B:391:0x040e, B:395:0x042c, B:400:0x044f, B:406:0x0461, B:408:0x0467, B:409:0x0474, B:414:0x047e, B:418:0x0491, B:420:0x0495, B:422:0x04af, B:423:0x04be, B:428:0x04fb), top: B:435:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x02c2 A[Catch: all -> 0x04f5, Exception -> 0x04f8, TryCatch #1 {all -> 0x04f5, blocks: (B:430:0x051d, B:324:0x0282, B:326:0x028a, B:334:0x0299, B:338:0x029f, B:340:0x02c2, B:350:0x030e, B:352:0x032e, B:354:0x0332, B:356:0x033b, B:358:0x034e, B:364:0x035c, B:370:0x036a, B:375:0x0376, B:376:0x038a, B:378:0x039c, B:383:0x03bb, B:385:0x03c3, B:387:0x03cc, B:391:0x040e, B:395:0x042c, B:400:0x044f, B:406:0x0461, B:408:0x0467, B:409:0x0474, B:414:0x047e, B:418:0x0491, B:420:0x0495, B:422:0x04af, B:423:0x04be, B:428:0x04fb), top: B:435:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x035c A[Catch: all -> 0x04f5, Exception -> 0x04f8, TryCatch #1 {all -> 0x04f5, blocks: (B:430:0x051d, B:324:0x0282, B:326:0x028a, B:334:0x0299, B:338:0x029f, B:340:0x02c2, B:350:0x030e, B:352:0x032e, B:354:0x0332, B:356:0x033b, B:358:0x034e, B:364:0x035c, B:370:0x036a, B:375:0x0376, B:376:0x038a, B:378:0x039c, B:383:0x03bb, B:385:0x03c3, B:387:0x03cc, B:391:0x040e, B:395:0x042c, B:400:0x044f, B:406:0x0461, B:408:0x0467, B:409:0x0474, B:414:0x047e, B:418:0x0491, B:420:0x0495, B:422:0x04af, B:423:0x04be, B:428:0x04fb), top: B:435:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x036a A[Catch: all -> 0x04f5, Exception -> 0x04f8, TryCatch #1 {all -> 0x04f5, blocks: (B:430:0x051d, B:324:0x0282, B:326:0x028a, B:334:0x0299, B:338:0x029f, B:340:0x02c2, B:350:0x030e, B:352:0x032e, B:354:0x0332, B:356:0x033b, B:358:0x034e, B:364:0x035c, B:370:0x036a, B:375:0x0376, B:376:0x038a, B:378:0x039c, B:383:0x03bb, B:385:0x03c3, B:387:0x03cc, B:391:0x040e, B:395:0x042c, B:400:0x044f, B:406:0x0461, B:408:0x0467, B:409:0x0474, B:414:0x047e, B:418:0x0491, B:420:0x0495, B:422:0x04af, B:423:0x04be, B:428:0x04fb), top: B:435:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0374  */
    /* JADX WARN: Type inference failed for: r2v60, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r32v0, types: [android.app.Activity, android.content.Context, androidx.appcompat.app.AppCompatActivity, com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity] */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r33, int r34, java.lang.String r35, com.tencent.mm.modelbase.n1 r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        z3 z3Var = this.N;
        if (z3Var == null || !z16) {
            return;
        }
        z3Var.e();
    }
}
