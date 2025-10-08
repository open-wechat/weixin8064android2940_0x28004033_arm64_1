package qb4;

import android.content.res.Resources;
import android.os.SystemClock;
import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tb4.f4;
import tb4.p4;
import tb4.q4;

/* loaded from: classes13.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335247d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f335247d = multiVideoFullScreenPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f335247d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        b0 b0Var = (b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        cj3.o oVar = cj3.o.f24218e;
        MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335247d;
        multiVideoFullScreenPluginLayout.setCurrentStyle(oVar);
        multiVideoFullScreenPluginLayout.getMultiPreviewPlugin().f363149g.setStyle(multiVideoFullScreenPluginLayout.getCurrentStyle());
        tb4.k0 multiPreviewPlugin = multiVideoFullScreenPluginLayout.getMultiPreviewPlugin();
        k kVar = multiVideoFullScreenPluginLayout.f165789w;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        multiPreviewPlugin.I(kVar.B());
        com.tencent.mm.plugin.vlog.model.u0 u0Var = multiVideoFullScreenPluginLayout.H;
        int size = ((ArrayList) u0Var.f165671t.m()).size() - 1;
        ArrayList arrayList = new ArrayList(size);
        for (int i16 = 0; i16 < size; i16++) {
            arrayList.add(Boolean.FALSE);
        }
        f4 f4Var = multiVideoFullScreenPluginLayout.N;
        f4Var.getClass();
        VLogThumbView vLogThumbView = f4Var.f363105h;
        vLogThumbView.getClass();
        vLogThumbView.recyclerView.C0();
        multiVideoFullScreenPluginLayout.setBackgroundColor(multiVideoFullScreenPluginLayout.J1);
        k kVar2 = multiVideoFullScreenPluginLayout.f165789w;
        if (kVar2 == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        fn0.b bVar = multiVideoFullScreenPluginLayout.G;
        kotlin.jvm.internal.o.d(bVar);
        k.K(kVar2, bVar, multiVideoFullScreenPluginLayout.F, false, multiVideoFullScreenPluginLayout.I, u0Var.f165662h, 4, null);
        int size2 = u0Var.f165671t.f165526c.size();
        q4 q4Var = multiVideoFullScreenPluginLayout.f165778q1;
        if (size2 == 1 && ((com.tencent.mm.plugin.vlog.model.i1) u0Var.f165671t.f165526c.get(0)).f165556l.f296195j > multiVideoFullScreenPluginLayout.f165771m) {
            multiVideoFullScreenPluginLayout.B();
            q4Var.getClass();
            u0Var.e(0);
            multiVideoFullScreenPluginLayout.P.z().setEnableLengthEdit(!u0Var.p());
            p4 p4Var = multiVideoFullScreenPluginLayout.P;
            com.tencent.mm.plugin.vlog.model.i1 i1Var = u0Var.f165675x;
            kotlin.jvm.internal.o.d(i1Var);
            p4.A(p4Var, i1Var, true, 0L, 4, null);
            tb4.k0 multiPreviewPlugin2 = multiVideoFullScreenPluginLayout.getMultiPreviewPlugin();
            k kVar3 = multiVideoFullScreenPluginLayout.f165789w;
            if (kVar3 == null) {
                kotlin.jvm.internal.o.o("addMusicPlugin");
                throw null;
            }
            multiPreviewPlugin2.I(kVar3.B());
        } else if (u0Var.f165671t.k() > multiVideoFullScreenPluginLayout.f165771m) {
            multiVideoFullScreenPluginLayout.B();
            q4Var.getClass();
            u0Var.e(-1);
            f4Var.setVisibility(8);
            com.tencent.mm.plugin.vlog.model.h1 h1Var = u0Var.f165671t;
            tb4.n nVar = multiVideoFullScreenPluginLayout.Q;
            nVar.A(h1Var);
            u0Var.a(h1Var, false);
            nVar.D(u0Var.f165671t, multiVideoFullScreenPluginLayout.f165771m);
            tb4.k0 multiPreviewPlugin3 = multiVideoFullScreenPluginLayout.getMultiPreviewPlugin();
            k kVar4 = multiVideoFullScreenPluginLayout.f165789w;
            if (kVar4 == null) {
                kotlin.jvm.internal.o.o("addMusicPlugin");
                throw null;
            }
            multiPreviewPlugin3.I(kVar4.B());
            com.tencent.mm.plugin.vlog.model.b0 b0Var = com.tencent.mm.plugin.vlog.model.b0.f165476a;
            m2.j("MicroMsg.FinderVideoShell", "markShowCrop60s", null);
            if (com.tencent.mm.plugin.vlog.model.b0.f165482g <= 0) {
                boolean z16 = x8.f182599a;
                com.tencent.mm.plugin.vlog.model.b0.f165482g = SystemClock.elapsedRealtime();
            }
        }
        return oh5.f0.f319900a;
    }
}
