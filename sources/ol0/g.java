package ol0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.j1;
import di5.l;

/* loaded from: classes6.dex */
public final class g implements c {

    /* renamed from: d, reason: collision with root package name */
    public static final g f320430d = new g();

    @Override // ol0.c
    public boolean b(boolean z16, int i16, l lVar) {
        int i17;
        StringBuilder sb6 = new StringBuilder("WebView Count = ");
        synchronized (j1.class) {
            i17 = j1.f204303a;
        }
        sb6.append(i17);
        sb6.append(" force:");
        sb6.append(z16);
        sb6.append(", type:");
        sb6.append(i16);
        m2.j("MicroMsg.triggers.WebView", sb6.toString(), null);
        return true;
    }
}
