package m53;

import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.y;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import oh5.f0;
import we2.a1;
import wq4.lk2;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lk2 f302707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f302708e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(lk2 lk2Var, q qVar) {
        super(1);
        this.f302707d = lk2Var;
        this.f302708e = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f0 f0Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb6 = new StringBuilder("LongVideo-Trace, optimize prefetch end, success:");
        sb6.append(zBooleanValue);
        sb6.append(",redDotCtrlInfo:[business_type:");
        lk2 lk2Var = this.f302707d;
        sb6.append(lk2Var != null ? Integer.valueOf(lk2Var.f404153z) : null);
        sb6.append(", uuid:");
        lk2 lk2Var2 = this.f302707d;
        sb6.append(lk2Var2 != null ? lk2Var2.f404151x : null);
        sb6.append(']');
        m2.j("MicroMsg.LongVideoFeedsPrefetchService", sb6.toString(), null);
        a1 a1Var = this.f302708e.f302718f;
        if (a1Var != null) {
            m2.j("Finder.TopStoryMegaVideoPreload", "LongVideo-Trace, optimize onPreloadEnd listener size=" + a1Var.a().size(), null);
            LinkedList<WeakReference> linkedListA = a1Var.a();
            synchronized (linkedListA) {
                for (WeakReference weakReference : linkedListA) {
                    com.tencent.mm.plugin.finder.megavideo.topstory.flow.h hVar = (com.tencent.mm.plugin.finder.megavideo.topstory.flow.h) weakReference.get();
                    if (hVar != null) {
                        y yVar = (y) hVar;
                        MegaVideoFlowLoader.b(yVar.f114108a, yVar.f114109b);
                        f0Var = f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        m2.e("Finder.TopStoryMegaVideoPreload", "onPreloadEnd but listener " + weakReference + " is null!", null);
                    }
                }
                linkedListA.clear();
            }
        }
        this.f302708e.f302718f = null;
        return f0.f319900a;
    }
}
