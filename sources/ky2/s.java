package ky2;

import com.tencent.mm.plugin.hp.tinker.TinkerPatchResultService;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TinkerPatchResultService f294570d;

    public s(TinkerPatchResultService tinkerPatchResultService) {
        this.f294570d = tinkerPatchResultService;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.s("Tinker.TinkerPatchResultService", "actually kill tinker patch service!", null);
        bf5.a.c(this.f294570d.getApplicationContext());
    }
}
