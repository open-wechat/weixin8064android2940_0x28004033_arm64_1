package ke;

import java.util.HashMap;

/* loaded from: classes8.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f288637d;

    /* renamed from: e */
    public final /* synthetic */ String f288638e;

    /* renamed from: f */
    public final /* synthetic */ HashMap f288639f;

    public k(int i16, String str, HashMap map) {
        this.f288637d = i16;
        this.f288638e = str;
        this.f288639f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n.f288658a.a(this.f288637d, this.f288638e, this.f288639f);
    }
}
