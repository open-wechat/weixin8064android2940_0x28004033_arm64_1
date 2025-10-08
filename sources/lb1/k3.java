package lb1;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.ui.widget.dialog.d4;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashMap;
import wq4.jn5;
import wq4.kn5;

/* loaded from: classes8.dex */
public final class k3 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f297201a;

    /* renamed from: b, reason: collision with root package name */
    public final String f297202b;

    /* renamed from: c, reason: collision with root package name */
    public final j2 f297203c;

    /* renamed from: d, reason: collision with root package name */
    public final PhoneItem f297204d;

    /* renamed from: e, reason: collision with root package name */
    public final f0 f297205e;

    /* renamed from: f, reason: collision with root package name */
    public final View f297206f;

    /* renamed from: g, reason: collision with root package name */
    public final EditText f297207g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f297208h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f297209i;

    /* renamed from: j, reason: collision with root package name */
    public m2 f297210j;

    /* renamed from: k, reason: collision with root package name */
    public final int f297211k;

    /* renamed from: l, reason: collision with root package name */
    public final int f297212l;

    public k3(Context context, String appId, j2 j2Var, String ext_desc, PhoneItem phoneItem, f0 f0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(ext_desc, "ext_desc");
        kotlin.jvm.internal.o.g(phoneItem, "phoneItem");
        this.f297201a = context;
        this.f297202b = appId;
        this.f297203c = j2Var;
        this.f297204d = phoneItem;
        this.f297205e = f0Var;
        this.f297211k = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        this.f297212l = 1000;
        Object systemService = context.getSystemService("layout_inflater");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.f44205hf, (ViewGroup) null);
        this.f297206f = viewInflate;
        this.f297207g = viewInflate != null ? (EditText) viewInflate.findViewById(R.id.a0u) : null;
        this.f297209i = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.a0v) : null;
        this.f297208h = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.a08) : null;
    }

    public static final void a(k3 k3Var, String str) {
        k3Var.getClass();
        HashMap map = new HashMap();
        map.put("errMsg", str);
        f0 f0Var = k3Var.f297205e;
        if (f0Var != null) {
            ((y31.g0) f0Var).a(false, map);
        }
    }

    public static final void b(k3 k3Var, int i16, String str, String str2, String str3, String str4) {
        k3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "handleCheckVerifyCodeStatus:%d", Integer.valueOf(i16));
        j2 j2Var = k3Var.f297203c;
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
            f0 f0Var = k3Var.f297205e;
            if (f0Var != null) {
                ((y31.g0) f0Var).a(true, map);
                return;
            }
            return;
        }
        Context context = k3Var.f297201a;
        if (i16 == 1) {
            String string = context.getString(R.string.f46121m8);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            k3Var.f(string);
            if (j2Var == null) {
                return;
            }
            Long lValueOf2 = Long.valueOf(j2Var.f297194z);
            kotlin.jvm.internal.o.d(lValueOf2);
            j2Var.f297194z = lValueOf2.longValue() + 1;
            return;
        }
        if (i16 == 3 || i16 == 4) {
            com.tencent.mm.plugin.appbrand.utils.m1.b(context, context.getString(R.string.m_), "", false, new a3(k3Var));
            if (j2Var == null) {
                return;
            }
            Long lValueOf3 = Long.valueOf(j2Var.f297194z);
            kotlin.jvm.internal.o.d(lValueOf3);
            j2Var.f297194z = lValueOf3.longValue() + 1;
            return;
        }
        String string2 = context.getString(R.string.f46125mc);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        k3Var.f(string2);
        if (j2Var == null) {
            return;
        }
        Long lValueOf4 = Long.valueOf(j2Var.f297194z);
        kotlin.jvm.internal.o.d(lValueOf4);
        j2Var.f297194z = lValueOf4.longValue() + 1;
    }

    public static final void c(k3 k3Var, int i16) {
        k3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "handleSendVerifyCodeStatus:%d", Integer.valueOf(i16));
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "startSmsListener", null);
            m2 m2Var = k3Var.f297210j;
            if (m2Var != null) {
                m2Var.cancel();
            } else {
                k3Var.f297210j = new m2(k3Var, k3Var.f297211k, k3Var.f297212l);
            }
            m2 m2Var2 = k3Var.f297210j;
            if (m2Var2 != null) {
                m2Var2.start();
                return;
            }
            return;
        }
        Context context = k3Var.f297201a;
        if (i16 == 1) {
            String string = context.getString(R.string.f46120m7);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            k3Var.f(string);
        } else if (i16 == 2) {
            String string2 = context.getString(R.string.f46121m8);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            k3Var.f(string2);
        } else {
            String string3 = context.getString(R.string.f46120m7);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            k3Var.f(string3);
        }
    }

    public static final void d(k3 k3Var) {
        EditText editText = k3Var.f297207g;
        if (editText != null) {
            editText.setText("");
        }
        Context context = k3Var.f297201a;
        TextView textView = k3Var.f297209i;
        if (textView != null) {
            textView.setText(context.getString(R.string.f46126md, k3Var.f297204d.f82303e));
        }
        k3Var.h();
        View view = k3Var.f297206f;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ViewParent parent = view.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(view);
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = context.getString(R.string.f46129mg);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.A(view, -1);
        g0Var.setOnDismissListener(new e3(k3Var));
        g0Var.x(context.getString(R.string.a4f), false, new h3(k3Var));
        g0Var.u(context.getString(R.string.a4j), true, new i3(k3Var));
        g0Var.show();
        if (view != null) {
            view.post(new d3(k3Var));
        }
    }

    public final void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "doSendVerifyCode", null);
        Context context = this.f297201a;
        d4 d4VarD = d4.d(context, context.getString(R.string.a3u), true, null);
        PhoneItem phoneItem = this.f297204d;
        boolean z17 = phoneItem.f82309n;
        String appId = this.f297202b;
        if (z17) {
            String mobile = phoneItem.f82302d;
            kotlin.jvm.internal.o.g(appId, "appId");
            kotlin.jvm.internal.o.g(mobile, "mobile");
            p2 p2Var = new p2(d4VarD, this, z16);
            jn5 jn5Var = new jn5();
            jn5Var.f402577d = appId;
            jn5Var.f402578e = mobile;
            ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/sendverifycode", appId, jn5Var, kn5.class).u(new p(p2Var))).p(new q(p2Var));
            return;
        }
        String mobile2 = phoneItem.f82302d;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(mobile2, "mobile");
        t2 t2Var = new t2(this, d4VarD, z16);
        jn5 jn5Var2 = new jn5();
        jn5Var2.f402577d = appId;
        jn5Var2.f402578e = mobile2;
        ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/customphone/sendverifycode", appId, jn5Var2, kn5.class).u(new n(t2Var))).p(new o(t2Var));
    }

    public final void f(String str) {
        g();
        com.tencent.mm.plugin.appbrand.utils.m1.b(this.f297201a, str, "", false, new c3(this));
    }

    public final void g() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "stopSmsListener", null);
        m2 m2Var = this.f297210j;
        if (m2Var != null) {
            m2Var.cancel();
        }
    }

    public final void h() {
        Context context = this.f297201a;
        String string = context.getString(R.string.f46116m3);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = context.getString(R.string.f46119m6);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.append((CharSequence) string2);
        int length = string.length();
        int length2 = string2.length() + length;
        spannableStringBuilder.setSpan(new j3(this), length, length2, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.f35365a5)), length, length2, 17);
        TextView textView = this.f297208h;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
        }
        if (textView == null) {
            return;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
