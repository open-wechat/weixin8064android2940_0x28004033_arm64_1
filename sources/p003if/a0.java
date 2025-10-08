package p003if;

import android.view.Surface;
import bf1.t;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Surface f269621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f269622e;

    public a0(f fVar, Surface surface) {
        this.f269622e = fVar;
        this.f269621d = surface;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269622e;
        Surface sameLayerSurface = this.f269621d;
        m2.j(fVar.B(), "*** handler(%s) handlePluginReady", fVar.q());
        fVar.f269661t = false;
        fVar.f269663u = false;
        fVar.f269665v = false;
        fVar.f269667w = false;
        fVar.f269645g = sameLayerSurface;
        if (fVar.f269646h != null) {
            m2.j(fVar.B(), "handlePluginReady, setSurface:%s", sameLayerSurface);
            fVar.f269646h.setSurface(fVar.f269645g);
            if (fVar.V) {
                fVar.K(true, true);
                fVar.f269676z1 = false;
                fVar.V = false;
            }
        }
        a aVar = fVar.f269668w1;
        if (aVar != null) {
            t tVar = (t) aVar;
            o.g(sameLayerSurface, "sameLayerSurface");
            sameLayerSurface.toString();
            tVar.f15040c = sameLayerSurface;
            tVar.a();
        }
        synchronized (fVar.f269648l1) {
            if (!fVar.f269648l1.isEmpty()) {
                m2.j(fVar.B(), "flushPendingTasks, size:%d", Integer.valueOf(fVar.f269648l1.size()));
                Iterator it = fVar.f269648l1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                fVar.f269648l1.clear();
            }
        }
    }
}
