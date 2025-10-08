package ne;

import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.platform.ISkylineTextureHandler;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class i1 implements ISkylineTextureHandler {
    @Override // io.flutter.plugin.platform.ISkylineTextureHandler
    public SurfaceTexture onCreateTexture(int i16, String str, int i17) {
        m2.j("SkylineViewRenderEngine", "onCreateTexture engineId:" + i16 + " type:" + str + " id:" + i17, null);
        ConcurrentHashMap concurrentHashMap = f1.f310563a;
        StringBuilder sb6 = new StringBuilder("notifyCreateTexture type:");
        sb6.append(str);
        m2.j("SkylineTextureManager", sb6.toString(), null);
        v vVar = (v) f1.f310563a.get(str);
        if (vVar != null) {
            return vVar.d(i16, i17);
        }
        return null;
    }

    @Override // io.flutter.plugin.platform.ISkylineTextureHandler
    public boolean onDestroyTexture(int i16, String str, int i17) {
        m2.j("SkylineViewRenderEngine", "onDestroyTexture engineId:" + i16 + " type:" + str + " id:" + i17, null);
        ConcurrentHashMap concurrentHashMap = f1.f310563a;
        v vVar = (v) f1.f310563a.get(str);
        if (vVar != null) {
            return vVar.b(i16, i17);
        }
        return false;
    }

    @Override // io.flutter.plugin.platform.ISkylineTextureHandler
    public void onTextureDestroy(int i16, String str, int i17) {
        s1.f310636o.remove(str + '_' + i17);
        nf.c cVar = s1.f310635n;
        if (cVar != null) {
            ((nf.a) cVar).f(str, i17);
        }
    }

    @Override // io.flutter.plugin.platform.ISkylineTextureHandler
    public void onTextureReady(int i16, String str, int i17, SurfaceTexture surfaceTexture, int i18, int i19) {
        m2.j("SkylineViewRenderEngine", "onTextureReady engineId:" + i16 + " type:" + str + " id:" + i17 + " surfaceTexture:" + surfaceTexture, null);
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i18, i19);
        }
        Integer numValueOf = Integer.valueOf(i16);
        s1.f310636o.put(str + '_' + i17, numValueOf);
        if (surfaceTexture != null) {
            try {
                new e1(surfaceTexture).a();
            } catch (Exception e16) {
                m2.e("SkylineViewRenderEngine", "SkylineTextureCleanLogic clean fail! ex:" + e16.getMessage(), null);
            }
        }
        nf.c cVar = s1.f310635n;
        if (cVar != null) {
            ((nf.a) cVar).g(str, i17, surfaceTexture);
        }
    }

    @Override // io.flutter.plugin.platform.ISkylineTextureHandler
    public void onTextureTouch(int i16, String str, int i17, MotionEvent motionEvent) {
        nf.c cVar;
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        motionEvent.toString();
        ConcurrentHashMap concurrentHashMap = f1.f310563a;
        v vVar = (v) f1.f310563a.get(str);
        if ((vVar != null ? vVar.c(i16, i17, motionEvent) : false) || (cVar = s1.f310635n) == null) {
            return;
        }
        ((nf.a) cVar).h(str, i17, motionEvent);
    }

    @Override // io.flutter.plugin.platform.ISkylineTextureHandler
    public void onTextureUpdate(int i16, String str, int i17, int i18, int i19) {
        ConcurrentHashMap concurrentHashMap = f1.f310563a;
        v vVar = (v) f1.f310563a.get(str);
        if (vVar != null) {
            vVar.a(i16, i17, i18, i19);
        }
    }
}
