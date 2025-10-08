package kj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f290565d;

    public z(String str) {
        this.f290565d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (v.j(this.f290565d) == 0) {
                v.b(true);
                v.g(v.e(false));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Box.PluginBox", e16, "[updateWordBankRes]", new Object[0]);
        }
    }
}
