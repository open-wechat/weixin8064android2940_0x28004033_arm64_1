package lh4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y f298197d;

    /* renamed from: e */
    public final /* synthetic */ d f298198e;

    public c(y yVar, d dVar) {
        this.f298197d = yVar;
        this.f298198e = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f298197d.C;
        StringBuilder sb6 = new StringBuilder("onAppBackground delay run isBackground: %s, hashCode: ");
        d dVar = this.f298198e;
        sb6.append(dVar.hashCode());
        m2.j(str, sb6.toString(), Boolean.valueOf(dVar.f298200e));
        if (dVar.f298200e) {
            y yVar = dVar.f298201f;
            if (yVar.f289563w) {
                return;
            }
            yVar.pause();
        }
    }
}
