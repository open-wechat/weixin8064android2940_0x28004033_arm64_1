package nf;

import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ze.f;
import ze.i;

/* loaded from: classes8.dex */
public class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public lf.c f310818a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f310819b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public ze.d f310820c;

    public boolean a(String str, f fVar) {
        return true;
    }

    public final String b() {
        return String.format(Locale.US, "%s(%s)", "MicroMsg.SameLayer.DefaultExtendPluginClientProxy", Integer.valueOf(hashCode()));
    }

    public final synchronized lf.b c(String str, int i16, String str2) {
        return d(str, i16, str2, true);
    }

    public final lf.b d(String str, int i16, String str2, boolean z16) {
        Map map = this.f310819b;
        lf.b bVarM5 = (lf.b) ((ConcurrentHashMap) map).get(str2);
        if (bVarM5 == null) {
            m2.e(b(), "getPluginHandler, key:%s, current no handler for this key", str2);
            lf.c cVar = this.f310818a;
            if (cVar != null) {
                if (z16) {
                    bVarM5 = cVar.M5(str);
                    if (bVarM5 != null) {
                        m2.s(b(), "getPluginHandler, key:%s, created new plugin handler(%s)", str2, Integer.valueOf(bVarM5.hashCode()));
                        lf.a aVar = (lf.a) bVarM5;
                        aVar.f298014d = i16;
                        aVar.f298015e = str;
                        aVar.f298016f = this;
                        ((ConcurrentHashMap) map).put(str2, bVarM5);
                    } else {
                        m2.e(b(), "getPluginHandler, key:%s, no handler for this key?", str2);
                    }
                } else {
                    m2.j(b(), "getPluginHandler, key:%s, do not create handler", str2);
                }
            }
        }
        return bVarM5;
    }

    public String e(String str, int i16, f fVar) {
        lf.b bVarD;
        String strD = i.d(str, i16);
        boolean zA = a(str, fVar);
        m2.j(b(), "handleJsApi, key:%s, jsapi:%s, createHandlerIfNeed: %b", strD, fVar.j(), Boolean.valueOf(zA));
        synchronized (this) {
            bVarD = d(str, i16, strD, zA);
        }
        if (bVarD == null) {
            m2.s(b(), "handleJsApi, key:%s, handler is null", strD);
            if (fVar.g()) {
                return fVar.h(f51.f.f225949d);
            }
            fVar.h(f51.f.f225949d);
            return "";
        }
        if (bVarD.g(fVar)) {
            if (fVar.g()) {
                return bVarD.b(fVar);
            }
            bVarD.b(fVar);
            return "";
        }
        if (fVar.g()) {
            return fVar.h(f51.f.f225946a);
        }
        fVar.h(f51.f.f225946a);
        return "";
    }

    public void f(String str, int i16) {
        String strD = i.d(str, i16);
        m2.j(b(), "onPluginDestroy, key:%s", strD);
        lf.b bVarC = c(str, i16, strD);
        if (bVarC == null) {
            m2.s(b(), "onPluginDestroy, key:%s, handler is null", strD);
        } else {
            bVarC.f();
        }
    }

    public void g(String str, int i16, SurfaceTexture surfaceTexture) {
        String strD = i.d(str, i16);
        m2.j(b(), "onPluginReady, key:%s", strD);
        lf.b bVarC = c(str, i16, strD);
        if (bVarC == null) {
            m2.s(b(), "onPluginReady, key:%s, handler is null", strD);
        } else {
            m2.j(b(), "onPluginReady, key:%s, handler is ready", strD);
            bVarC.p(surfaceTexture);
        }
    }

    public void h(String str, int i16, MotionEvent motionEvent) {
        String strD = i.d(str, i16);
        b();
        lf.b bVarC = c(str, i16, strD);
        if (bVarC == null) {
            m2.s(b(), "onPluginTouch, key:%s, handler is null", strD);
        } else {
            bVarC.c(motionEvent);
        }
    }

    public synchronized void i(String str, int i16) {
        String strD = i.d(str, i16);
        m2.j(b(), "removePlugin, key:%s", strD);
        ((ConcurrentHashMap) this.f310819b).remove(strD);
    }
}
