package t91;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MBFramePkgManagementFsIPCInitArgs;
import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.plugin.magicbrush.p4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f362691d;

    /* renamed from: e */
    public final /* synthetic */ z f362692e;

    /* renamed from: f */
    public final /* synthetic */ String f362693f;

    /* renamed from: g */
    public final /* synthetic */ WxaPkgWrappingInfo f362694g;

    /* renamed from: h */
    public final /* synthetic */ x0 f362695h;

    /* renamed from: i */
    public final /* synthetic */ String f362696i;

    /* renamed from: m */
    public final /* synthetic */ String f362697m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(z zVar, String str, WxaPkgWrappingInfo wxaPkgWrappingInfo, x0 x0Var, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f362692e = zVar;
        this.f362693f = str;
        this.f362694g = wxaPkgWrappingInfo;
        this.f362695h = x0Var;
        this.f362696i = str2;
        this.f362697m = str3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f362692e, this.f362693f, this.f362694g, this.f362695h, this.f362696i, this.f362697m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        String strK7;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f362691d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z zVar = this.f362692e;
            this.f362691d = 1;
            obj = zVar.b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                x0 x0Var = this.f362695h;
                JSONObject jSONObject = new JSONObject();
                String str = this.f362693f;
                String str2 = this.f362696i;
                String str3 = this.f362697m;
                jSONObject.put("appId", str);
                jSONObject.put("envVersion", str2);
                jSONObject.put("appPath", str3);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                x0Var.d0("onMiniprogramPackageReady", string);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            return f0Var;
        }
        com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.p pVar = com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.v.f79446b;
        String strC = this.f362692e.c();
        x0 x0Var2 = this.f362692e.f362734i;
        if (x0Var2 != null) {
            j23.e0 e0Var = x0Var2.f327887g;
            if (e0Var != null) {
                e4 e4Var = ((p23.r0) e0Var).f323900u;
                kotlin.jvm.internal.o.d(e4Var);
                strK7 = e4Var.K7();
                kotlin.jvm.internal.o.d(strK7);
            } else {
                strK7 = "";
            }
        } else {
            strK7 = p4.f139364h;
            kotlin.jvm.internal.o.d(strK7);
        }
        String str4 = strK7;
        String str5 = this.f362693f;
        String strC2 = this.f362692e.c();
        z zVar2 = this.f362692e;
        MBFramePkgManagementFsIPCInitArgs mBFramePkgManagementFsIPCInitArgs = new MBFramePkgManagementFsIPCInitArgs(strC2, zVar2.f362728c, zVar2.f362729d);
        WxaPkgWrappingInfo wxaPkgWrappingInfo = this.f362694g;
        this.f362691d = 2;
        if (pVar.a(strC, str4, str5, mBFramePkgManagementFsIPCInitArgs, wxaPkgWrappingInfo, this) == aVar) {
            return aVar;
        }
        x0 x0Var3 = this.f362695h;
        JSONObject jSONObject2 = new JSONObject();
        String str6 = this.f362693f;
        String str22 = this.f362696i;
        String str32 = this.f362697m;
        jSONObject2.put("appId", str6);
        jSONObject2.put("envVersion", str22);
        jSONObject2.put("appPath", str32);
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        x0Var3.d0("onMiniprogramPackageReady", string2);
        return f0Var;
    }
}
