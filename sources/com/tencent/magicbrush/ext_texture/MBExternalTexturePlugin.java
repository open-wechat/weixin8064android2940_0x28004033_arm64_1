package com.tencent.magicbrush.ext_texture;

import android.graphics.SurfaceTexture;
import com.tencent.magicbrush.MBRuntime;
import di5.l;
import gl.d4;
import hg.i;
import ig.b;
import ig.c;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\fJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\r"}, d2 = {"Lcom/tencent/magicbrush/ext_texture/MBExternalTexturePlugin;", "Lig/b;", "", d4.COL_ID, "", "type", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "Loh5/f0;", "onSurfaceTextureLoad", "onSurfaceTextureUpdate", "onSurfaceTextureUnload", "ig/c", "lib-magicbrush-nano_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes8.dex */
public final class MBExternalTexturePlugin implements b {

    /* renamed from: a, reason: collision with root package name */
    public final MBRuntime f30065a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f30066b;

    public MBExternalTexturePlugin(MBRuntime runtime) {
        o.g(runtime, "runtime");
        this.f30065a = runtime;
        this.f30066b = new HashMap();
    }

    public final String a(String str, int i16) {
        return str + '#' + i16;
    }

    public void b(final String type, final int i16) {
        o.g(type, "type");
        String strA = a(type, i16);
        if (this.f30066b.containsKey(strA)) {
            this.f30066b.remove(strA);
            final MBRuntime mBRuntime = this.f30065a;
            if (mBRuntime.f30017a == 0) {
                return;
            }
            mBRuntime.n(new Runnable() { // from class: fg.i$$d
                @Override // java.lang.Runnable
                public final void run() {
                    MBRuntime mBRuntime2 = mBRuntime;
                    mBRuntime2.nativeUnregisterExtSurface(mBRuntime2.f30017a, i16, type);
                }
            });
        }
    }

    public final void onSurfaceTextureLoad(int i16, String type, SurfaceTexture surfaceTexture) {
        o.g(type, "type");
        o.g(surfaceTexture, "surfaceTexture");
        String strA = a(type, i16);
        c cVar = (c) this.f30066b.get(strA);
        if (cVar == null) {
            return;
        }
        i.b("MagicBrush", "surface texture loaded key = " + strA, new Object[0]);
        cVar.f269867c = surfaceTexture;
        cVar.f269869e.invoke(surfaceTexture);
    }

    public final void onSurfaceTextureUnload(int i16, String type) {
        o.g(type, "type");
        String strA = a(type, i16);
        i.b("MagicBrush", "surface texture unload key = " + strA, new Object[0]);
        c cVar = (c) this.f30066b.remove(strA);
        if (cVar == null) {
            return;
        }
        cVar.f269869e.invoke(null);
    }

    public final void onSurfaceTextureUpdate(int i16, String type) {
        SurfaceTexture surfaceTexture;
        l lVar;
        o.g(type, "type");
        c cVar = (c) this.f30066b.get(a(type, i16));
        if (cVar == null || (surfaceTexture = cVar.f269867c) == null || (lVar = cVar.f269870f) == null) {
            return;
        }
        lVar.invoke(surfaceTexture);
    }
}
