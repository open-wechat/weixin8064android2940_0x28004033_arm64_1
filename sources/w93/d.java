package w93;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.z2;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f389942d;

    /* renamed from: e */
    public final /* synthetic */ String f389943e;

    /* renamed from: f */
    public final /* synthetic */ long f389944f;

    /* renamed from: g */
    public final /* synthetic */ long f389945g;

    /* renamed from: h */
    public final /* synthetic */ long f389946h;

    /* renamed from: i */
    public final /* synthetic */ boolean f389947i;

    /* renamed from: m */
    public final /* synthetic */ String f389948m;

    /* renamed from: n */
    public final /* synthetic */ long f389949n;

    /* renamed from: o */
    public final /* synthetic */ long f389950o;

    /* renamed from: p */
    public final /* synthetic */ long f389951p;

    /* renamed from: q */
    public final /* synthetic */ h f389952q;

    public d(h hVar, String str, String str2, long j16, long j17, long j18, boolean z16, String str3, long j19, long j26, long j27) {
        this.f389952q = hVar;
        this.f389942d = str;
        this.f389943e = str2;
        this.f389944f = j16;
        this.f389945g = j17;
        this.f389946h = j18;
        this.f389947i = z16;
        this.f389948m = str3;
        this.f389949n = j19;
        this.f389950o = j26;
        this.f389951p = j27;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f389942d + "-" + z2.a(this.f389943e);
        synchronized (h.f389973i) {
            if (h.f389973i.containsKey(str)) {
                h.A(this.f389952q, h.f389975k, str, this.f389944f);
                h.A(this.f389952q, h.f389976l, str, this.f389945g);
                h.A(this.f389952q, h.f389977m, str, this.f389946h);
                int iIntValue = ((Integer) h.f389973i.get(str)).intValue() - 1;
                if (iIntValue > 0) {
                    h.f389973i.put(str, Integer.valueOf(iIntValue));
                } else {
                    h.f389973i.remove(str);
                }
                if (this.f389947i) {
                    h.f389970f++;
                } else {
                    h.f389965a = 1;
                    h.f389971g++;
                }
            }
            if (h.f389972h.containsKey(str)) {
                int iIntValue2 = ((Integer) h.f389972h.get(str)).intValue() - 1;
                if (iIntValue2 > 0) {
                    h.f389972h.put(str, Integer.valueOf(iIntValue2));
                } else {
                    h.f389972h.remove(str);
                }
            }
            if (!this.f389947i && !TextUtils.isEmpty(this.f389948m)) {
                if (h.f389974j.containsKey(this.f389948m)) {
                    f fVar = (f) h.f389974j.get(this.f389948m);
                    if (fVar != null) {
                        fVar.f389958a++;
                    }
                    fVar.f389961d = this.f389949n;
                    fVar.f389960c = this.f389950o;
                    fVar.f389959b = this.f389951p;
                    h.f389974j.put(this.f389948m, fVar);
                } else {
                    f fVar2 = new f(this.f389952q);
                    fVar2.f389958a = 1;
                    fVar2.f389961d = this.f389949n;
                    fVar2.f389960c = this.f389950o;
                    fVar2.f389959b = this.f389951p;
                    h.f389974j.put(this.f389948m, fVar2);
                }
            }
        }
    }
}
