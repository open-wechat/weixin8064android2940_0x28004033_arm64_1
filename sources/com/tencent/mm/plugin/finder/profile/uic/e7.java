package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.a20;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.al2;
import wq4.rq0;
import wq4.vs2;
import wq4.ws2;

/* loaded from: classes2.dex */
public final class e7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f116722d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lb f116723e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(lb lbVar, Continuation continuation) {
        super(2, continuation);
        this.f116723e = lbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e7(this.f116723e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        String str;
        Object objB;
        com.tencent.mm.modelbase.o oVar;
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.o oVar2;
        com.tencent.mm.protobuf.f fVar2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f116722d;
        lb lbVar = this.f116723e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Activity context = lbVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
            if (n2Var != null) {
                n2Var.f117156p = 2L;
                n2Var.f117153m = nt0.kc.c();
            }
            lbVar.f4(true);
            String stringExtra = lbVar.getIntent().getStringExtra("KEY_FINDER_PROFILE_UI_REQUEST_LIST_POSITION");
            if (stringExtra == null) {
                stringExtra = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "doHeaderCgi start do cgi", null);
            Activity context2 = lbVar.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            n2 n2Var2 = (n2) zVar.a((AppCompatActivity) context2).e(n2.class);
            if (n2Var2 != null) {
                n2Var2.B3(9037, 11, 0);
            }
            vs2 vs2Var = new vs2();
            vs2Var.f412782d = lbVar.getUsername();
            String strF = np2.c.f(lbVar.getContextObj());
            vs2Var.f412788m = strF;
            vs2Var.f412784f = (wk5.i0.o(vs2Var.f412782d, strF, false, 2, null) || ((Boolean) a20.f118939a.q0().p()).booleanValue()) ? 1 : 0;
            vs2Var.f412786h = lbVar.getActivity().getIntent().getStringExtra("key_biz_username");
            vs2Var.f412792q = !lbVar.o4() ? 1 : 0;
            vs2Var.f412793r = (String) ((oh5.n) lbVar.getDataUic().f117149f).getValue();
            String str2 = vs2Var.f412786h;
            if ((str2 == null || str2.length() == 0) == false) {
                vs2Var.f412785g = lbVar.G1 != 0 ? 23 : 24;
            }
            if (vs2Var.f412785g == 0) {
                vs2Var.f412785g = lbVar.getContextObj().getInteger(8);
            }
            vs2Var.f412789n = stringExtra;
            if (lbVar.getIntent().getIntExtra("finder_from_feed_type", 0) == 1) {
                vs2Var.f412790o = lbVar.G1;
            }
            g32.i4 i4Var = g32.i4.f235504a;
            rq0 rq0VarB = i4Var.b(9037, lbVar.getContextObj());
            vs2Var.f412783e = rq0VarB;
            al2 contextObj = lbVar.getContextObj();
            rq0VarB.set(1, Integer.valueOf(contextObj != null ? contextObj.getInteger(7) : 0));
            long longExtra = i4Var.p() ? lbVar.getIntent().getLongExtra("finder_from_feed_id", 0L) : 0L;
            rq0 rq0Var = vs2Var.f412783e;
            i4Var.h(rq0Var, ph5.b0.c(new oh5.l(new Integer(rq0Var != null ? rq0Var.getInteger(1) : 0), new Long(longExtra))), lbVar.getContextObj());
            str = "Finder.FinderProfileHeaderUIC";
            com.tencent.mm.sdk.platformtools.m2.j(str, "doHeaderCgi param, username: " + vs2Var.f412782d + ", viewer: " + vs2Var.f412788m + ", needFans: " + vs2Var.f412784f + ", bizName: " + vs2Var.f412786h + ", enterType: " + vs2Var.f412785g + " noticeId: " + stringExtra + ", refLiveId: " + vs2Var.f412790o + ", isExportMode: " + lbVar.getDataUic().C3(), null);
            com.tencent.mm.modelbase.i iVarB = vs2Var.b();
            this.f116722d = 1;
            objB = ch0.h.b(iVarB, this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
            str = "Finder.FinderProfileHeaderUIC";
        }
        com.tencent.mm.modelbase.f fVar3 = (com.tencent.mm.modelbase.f) objB;
        com.tencent.mm.sdk.platformtools.m2.j(str, "dealHeaderResp, errCode: " + fVar3.f66521b + ", errType: " + fVar3.f66520a + ", errMsg: " + fVar3.f66522c, null);
        Activity context3 = lbVar.getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var3 = (n2) zVar2.a((AppCompatActivity) context3).e(n2.class);
        if (n2Var3 != null) {
            int i17 = fVar3.f66521b;
            com.tencent.mm.modelbase.i iVar = fVar3.f66525f;
            Integer num = (iVar == null || (oVar2 = iVar.f66557f) == null || (fVar2 = oVar2.f66620a.f66594a) == null) ? null : new Integer(fVar2.computeSize());
            com.tencent.mm.modelbase.i iVar2 = fVar3.f66525f;
            n2Var3.D3(9037, i17, new qp2.g(num, (iVar2 == null || (oVar = iVar2.f66557f) == null || (fVar = oVar.f66621b.f66604a) == null) ? null : new Integer(fVar.computeSize()), qp2.j.f338748r.a(fVar3)));
        }
        int i18 = fVar3.f66521b;
        int i19 = fVar3.f66520a;
        com.tencent.mm.protobuf.f resp = fVar3.f66523d;
        kotlin.jvm.internal.o.f(resp, "resp");
        ws2 ws2Var = (ws2) resp;
        if ((i19 == 0 && i18 == 0) || i18 == -5900) {
            lbVar.u4(ws2Var, false);
            lbVar.E3(ws2Var);
        } else {
            lbVar.E3(null);
        }
        return oh5.f0.f319900a;
    }
}
