package lb1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import org.json.JSONException;
import wq4.c00;
import wq4.vf6;
import wq4.wf6;

/* loaded from: classes8.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f297310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f297311e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f297312f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f297313g;

    public x0(c00 c00Var, b1 b1Var, boolean z16, String str) {
        this.f297310d = c00Var;
        this.f297311e = b1Var;
        this.f297312f = z16;
        this.f297313g = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Long lValueOf;
        c00 c00Var = this.f297310d;
        int i16 = c00Var.f396018d;
        b1 b1Var = this.f297311e;
        if (i16 == 0) {
            l2 l2Var = l2.f297218a;
            j2 j2VarA = l2Var.a(b1Var.f297090b);
            if (j2VarA != null) {
                j2 j2VarA2 = l2Var.a(b1Var.f297090b);
                lValueOf = j2VarA2 != null ? Long.valueOf(j2VarA2.f297184p) : null;
                kotlin.jvm.internal.o.d(lValueOf);
                j2VarA.f297184p = lValueOf.longValue() + 1;
            }
            String str = c00Var.f396019e;
            String str2 = c00Var.f396020f;
            String str3 = c00Var.f396021g;
            String str4 = c00Var.f396022h;
            String str5 = str4 == null ? "" : str4;
            String str6 = c00Var.f396023i;
            String str7 = str6 == null ? "" : str6;
            if (!this.f297312f) {
                o0 o0Var = o0.f297233a;
                String str8 = this.f297313g;
                kotlin.jvm.internal.o.d(str3);
                kotlin.jvm.internal.o.d(str);
                kotlin.jvm.internal.o.d(str2);
                o0Var.a(new PhoneItem(str8, str3, str, str2, str5, false, false, false, true, str7, 224, null));
                b1Var.f297091c.invoke();
                return;
            }
            String appId = b1Var.f297090b;
            kotlin.jvm.internal.o.g(appId, "appId");
            String mobile = this.f297313g;
            kotlin.jvm.internal.o.g(mobile, "mobile");
            w0 w0Var = new w0(this.f297313g, str3, str, str2, str5, str7, this.f297311e);
            vf6 vf6Var = new vf6();
            vf6Var.f412471d = appId;
            vf6Var.f412472e = mobile;
            vf6Var.f412473f = 0;
            ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/customphone/updateuserphone", appId, vf6Var, wf6.class).u(new r(w0Var))).p(new s(w0Var));
            return;
        }
        if (i16 == 1) {
            l2 l2Var2 = l2.f297218a;
            j2 j2VarA3 = l2Var2.a(b1Var.f297090b);
            if (j2VarA3 != null) {
                j2 j2VarA4 = l2Var2.a(b1Var.f297090b);
                lValueOf = j2VarA4 != null ? Long.valueOf(j2VarA4.f297185q) : null;
                kotlin.jvm.internal.o.d(lValueOf);
                j2VarA3.f297185q = lValueOf.longValue() + 1;
            }
            String string = b1Var.f297089a.getString(R.string.f46121m8);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            b1Var.a(string);
            return;
        }
        if (i16 == 3) {
            l2 l2Var3 = l2.f297218a;
            j2 j2VarA5 = l2Var3.a(b1Var.f297090b);
            if (j2VarA5 != null) {
                j2 j2VarA6 = l2Var3.a(b1Var.f297090b);
                lValueOf = j2VarA6 != null ? Long.valueOf(j2VarA6.f297185q) : null;
                kotlin.jvm.internal.o.d(lValueOf);
                j2VarA5.f297185q = lValueOf.longValue() + 1;
            }
            String string2 = b1Var.f297089a.getString(R.string.m_);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            b1Var.a(string2);
            return;
        }
        l2 l2Var4 = l2.f297218a;
        j2 j2VarA7 = l2Var4.a(b1Var.f297090b);
        if (j2VarA7 != null) {
            j2 j2VarA8 = l2Var4.a(b1Var.f297090b);
            lValueOf = j2VarA8 != null ? Long.valueOf(j2VarA8.f297185q) : null;
            kotlin.jvm.internal.o.d(lValueOf);
            j2VarA7.f297185q = lValueOf.longValue() + 1;
        }
        String string3 = b1Var.f297089a.getString(R.string.f46125mc);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        b1Var.a(string3);
    }
}
