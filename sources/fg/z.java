package fg;

import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import com.tencent.magicbrush.MagicBrush;

/* loaded from: classes8.dex */
public final class z implements u7.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MagicBrush f228895a;

    public z(MagicBrush magicBrush) {
        this.f228895a = magicBrush;
    }

    @Override // u7.d
    public void a(String path, Object obj, u7.e recycleHandler, ImageDecodeConfig config) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(recycleHandler, "recycleHandler");
        kotlin.jvm.internal.o.g(config, "config");
        MagicBrush magicBrush = this.f228895a;
        if (magicBrush.f30017a == 0) {
            if (obj != null) {
                ((IBitmap) obj).recycle();
                return;
            }
            return;
        }
        jg.g gVar = magicBrush.f30022f;
        if (gVar != null) {
            gVar.j(new m(magicBrush, recycleHandler, path, obj, config), false);
        } else if (obj != null) {
            ((IBitmap) obj).recycle();
        }
    }

    @Override // u7.d
    public void b(String path, u7.c event, u7.a decodeInfo) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(decodeInfo, "decodeInfo");
    }
}
