package od2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.gq1;
import wq4.rl;
import wq4.xq1;
import wq4.y36;

/* loaded from: classes9.dex */
public final class b7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f318022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d7 f318023e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x4 f318024f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f318025g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y6 f318026h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(d7 d7Var, x4 x4Var, kotlinx.coroutines.x0 x0Var, y6 y6Var, Continuation continuation) {
        super(2, continuation);
        this.f318023e = d7Var;
        this.f318024f = x4Var;
        this.f318025g = x0Var;
        this.f318026h = y6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b7(this.f318023e, this.f318024f, this.f318025g, this.f318026h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f318022d;
        x4 x4Var = this.f318024f;
        d7 d7Var = this.f318023e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d7Var.C(2, x4Var);
            k72.r0 r0Var = d7Var.f318083i;
            xq1 xq1Var = new xq1();
            xq1Var.f414548d = d7Var.f318085n.f407038d;
            rl rlVar = d7Var.f318087p;
            if (rlVar != null) {
                xq1Var.f414549e = rlVar.f409145d;
                xq1Var.f414550f = rlVar.f409146e;
            }
            y36 y36Var = d7Var.f318086o;
            if (y36Var != null) {
                xq1Var.f414551g = y36Var.f414877d;
                xq1Var.f414552h = y36Var.f414878e;
            }
            this.f318022d = 1;
            obj = r0Var.c4(x4Var, xq1Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        gq1 gq1Var = (gq1) obj;
        if (gq1Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSongListAdapter", "Request item done", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveRequestSongListAdapter", "Request item failed", null);
        }
        y6 y6Var = this.f318026h;
        kotlinx.coroutines.x0 x0Var = this.f318025g;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new z6(d7Var, y6Var, x4Var, null), 3, null);
        }
        if (gq1Var != null) {
            k72.r0 r0Var2 = d7Var.f318083i;
            a7 a7Var = new a7(d7Var, x4Var, y6Var);
            this.f318022d = 2;
            if (r0Var2.P3(x4Var, gq1Var, a7Var, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
