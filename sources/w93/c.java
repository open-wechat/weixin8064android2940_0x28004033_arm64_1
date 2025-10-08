package w93;

import com.tencent.mm.sdk.platformtools.z2;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f389939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f389940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f389941f;

    public c(h hVar, String str, String str2, boolean z16) {
        this.f389939d = str;
        this.f389940e = str2;
        this.f389941f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f389939d + "-" + z2.a(this.f389940e);
        synchronized (h.f389973i) {
            if (h.f389973i.containsKey(str)) {
                h.f389973i.put(str, Integer.valueOf(((Integer) h.f389973i.get(str)).intValue() + 1));
            } else {
                h.f389973i.put(str, 1);
            }
            if (this.f389941f) {
                h.f389968d++;
            } else {
                h.f389969e++;
            }
        }
    }
}
