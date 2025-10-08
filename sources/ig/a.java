package ig;

import android.view.Surface;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.ext_texture.MBExternalTexturePlugin;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class a {
    public static void a(b bVar, final String type, final int i16, final int i17, final int i18, final Surface surface, l replaceCallback, l lVar, boolean z16, int i19, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerSurface");
        }
        l lVar2 = (i19 & 64) != 0 ? null : lVar;
        boolean z17 = (i19 & 128) != 0 ? true : z16;
        MBExternalTexturePlugin mBExternalTexturePlugin = (MBExternalTexturePlugin) bVar;
        mBExternalTexturePlugin.getClass();
        o.g(type, "type");
        o.g(replaceCallback, "replaceCallback");
        String strA = mBExternalTexturePlugin.a(type, i16);
        if (i17 <= 0 || i18 <= 0 || mBExternalTexturePlugin.f30066b.containsKey(strA)) {
            return;
        }
        mBExternalTexturePlugin.f30066b.put(strA, new c(i17, i18, null, surface, replaceCallback, lVar2));
        final MBRuntime mBRuntime = mBExternalTexturePlugin.f30065a;
        if (mBRuntime.f30017a == 0) {
            return;
        }
        final boolean z18 = z17;
        mBRuntime.n(new Runnable() { // from class: fg.i$$a
            @Override // java.lang.Runnable
            public final void run() {
                MBRuntime mBRuntime2 = mBRuntime;
                mBRuntime2.nativeRegisterExtSurface(mBRuntime2.f30017a, i16, type, i17, i18, surface, z18);
            }
        });
    }
}
