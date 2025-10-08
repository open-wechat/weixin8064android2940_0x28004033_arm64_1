package oe3;

import com.tencent.mm.plugin.performance.elf.MainProcessChecker;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainProcessChecker f319186d;

    public h(MainProcessChecker mainProcessChecker) {
        this.f319186d = mainProcessChecker;
    }

    @Override // java.lang.Runnable
    public void run() {
        MainProcessChecker mainProcessChecker = this.f319186d;
        if (!mainProcessChecker.f144156b.f319180e) {
            m2.s(mainProcessChecker.e(), "[onCallUp] you can't see me, perry!", null);
        } else {
            m2.s(mainProcessChecker.e(), "[onCallUp] My God, you saw me!", null);
            ql3.f.INSTANCE.idkeyStat(959L, 7L, 1L, true);
        }
    }
}
