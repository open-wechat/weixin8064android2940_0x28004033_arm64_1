package lb1;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.widget.sms.EditVerifyCodeViewNew;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.dialog.d4;
import com.tencent.wxmm.v2helper;
import java.util.HashMap;
import wq4.jn5;
import wq4.kn5;

/* loaded from: classes8.dex */
public final class z3 implements wd1.b2, ib1.i0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f297334d;

    /* renamed from: e, reason: collision with root package name */
    public final nb1.g f297335e;

    /* renamed from: f, reason: collision with root package name */
    public final String f297336f;

    /* renamed from: g, reason: collision with root package name */
    public final j2 f297337g;

    /* renamed from: h, reason: collision with root package name */
    public final PhoneItem f297338h;

    /* renamed from: i, reason: collision with root package name */
    public final f0 f297339i;

    /* renamed from: m, reason: collision with root package name */
    public wd1.g2 f297340m;

    /* renamed from: n, reason: collision with root package name */
    public final int f297341n;

    /* renamed from: o, reason: collision with root package name */
    public int f297342o;

    /* renamed from: p, reason: collision with root package name */
    public final View f297343p;

    /* renamed from: q, reason: collision with root package name */
    public final FrameLayout f297344q;

    /* renamed from: r, reason: collision with root package name */
    public final EditVerifyCodeViewNew f297345r;

    /* renamed from: s, reason: collision with root package name */
    public final TextView f297346s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f297347t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f297348u;

    /* renamed from: v, reason: collision with root package name */
    public p3 f297349v;

    public z3(Context context, int i16, nb1.g windowAndroid, String appId, j2 j2Var, PhoneItem phoneItem, f0 f0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(windowAndroid, "windowAndroid");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(phoneItem, "phoneItem");
        this.f297334d = context;
        this.f297335e = windowAndroid;
        this.f297336f = appId;
        this.f297337g = j2Var;
        this.f297338h = phoneItem;
        this.f297339i = f0Var;
        int iA = lk.a(context, v2helper.VOIP_ENC_HEIGHT_LV1);
        iA = iA < i16 ? i16 : iA;
        this.f297341n = iA;
        this.f297342o = g();
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.PhoneNumberVerifyCodeDialogNew", "candidateMinHeight:%d", Integer.valueOf(i16));
        View viewInflate = View.inflate(context, R.layout.f44161fv, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f297343p = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.a0q);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.f297344q = frameLayout;
        View viewFindViewById2 = viewInflate.findViewById(R.id.a0u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        EditVerifyCodeViewNew editVerifyCodeViewNew = (EditVerifyCodeViewNew) viewFindViewById2;
        this.f297345r = editVerifyCodeViewNew;
        View viewFindViewById3 = viewInflate.findViewById(R.id.a0r);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f297346s = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.a0s);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f297347t = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.a0t);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f297348u = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.a0p);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        ((ImageView) viewFindViewById6).setOnClickListener(new l3(this));
        frameLayout.setMinimumHeight(iA);
        frameLayout.addOnLayoutChangeListener(new n3(this));
        editVerifyCodeViewNew.setCodeEditCompleteListener(new o3(this));
    }

    public static final void b(z3 z3Var, int i16) throws Resources.NotFoundException {
        z3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.PhoneNumberVerifyCodeDialogNew", "processSendSmsResp:%d", Integer.valueOf(i16));
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.PhoneNumberVerifyCodeDialogNew", "startSmsListener", null);
            p3 p3Var = z3Var.f297349v;
            if (p3Var != null) {
                p3Var.cancel();
            } else {
                z3Var.f297349v = new p3(z3Var, 60000L, 1000L);
            }
            p3 p3Var2 = z3Var.f297349v;
            if (p3Var2 != null) {
                p3Var2.start();
                return;
            }
            return;
        }
        Context context = z3Var.f297334d;
        if (i16 == 1) {
            z3Var.t();
            String string = context.getString(R.string.f46120m7);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            z3Var.p(string);
            return;
        }
        if (i16 == 2) {
            z3Var.t();
            String string2 = context.getString(R.string.f46121m8);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            z3Var.p(string2);
            return;
        }
        z3Var.t();
        String string3 = context.getString(R.string.f46120m7);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        z3Var.p(string3);
    }

    public static final void d(z3 z3Var, int i16, String str, String str2, String str3, String str4) throws Resources.NotFoundException {
        z3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.PhoneNumberVerifyCodeDialogNew", "processVerifyCodeResp:%d", Integer.valueOf(i16));
        j2 j2Var = z3Var.f297337g;
        boolean z16 = true;
        if (i16 == 0) {
            if (j2Var != null) {
                Long lValueOf = Long.valueOf(j2Var.f297193y);
                kotlin.jvm.internal.o.d(lValueOf);
                j2Var.f297193y = lValueOf.longValue() + 1;
            }
            HashMap map = new HashMap();
            map.put("errMsg", "ok");
            if (str == null) {
                str = "";
            }
            map.put("encryptedData", str);
            if (str2 == null) {
                str2 = "";
            }
            map.put("iv", str2);
            if (str3 == null) {
                str3 = "";
            }
            map.put("cloud_id", str3);
            if (str4 == null) {
                str4 = "";
            }
            map.put("data", str4);
            f0 f0Var = z3Var.f297339i;
            if (f0Var != null) {
                ((y31.g0) f0Var).a(true, map);
            }
            z3Var.dismiss();
            return;
        }
        Context context = z3Var.f297334d;
        if (i16 == 1) {
            z3Var.t();
            String string = context.getString(R.string.f46120m7);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            z3Var.p(string);
            if (j2Var == null) {
                return;
            }
            Long lValueOf2 = Long.valueOf(j2Var.f297194z);
            kotlin.jvm.internal.o.d(lValueOf2);
            j2Var.f297194z = lValueOf2.longValue() + 1;
            return;
        }
        if (i16 != 3 && i16 != 4) {
            z16 = false;
        }
        if (z16) {
            z3Var.t();
            String string2 = context.getString(R.string.m_);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            z3Var.p(string2);
            if (j2Var == null) {
                return;
            }
            Long lValueOf3 = Long.valueOf(j2Var.f297194z);
            kotlin.jvm.internal.o.d(lValueOf3);
            j2Var.f297194z = lValueOf3.longValue() + 1;
            return;
        }
        z3Var.t();
        String string3 = context.getString(R.string.f46125mc);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        z3Var.p(string3);
        if (j2Var == null) {
            return;
        }
        Long lValueOf4 = Long.valueOf(j2Var.f297194z);
        kotlin.jvm.internal.o.d(lValueOf4);
        j2Var.f297194z = lValueOf4.longValue() + 1;
    }

    @Override // wd1.b2
    public boolean a() {
        return false;
    }

    @Override // wd1.b2
    public boolean c() {
        return false;
    }

    @Override // android.content.DialogInterface
    public void cancel() {
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        wd1.g2 g2Var = this.f297340m;
        if (g2Var != null) {
            g2Var.c(this);
        }
    }

    public final void e() {
        Object systemService = this.f297334d.getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null) {
            wd1.i2 i2Var = wd1.i2.f390674a;
            Context context = this.f297343p.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            i2Var.a(context, this.f297343p, null, windowManager.getDefaultDisplay().getRotation(), this.f297335e, false);
        }
    }

    @Override // wd1.b2
    public boolean f() {
        return true;
    }

    public final int g() {
        int i16 = (int) (r0.getResources().getDisplayMetrics().heightPixels * (2 == this.f297334d.getResources().getConfiguration().orientation ? 1.0f : 0.75f));
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.PhoneNumberVerifyCodeDialogNew", "calculateMaxHeight, maxHeight: " + i16, null);
        return i16;
    }

    @Override // wd1.b2
    public View getContentView() {
        return this.f297343p;
    }

    @Override // wd1.b2
    public int getPosition() {
        return 2;
    }

    public final void h() throws Resources.NotFoundException {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Context context = this.f297334d;
        spannableStringBuilder.append((CharSequence) context.getString(R.string.f46119m6));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.setSpan(new q3(this), 0, length, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.f35365a5)), 0, length, 17);
        TextView textView = this.f297346s;
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // ib1.i0
    public void l(com.tencent.mm.plugin.appbrand.y component) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(component, "component");
        ((wd1.c0) u(component)).b(this);
        q();
    }

    @Override // wd1.b2
    public void m() {
        qd1.a.a(this.f297343p);
    }

    @Override // wd1.b2
    public void n(wd1.g2 g2Var) {
        this.f297340m = g2Var;
        e();
    }

    @Override // wd1.b2
    public void onCancel() {
    }

    public final void p(String str) throws Resources.NotFoundException {
        this.f297345r.setText("");
        TextView textView = this.f297348u;
        textView.setText(str);
        textView.setTextColor(this.f297334d.getResources().getColor(R.color.Red_90));
        h();
    }

    public final void q() throws Resources.NotFoundException {
        this.f297345r.setText("");
        Context context = this.f297334d;
        CharSequence text = context.getResources().getText(R.string.f46307s4);
        TextView textView = this.f297348u;
        textView.setText(text);
        textView.setTextColor(context.getResources().getColor(R.color.a0c));
        PhoneItem phoneItem = this.f297338h;
        this.f297347t.setText(context.getString(R.string.f46126md, phoneItem.f82303e));
        d4 d4VarD = d4.d(context, context.getString(R.string.a3u), true, null);
        boolean z16 = phoneItem.f82309n;
        String appId = this.f297336f;
        if (z16) {
            String mobile = phoneItem.f82302d;
            kotlin.jvm.internal.o.g(appId, "appId");
            kotlin.jvm.internal.o.g(mobile, "mobile");
            s3 s3Var = new s3(this, d4VarD);
            jn5 jn5Var = new jn5();
            jn5Var.f402577d = appId;
            jn5Var.f402578e = mobile;
            ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/sendverifycode", appId, jn5Var, kn5.class).u(new p(s3Var))).p(new q(s3Var));
            return;
        }
        String mobile2 = phoneItem.f82302d;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(mobile2, "mobile");
        u3 u3Var = new u3(this, d4VarD);
        jn5 jn5Var2 = new jn5();
        jn5Var2.f402577d = appId;
        jn5Var2.f402578e = mobile2;
        ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/customphone/sendverifycode", appId, jn5Var2, kn5.class).u(new n(u3Var))).p(new o(u3Var));
    }

    @Override // wd1.b2
    public void r(int i16) {
        e();
        this.f297342o = g();
    }

    public final void t() {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.PhoneNumberVerifyCodeDialogNew", "stopSmsListener", null);
        p3 p3Var = this.f297349v;
        if (p3Var != null) {
            p3Var.cancel();
        }
    }
}
