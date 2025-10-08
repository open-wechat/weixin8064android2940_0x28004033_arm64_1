package oe3;

import com.tencent.mm.plugin.performance.elf.MainProcessChecker;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes11.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainProcessChecker f319185d;

    public g(MainProcessChecker mainProcessChecker) {
        this.f319185d = mainProcessChecker;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        MainProcessChecker mainProcessChecker = this.f319185d;
        if (mainProcessChecker.f144163i || mainProcessChecker.h()) {
            m2.e("MicroMsg.MainProcessChecker", "escaped killing", null);
            return;
        }
        mainProcessChecker.A |= 256;
        mainProcessChecker.r(true);
        mainProcessChecker.i();
    }
}
