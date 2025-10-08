package i72;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import qb2.m8;
import tw4.u7;
import zd2.d4;

/* loaded from: classes.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267936e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f267937f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f267938g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(m82.h hVar, Continuation continuation, xd2.p pVar, r0 r0Var, di5.a aVar) {
        super(2, continuation);
        this.f267935d = hVar;
        this.f267936e = pVar;
        this.f267937f = r0Var;
        this.f267938g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f267935d, continuation, this.f267936e, this.f267937f, this.f267938g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException, Resources.NotFoundException {
        t tVar = (t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f267935d).f303333b).f303331a;
        if (jVar == null || (string = jVar.f23799g) == null) {
            string = "";
        }
        int i16 = jVar != null ? jVar.f23798f : 0;
        int i17 = jVar != null ? jVar.f23797e : 0;
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "apply pk response fail, errCode: " + i16 + " errMsg: " + string + " errType: " + i17, null);
        xd2.p pVar = this.f267936e;
        if (pVar != null) {
            pVar.f422730l = 0;
        }
        r0 r0Var = this.f267937f;
        ((d4) r0Var.business(d4.class)).C = 0;
        if (string.length() == 0) {
            string = null;
        }
        switch (i16) {
            case -200075:
                Context contextB3 = r0Var.B3();
                if (string == null) {
                    string = r0Var.B3().getResources().getString(R.string.dmc);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
                u7.makeText(contextB3, string, 0).show();
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434118t, r0Var.B3().getResources().getString(R.string.dmc), -1, -1);
                break;
            case -200074:
            default:
                Context contextB32 = r0Var.B3();
                if (string == null) {
                    string = r0Var.B3().getResources().getString(R.string.dux);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
                u7.makeText(contextB32, string, 0).show();
                long j16 = ((zd2.x0) r0Var.business(zd2.x0.class)).f444317q.getLong(0);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicWatcher", "onAnchorApplyMicPkFail errCode: " + i16 + " errType: " + i17 + " liveId: " + j16, null);
                ah0.z.a(np2.b.f313277b, "micpk_anchorApplyMicFail", false, null, null, false, false, new m8(i16, i17, j16), 60, null);
                break;
            case -200073:
                Context contextB33 = r0Var.B3();
                if (string == null) {
                    string = r0Var.B3().getResources().getString(R.string.dmb);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
                u7.makeText(contextB33, string, 0).show();
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434118t, r0Var.B3().getResources().getString(R.string.dmb), -1, -1);
                break;
            case -200072:
                Context contextB34 = r0Var.B3();
                if (string == null) {
                    string = r0Var.B3().getResources().getString(R.string.dmd);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
                u7.makeText(contextB34, string, 0).show();
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434118t, r0Var.B3().getResources().getString(R.string.dmd), -1, -1);
                break;
            case -200071:
                Context contextB35 = r0Var.B3();
                if (string == null) {
                    string = r0Var.B3().getResources().getString(R.string.dmf);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
                u7.makeText(contextB35, string, 0).show();
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434118t, r0Var.B3().getResources().getString(R.string.dmf), -1, -1);
                break;
            case -200070:
                Context contextB36 = r0Var.B3();
                if (string == null) {
                    string = r0Var.B3().getResources().getString(R.string.dme);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
                u7.makeText(contextB36, string, 0).show();
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434118t, r0Var.B3().getResources().getString(R.string.dme), -1, -1);
                break;
        }
        di5.a aVar2 = this.f267938g;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return oh5.f0.f319900a;
    }
}
