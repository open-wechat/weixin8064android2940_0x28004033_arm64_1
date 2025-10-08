package qo4;

import android.content.Context;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ca;
import wq4.pj;
import wq4.rp4;
import wq4.sp4;

/* loaded from: classes4.dex */
public final class d2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f338488d;

    /* renamed from: e */
    public /* synthetic */ Object f338489e;

    /* renamed from: f */
    public final /* synthetic */ String f338490f;

    /* renamed from: g */
    public final /* synthetic */ Context f338491g;

    /* renamed from: h */
    public final /* synthetic */ String f338492h;

    /* renamed from: i */
    public final /* synthetic */ String f338493i;

    /* renamed from: m */
    public final /* synthetic */ String f338494m;

    /* renamed from: n */
    public final /* synthetic */ a2 f338495n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(String str, Context context, String str2, String str3, String str4, a2 a2Var, Continuation continuation) {
        super(2, continuation);
        this.f338490f = str;
        this.f338491g = context;
        this.f338492h = str2;
        this.f338493i = str3;
        this.f338494m = str4;
        this.f338495n = a2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d2 d2Var = new d2(this.f338490f, this.f338491g, this.f338492h, this.f338493i, this.f338494m, this.f338495n, continuation);
        d2Var.f338489e = obj;
        return d2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objD;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f338488d;
        String str2 = this.f338493i;
        String str3 = this.f338492h;
        oh5.f0 f0Var = oh5.f0.f319900a;
        String str4 = this.f338490f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f338489e;
                bu0.l1 l1Var = new bu0.l1();
                rp4 rp4Var = (rp4) l1Var.f64420a;
                rp4Var.f409218d = str3;
                rp4Var.f409219e = str2;
                this.f338489e = x0Var;
                this.f338488d = 1;
                objD = l1Var.d(this);
                if (objD == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objD = obj;
            }
            sp4 sp4Var = (sp4) objD;
            pj pjVar = sp4Var.f410079d;
            String string = (pjVar == null || (str = pjVar.f407395d) == null) ? null : wk5.n0.q0(str).toString();
            if (string == null || string.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenBusinessViewAsLiteAppHandler", "handle for sessionId:" + str4 + ", cgi response invalid", null);
                return f0Var;
            }
            pj pjVar2 = sp4Var.f410079d;
            ca caVar = pjVar2 != null ? pjVar2.f407396e : null;
            if (caVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenBusinessViewAsLiteAppHandler", "handle for sessionId:" + str4 + ", cgi response invalid", null);
                return f0Var;
            }
            Bundle bundle = new Bundle();
            bundle.putString("appId", string);
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, sp4Var.f410080e);
            String str5 = "sourceType=APP&sourceAppId=" + str3;
            String str6 = this.f338494m;
            if (!(str6 == null || str6.length() == 0)) {
                str5 = str6 + '&' + str5;
            }
            bundle.putString("query", str5);
            bundle.putLong("timeout", caVar.f396264d);
            bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, caVar.f396269i);
            bundle.putBoolean("withDownloadLoading", caVar.f396273p);
            bundle.putBoolean("isHalfScreen", caVar.f396267g == 2);
            LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
            liteAppReferrerInfo.scene = LiteAppOpenScene.OPENSDK;
            liteAppReferrerInfo.sceneId = str3;
            bundle.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
            com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
            a2 a2Var = this.f338495n;
            sVar.f135536d = new c2(str4, str3, str2, a2Var);
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zd(this.f338491g, bundle, caVar.f396265e, caVar.f396266f, sVar, new b2(str4, a2Var, str3, str2));
            return f0Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenBusinessViewAsLiteAppHandler", "handle for sessionId:" + str4 + ", send cgi failed " + e16, null);
            return f0Var;
        }
    }
}
