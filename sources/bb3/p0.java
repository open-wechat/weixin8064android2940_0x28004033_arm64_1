package bb3;

import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.f4;
import com.tencent.mm.plugin.mv.ui.uic.h4;
import com.tencent.mm.plugin.mv.ui.view.t3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerUI f14046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t3 f14047e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(MusicMvMakerUI musicMvMakerUI, t3 t3Var) {
        super(0);
        this.f14046d = musicMvMakerUI;
        this.f14047e = t3Var;
    }

    @Override // di5.a
    public Object invoke() {
        MusicMvMakerUI activity = this.f14046d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        h4 h4Var = (h4) zVar.a(activity).a(h4.class);
        h4Var.getClass();
        t3 data = this.f14047e;
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "updateFinderItem:" + data, null);
        ArrayList arrayList = h4Var.f142346e;
        if (arrayList.size() != 0) {
            int i16 = h4Var.f142352n.f143051m;
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            xa3.q qVar = (xa3.q) obj;
            xa3.q qVar2 = new xa3.q();
            xa3.h hVar = xa3.q.f421947p;
            hVar.c(qVar, qVar2);
            Object obj2 = h4Var.f142347f.get(i16);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            qVar2.f421957o = qVar;
            arrayList.set(i16, qVar2);
            hVar.a(data, qVar2);
            xa3.g0.f421913a.b(i16, qVar2);
            h4Var.G3(i16, qVar2, new f4(h4Var, i16, qVar2));
        }
        ((h4) zVar.a(activity).a(h4.class)).f142359u = true;
        return oh5.f0.f319900a;
    }
}
