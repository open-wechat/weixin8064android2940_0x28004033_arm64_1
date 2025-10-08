package dn0;

import android.graphics.Point;
import android.opengl.EGLContext;
import com.tencent.mm.modelcontrol.VideoTransPara;
import hn0.q;
import kn0.c0;
import kn0.s;

/* loaded from: classes13.dex */
public final class p {

    /* renamed from: a */
    public static final p f215079a = new p();

    /* renamed from: b */
    public static pm0.c f215080b;

    public final kn0.b a(int i16, VideoTransPara videoTransPara, wm0.o camera, EGLContext eglContext, q view, pm0.c cVar) {
        kotlin.jvm.internal.o.g(videoTransPara, "videoTransPara");
        kotlin.jvm.internal.o.g(camera, "camera");
        kotlin.jvm.internal.o.g(eglContext, "eglContext");
        kotlin.jvm.internal.o.g(view, "view");
        o oVar = new o(i16);
        wm0.d dVar = wm0.d.f393530a;
        if (i16 == 2) {
            if (cVar == null) {
                f215080b = (pm0.c) oVar.invoke();
            } else {
                f215080b = cVar;
            }
            pm0.c cVar2 = f215080b;
            if (cVar2 != null) {
                if (dVar.a()) {
                    cVar2.u(videoTransPara.f66753d, videoTransPara.f66754e);
                } else if (camera.z() != null) {
                    cVar2.u(wm0.c.f393523c, wm0.c.f393522b);
                    cVar2.r(wm0.c.f393524d);
                    cVar2.m(wm0.c.f393528h);
                }
            }
            pm0.c cVar3 = f215080b;
            lm0.c previewTexture = view.getPreviewTexture();
            return new s(videoTransPara, cVar3, eglContext, previewTexture != null ? previewTexture.f298746e : -1);
        }
        if (cVar == null) {
            f215080b = (pm0.c) oVar.invoke();
        } else {
            f215080b = cVar;
        }
        pm0.c cVar4 = f215080b;
        if (cVar4 != null) {
            if (dVar.a()) {
                cVar4.u(videoTransPara.f66753d, videoTransPara.f66754e);
            } else if (camera.z() != null) {
                Point point = new Point(wm0.c.f393523c, wm0.c.f393522b);
                cVar4.u(point.x, point.y);
                cVar4.r(wm0.c.f393524d);
                cVar4.m(wm0.c.f393528h);
            }
        }
        pm0.c cVar5 = f215080b;
        lm0.c previewTexture2 = view.getPreviewTexture();
        return new c0(videoTransPara, cVar5, eglContext, previewTexture2 != null ? previewTexture2.f298746e : -1);
    }
}
