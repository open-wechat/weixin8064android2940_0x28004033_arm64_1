package xj2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f424091d;

    /* renamed from: e */
    public final /* synthetic */ Context f424092e;

    /* renamed from: f */
    public final /* synthetic */ k1 f424093f;

    /* renamed from: g */
    public final /* synthetic */ Intent f424094g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(Context context, k1 k1Var, Intent intent, Continuation continuation) {
        super(2, continuation);
        this.f424092e = context;
        this.f424093f = k1Var;
        this.f424094g = intent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f424092e, this.f424093f, this.f424094g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424091d;
        ?? r112 = "FinderLiveReplayService";
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                md2.e eVar = md2.e.f304000a;
                Context context = this.f424092e;
                String string = context.getResources().getString(R.string.eat);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String strA = po4.a.a();
                kotlin.jvm.internal.o.f(strA, "getMessageChannelIdUse(...)");
                this.f424091d = 1;
                str = "FinderLiveReplayService";
                a1 a1Var = this;
                try {
                    objB = eVar.b(context, 21, string, false, true, strA, 20000L, "finderreplayfloatpermission", a1Var);
                    r112 = a1Var;
                    if (objB == aVar) {
                        return aVar;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    com.tencent.mm.sdk.platformtools.m2.e(str, "requestPermissionToStartMiniUI " + th.getMessage(), null);
                    return oh5.f0.f319900a;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objB = obj;
                str = "FinderLiveReplayService";
                r112 = r112;
            }
            com.tencent.mm.plugin.finder.assist.w0 w0Var = (com.tencent.mm.plugin.finder.assist.w0) objB;
            boolean z16 = w0Var instanceof com.tencent.mm.plugin.finder.assist.u0;
            k1 k1Var = this.f424093f;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "requestPermissionToStartMiniUI ShowWarningAlert positive", null);
                Intent intent = this.f424094g;
                u0 u0Var = k1.f424159r;
                k1Var.r(intent);
            } else {
                if (w0Var instanceof com.tencent.mm.plugin.finder.assist.t0 ? true : w0Var instanceof com.tencent.mm.plugin.finder.assist.s0) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "requestPermissionToStartMiniUI result:" + w0Var + ",release replay!", null);
                    ah0.v.V(new y0(k1Var));
                } else if (w0Var instanceof com.tencent.mm.plugin.finder.assist.v0) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "requestPermissionToStartMiniUI time out", null);
                    ah0.v.V(new z0(k1Var));
                }
            }
        } catch (Throwable th7) {
            th = th7;
            str = r112;
        }
        return oh5.f0.f319900a;
    }
}
