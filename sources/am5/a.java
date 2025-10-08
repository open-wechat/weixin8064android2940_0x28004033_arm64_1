package am5;

import java.io.IOException;

/* loaded from: classes14.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f4529d;

    public a(h hVar) {
        this.f4529d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f4529d;
        do {
            try {
            } catch (IOException e16) {
                hVar.c(e16, null);
                return;
            }
        } while (hVar.g());
    }
}
