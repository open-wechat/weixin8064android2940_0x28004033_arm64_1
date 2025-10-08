package kk3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f290959d;

    public n(String str) {
        this.f290959d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("exec delete filePath:");
        String str = this.f290959d;
        sb6.append(str);
        m2.j("MicroMsg.MediaFileUtil", sb6.toString(), null);
        w6.f(str);
    }
}
