package t6;

import coil.size.PixelSize;
import coil.size.Size;
import java.io.File;

/* loaded from: classes12.dex */
public final class m extends g {

    /* renamed from: c, reason: collision with root package name */
    public static volatile int f361705c;

    /* renamed from: a, reason: collision with root package name */
    public static final m f361703a = new m();

    /* renamed from: b, reason: collision with root package name */
    public static final File f361704b = new File("/proc/self/fd");

    /* renamed from: d, reason: collision with root package name */
    public static volatile boolean f361706d = true;

    public m() {
        super(null);
    }

    @Override // t6.g
    public boolean a(Size size, z6.k kVar) {
        boolean z16;
        kotlin.jvm.internal.o.g(size, "size");
        if (size instanceof PixelSize) {
            PixelSize pixelSize = (PixelSize) size;
            if (pixelSize.f25614d < 75 || pixelSize.f25615e < 75) {
                return false;
            }
        }
        synchronized (this) {
            int i16 = f361705c;
            f361705c = i16 + 1;
            if (i16 >= 50) {
                f361705c = 0;
                String[] list = f361704b.list();
                if (list == null) {
                    list = new String[0];
                }
                int length = list.length;
                f361706d = length < 750;
                if (!f361706d && kVar != null && kVar.getLevel() <= 5) {
                    kVar.a("LimitedFileDescriptorHardwareBitmapService", 5, kotlin.jvm.internal.o.m("Unable to allocate more hardware bitmaps. Number of used file descriptors: ", Integer.valueOf(length)), null);
                }
            }
            z16 = f361706d;
        }
        return z16;
    }
}
