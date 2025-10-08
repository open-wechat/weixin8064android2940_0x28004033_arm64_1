package rl5;

import bm5.v;
import java.io.IOException;

/* loaded from: classes14.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f346876d;

    public e(k kVar) {
        this.f346876d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f346876d) {
            k kVar = this.f346876d;
            if ((!kVar.f346908t) || kVar.f346909u) {
                return;
            }
            try {
                kVar.y();
            } catch (IOException unused) {
                this.f346876d.f346910v = true;
            }
            try {
                if (this.f346876d.j()) {
                    this.f346876d.u();
                    this.f346876d.f346906r = 0;
                }
            } catch (IOException unused2) {
                k kVar2 = this.f346876d;
                kVar2.f346911w = true;
                kVar2.f346904p = v.a(new bm5.h());
            }
        }
    }
}
