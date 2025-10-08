package wf5;

import gg5.w3;
import gg5.z3;
import java.io.File;
import java.io.IOException;

/* loaded from: classes6.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f391799d;

    public i0(String str) {
        this.f391799d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException, IOException {
        try {
            Thread.sleep(5000L);
        } catch (InterruptedException e16) {
            w3.d("XWebSavePageHelper", "savePage, sleep error:", e16);
        }
        String str = this.f391799d;
        z3.d(new File[]{new File(str)}, str + ".zip", -1);
    }
}
