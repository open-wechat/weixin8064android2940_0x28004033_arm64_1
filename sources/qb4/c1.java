package qb4;

import android.content.res.Resources;
import android.os.SystemClock;
import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import com.tencent.mm.plugin.vlog.ui.widget.MultiEditCropOperationLayout;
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
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiVideoPluginLayout f335255d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(MultiVideoPluginLayout multiVideoPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f335255d = multiVideoPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f335255d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        c1 c1Var = (c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MultiVideoPluginLayout multiVideoPluginLayout = this.f335255d;
        MultiEditCropOperationLayout multiEditCropOperationLayout = multiVideoPluginLayout.getMultiPreviewPlugin().f363149g;
        cj3.o oVar = cj3.o.f24218e;
        multiEditCropOperationLayout.setStyle(oVar);
        multiVideoPluginLayout.setCurrentStyle(oVar);
        tb4.k0 multiPreviewPlugin = multiVideoPluginLayout.getMultiPreviewPlugin();
        k kVar = multiVideoPluginLayout.f165819v;
        multiPreviewPlugin.I(kVar.B());
        com.tencent.mm.plugin.vlog.model.u0 u0Var = multiVideoPluginLayout.G;
        int size = ((ArrayList) u0Var.f165671t.m()).size() - 1;
        ArrayList arrayList = new ArrayList(size);
        for (int i16 = 0; i16 < size; i16++) {
            arrayList.add(Boolean.FALSE);
        }
        f4 f4Var = multiVideoPluginLayout.M;
        f4Var.getClass();
        VLogThumbView vLogThumbView = f4Var.f363105h;
        vLogThumbView.getClass();
        vLogThumbView.recyclerView.C0();
        multiVideoPluginLayout.setBackgroundColor(multiVideoPluginLayout.C1);
        k kVar2 = multiVideoPluginLayout.f165819v;
        fn0.b bVar = multiVideoPluginLayout.F;
        kotlin.jvm.internal.o.d(bVar);
        k.K(kVar2, bVar, multiVideoPluginLayout.E, false, multiVideoPluginLayout.H, u0Var.f165662h, 4, null);
        int size2 = u0Var.f165671t.f165526c.size();
        q4 q4Var = multiVideoPluginLayout.f165808p1;
        if (size2 == 1 && ((com.tencent.mm.plugin.vlog.model.i1) u0Var.f165671t.f165526c.get(0)).f165556l.f296195j > multiVideoPluginLayout.f165803m) {
            multiVideoPluginLayout.A();
            q4Var.getClass();
            u0Var.e(0);
            multiVideoPluginLayout.N.z().setEnableLengthEdit(!u0Var.p());
            p4 p4Var = multiVideoPluginLayout.N;
            com.tencent.mm.plugin.vlog.model.i1 i1Var = u0Var.f165675x;
            kotlin.jvm.internal.o.d(i1Var);
            p4.A(p4Var, i1Var, true, 0L, 4, null);
            multiVideoPluginLayout.getMultiPreviewPlugin().I(kVar.B());
        } else if (u0Var.f165671t.k() > multiVideoPluginLayout.f165803m) {
            multiVideoPluginLayout.A();
            q4Var.getClass();
            u0Var.e(-1);
            f4Var.setVisibility(8);
            com.tencent.mm.plugin.vlog.model.h1 h1Var = u0Var.f165671t;
            tb4.n nVar = multiVideoPluginLayout.P;
            nVar.A(h1Var);
            u0Var.a(h1Var, false);
            nVar.D(u0Var.f165671t, multiVideoPluginLayout.f165803m);
            multiVideoPluginLayout.getMultiPreviewPlugin().I(kVar.B());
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
