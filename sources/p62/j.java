package p62;

import android.content.Context;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import qb2.dd;
import qb2.nc;
import wq4.am1;
import wq4.jo1;
import wq4.jp1;
import wq4.kl1;
import wq4.zl1;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f324839d;

    /* renamed from: e, reason: collision with root package name */
    public Object f324840e;

    /* renamed from: f, reason: collision with root package name */
    public int f324841f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f324842g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f324842g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f324842g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [di5.a] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, p62.h] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [di5.l] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        String str;
        String str2;
        String str3;
        di5.l lVar;
        di5.l lVar2;
        long j16;
        String strA3;
        Class cls;
        i iVar;
        int i16;
        String str4;
        Object objA;
        String str5;
        jp1 jp1Var;
        byte[] bytes;
        jo1 jo1Var;
        int i17;
        long j17;
        jp1 jp1Var2;
        jp1 jp1Var3;
        uh5.a aVar = uh5.a.f373049d;
        ?? hVar = this.f324841f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        l lVar3 = this.f324842g;
        try {
            if (hVar == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar2 = new i(lVar3);
                hVar = new h(lVar3);
                try {
                    String strE = np2.c.e(lVar3.f324899e);
                    nc ncVar = nc.f334681a;
                    zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
                    com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(x0Var != null ? x0Var.f444314n : null);
                    zd2.x0 x0Var2 = (zd2.x0) ncVar.i(zd2.x0.class);
                    if (x0Var2 != null) {
                        str = "#onVisitorClick";
                        try {
                            j16 = x0Var2.f444313m;
                        } catch (ch0.j e16) {
                            e = e16;
                            str2 = "FinderLiveAllowanceGiftBubblePresenter";
                            str3 = str;
                            lVar = hVar;
                            String str6 = " CgiFinderLiveGetDeliveryDetail fail:" + e.getLocalizedMessage();
                            com.tencent.mm.sdk.platformtools.m2.e(str2, str3 + str6, null);
                            lVar.invoke(str6);
                            return f0Var;
                        }
                    } else {
                        str = "#onVisitorClick";
                        j16 = 0;
                    }
                    try {
                        zd2.x0 x0Var3 = (zd2.x0) ncVar.i(zd2.x0.class);
                        long j18 = (x0Var3 == null || (jp1Var = x0Var3.f444317q) == null) ? 0L : jp1Var.getLong(0);
                        zd2.x0 x0Var4 = (zd2.x0) ncVar.i(zd2.x0.class);
                        String str7 = (x0Var4 == null || (str5 = x0Var4.f444321u) == null) ? "" : str5;
                        zl1 zl1Var = new zl1();
                        zd2.c cVar = (zd2.c) ncVar.i(zd2.c.class);
                        if (cVar == null || (strA3 = cVar.A3()) == null) {
                            strA3 = "";
                        }
                        zl1Var.set(0, strA3);
                        rb2.o0 o0Var = new rb2.o0(strE, gVarB, j16, j18, str7, 1, zl1Var);
                        zd2.c cVar2 = (zd2.c) ncVar.i(zd2.c.class);
                        if (cVar2 != null) {
                            cVar2.f443623f = cVar2.A3();
                            cVar2.f443624g = "";
                            cVar2.f443625h = -1L;
                        }
                        this.f324839d = iVar2;
                        this.f324840e = hVar;
                        this.f324841f = 1;
                        lVar2 = hVar;
                        cls = zd2.x0.class;
                        iVar = iVar2;
                        i16 = 0;
                        str4 = "";
                        str2 = "FinderLiveAllowanceGiftBubblePresenter";
                        try {
                            objA = ch0.h.a(o0Var, 0L, null, this, 3, null);
                            if (objA == aVar) {
                                return aVar;
                            }
                            hVar = lVar2;
                        } catch (ch0.j e17) {
                            e = e17;
                            str3 = str;
                            lVar = lVar2;
                            String str62 = " CgiFinderLiveGetDeliveryDetail fail:" + e.getLocalizedMessage();
                            com.tencent.mm.sdk.platformtools.m2.e(str2, str3 + str62, null);
                            lVar.invoke(str62);
                            return f0Var;
                        }
                    } catch (ch0.j e18) {
                        e = e18;
                        lVar2 = hVar;
                        str2 = "FinderLiveAllowanceGiftBubblePresenter";
                    }
                } catch (ch0.j e19) {
                    e = e19;
                    lVar2 = hVar;
                    str3 = "#onVisitorClick";
                    str2 = "FinderLiveAllowanceGiftBubblePresenter";
                }
            } else {
                if (hVar != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                di5.l lVar4 = (di5.l) this.f324840e;
                ?? r06 = (di5.a) this.f324839d;
                ResultKt.throwOnFailure(obj);
                iVar = r06;
                cls = zd2.x0.class;
                i16 = 0;
                str4 = "";
                str = "#onVisitorClick";
                objA = obj;
                str2 = "FinderLiveAllowanceGiftBubblePresenter";
                hVar = lVar4;
            }
        } catch (ch0.j e26) {
            e = e26;
            str = "#onVisitorClick";
        }
        try {
            kl1 kl1Var = (kl1) objA;
            am1 am1Var = new am1();
            com.tencent.mm.protobuf.g byteString = kl1Var.getByteString(2);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                am1Var = null;
            } else {
                try {
                    am1Var.parseFrom(bArrG);
                } catch (Exception e27) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", str4, e27);
                }
            }
            if (am1Var != null) {
                StringBuilder sb6 = new StringBuilder(" CgiFinderLiveGetDeliveryDetail result.ret_code:");
                sb6.append(am1Var.getInteger(2));
                sb6.append("   result.package_id:");
                sb6.append(am1Var.getString(i16));
                sb6.append("   result.gift_type:");
                jo1 jo1Var2 = (jo1) am1Var.getCustom(1);
                sb6.append(jo1Var2 != null ? new Integer(jo1Var2.getInteger(10)) : null);
                String string = sb6.toString();
                com.tencent.mm.sdk.platformtools.m2.j(str2, str + string, null);
                nc ncVar2 = nc.f334681a;
                Class cls2 = cls;
                zd2.x0 x0Var5 = (zd2.x0) ncVar2.i(cls2);
                qb2.g gVar = new qb2.g((x0Var5 == null || (jp1Var3 = x0Var5.f444317q) == null) ? 0L : jp1Var3.getLong(i16));
                StringBuilder sb7 = new StringBuilder();
                String strS = nt0.w1.s();
                if (strS != null) {
                    bytes = strS.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                } else {
                    bytes = null;
                }
                sb7.append(rj.k.g(bytes));
                sb7.append('_');
                sb7.append(UUID.randomUUID());
                String string2 = sb7.toString();
                kotlin.jvm.internal.o.g(string2, "<set-?>");
                gVar.f334374b = string2;
                if (am1Var.getInteger(2) == 0) {
                    am1 am1Var2 = am1Var.getByteString(3) != null ? am1Var : null;
                    if (am1Var2 != null && (jo1Var = (jo1) am1Var2.getCustom(1)) != null) {
                        new g(jo1Var, lVar3, gVar).invoke();
                        dd ddVarJ = ncVar2.j(lVar3.f324902h);
                        if (ddVarJ != null) {
                            Context context = lVar3.f324899e;
                            zd2.x0 x0Var6 = (zd2.x0) ncVar2.i(cls2);
                            if (x0Var6 == null || (jp1Var2 = x0Var6.f444317q) == null) {
                                i17 = 0;
                                j17 = 0;
                            } else {
                                i17 = 0;
                                j17 = jp1Var2.getLong(0);
                            }
                            zd2.x0 x0Var7 = (zd2.x0) ncVar2.i(cls2);
                            long j19 = x0Var7 != null ? x0Var7.f444313m : 0L;
                            String string3 = jo1Var.getString(i17);
                            int i18 = (int) jo1Var.getFloat(9);
                            com.tencent.mm.protobuf.g byteString2 = am1Var.getByteString(3);
                            ph5.p0 p0Var = ph5.p0.f327427d;
                            tb2.e eVar = lVar3.f324900f;
                            dd.c(ddVarJ, context, j17, j19, string3, 1, i18, gVar, "", 3, byteString2, p0Var, null, null, ((zd2.x0) eVar.a(cls2)).f444322v, ((zd2.x0) eVar.a(cls2)).f444314n, new e(lVar3, iVar, hVar), 6144, null);
                        }
                    }
                } else {
                    iVar.invoke();
                    hVar.invoke(string);
                }
            }
            return f0Var;
        } catch (ch0.j e28) {
            e = e28;
            str3 = str;
            lVar = hVar;
            String str622 = " CgiFinderLiveGetDeliveryDetail fail:" + e.getLocalizedMessage();
            com.tencent.mm.sdk.platformtools.m2.e(str2, str3 + str622, null);
            lVar.invoke(str622);
            return f0Var;
        }
    }
}
