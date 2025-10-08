package pt2;

import android.os.Debug;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a */
    public static final a f330613a = new a();

    public final void a(int i16, int i17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, i16, i17);
    }

    public final void b(int i16) {
        m2.j("ImageCropReport", "inc: " + i16, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, (long) i16, 1L);
    }

    public final void c(int i16) {
        Debug.MemoryInfo memoryInfoB = vi.d.b(a3.f181960a);
        if (memoryInfoB != null) {
            a aVar = f330613a;
            aVar.a(i16, memoryInfoB.nativePss);
            aVar.a(i16 + 1, memoryInfoB.dalvikPss);
        }
    }
}
