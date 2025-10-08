package nx;

import com.tencent.unit_rc.LibraryLoader;

/* loaded from: classes7.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public static final b f314918d = new b();

    @Override // java.lang.Runnable
    public final void run() {
        LibraryLoader.INSTANCE.load("aff_biz");
        d.f314925a.a();
    }
}
