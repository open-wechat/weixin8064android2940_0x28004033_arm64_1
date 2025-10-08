package w93;

import com.tencent.mm.sdk.platformtools.z2;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f389937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f389938e;

    public b(h hVar, String str, String str2) {
        this.f389937d = str;
        this.f389938e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f389937d + "-" + z2.a(this.f389938e);
        synchronized (h.f389973i) {
            if (h.f389972h.containsKey(str)) {
                h.f389972h.put(str, Integer.valueOf(((Integer) h.f389972h.get(str)).intValue() + 1));
            } else {
                h.f389972h.put(str, 1);
            }
            h.f389966b++;
        }
    }
}
