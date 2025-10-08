package xq0;

import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vt2;

/* loaded from: classes6.dex */
public final class g6 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f426383d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f426384e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f426385f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426386g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(3, continuation);
        this.f426386g = shootComposingPluginLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        g6 g6Var = new g6(this.f426386g, (Continuation) obj3);
        g6Var.f426384e = (String) obj;
        g6Var.f426385f = (cr0.j) obj2;
        return g6Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426383d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String resultMediaFilePath = (String) this.f426384e;
            cr0.j jVar = (cr0.j) this.f426385f;
            ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
            kotlin.jvm.internal.o.g(resultMediaFilePath, "resultMediaFilePath");
            js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.r5(m7Var, null), 3, null);
            m7Var.Na("Completed", resultMediaFilePath);
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            Map mapDa = m7Var.da();
            mapDa.put("view_id", "sc_asset_generate_clip");
            ((kq1.a) vVar).Qb("sc_asset_generate_clip", null, mapDa, 6, false);
            yi3.h.f437076a.n("KEY_MEDIA_SOURCE_INT", new Integer(0));
            ShootComposingPluginLayout shootComposingPluginLayout = this.f426386g;
            ArrayList arrayListD = ph5.c0.d(resultMediaFilePath);
            vt2 vt2Var = jVar.f205494d;
            String str = jVar.f205495e;
            jr0.u uVar = jVar.f205496f;
            MJTime mJTime = jVar.f205497g;
            MJRecordingFinishInfo mJRecordingFinishInfo = jVar.f205493c;
            List list = mJRecordingFinishInfo != null ? mJRecordingFinishInfo.f29336g : null;
            if (list == null) {
                list = ph5.p0.f327427d;
            }
            List list2 = list;
            this.f426384e = null;
            this.f426383d = 1;
            int i17 = ShootComposingPluginLayout.T1;
            if (shootComposingPluginLayout.D0(arrayListD, vt2Var, str, uVar, mJTime, false, list2, this) == aVar) {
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
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        f6 f6Var = new f6(this.f426386g, null);
        this.f426383d = 2;
        if (kotlinx.coroutines.l.g(f3Var, f6Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
