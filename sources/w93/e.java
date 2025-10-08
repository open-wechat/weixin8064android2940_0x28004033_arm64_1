package w93;

import com.tencent.mm.plugin.report.service.g0;
import java.util.Map;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f389953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f389954e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f389955f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f389956g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f389957h;

    public e(h hVar, String str, long j16, long j17, long j18) {
        this.f389957h = hVar;
        this.f389953d = str;
        this.f389954e = j16;
        this.f389955f = j17;
        this.f389956g = j18;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (h.f389973i) {
            String str = "";
            int iIntValue = 0;
            int iIntValue2 = 0;
            for (Map.Entry entry : h.f389972h.entrySet()) {
                String str2 = (String) entry.getKey();
                iIntValue2 += ((Integer) entry.getValue()).intValue();
                if (((Integer) entry.getValue()).intValue() > iIntValue) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                    str = str2;
                }
                entry.getValue();
            }
            h.f389972h.clear();
            String str3 = "";
            int iIntValue3 = 0;
            int iIntValue4 = 0;
            for (Map.Entry entry2 : h.f389973i.entrySet()) {
                String str4 = (String) entry2.getKey();
                iIntValue3 += ((Integer) entry2.getValue()).intValue();
                if (((Integer) entry2.getValue()).intValue() > iIntValue4) {
                    iIntValue4 = ((Integer) entry2.getValue()).intValue();
                    str3 = str4;
                }
                entry2.getValue();
            }
            h.f389973i.clear();
            h hVar = this.f389957h;
            g gVar = new g(hVar);
            g gVar2 = new g(hVar);
            g gVar3 = new g(hVar);
            h.y(hVar, gVar, h.f389975k);
            h.y(this.f389957h, gVar2, h.f389976l);
            h.y(this.f389957h, gVar3, h.f389977m);
            h.f389975k.clear();
            h.f389976l.clear();
            h.f389977m.clear();
            int i16 = h.f389965a;
            int i17 = h.f389965a;
            int i18 = h.f389965a;
            int i19 = h.f389965a;
            int i26 = h.f389965a;
            int i27 = h.f389965a;
            int i28 = h.f389965a;
            int i29 = h.f389965a;
            int i36 = h.f389965a;
            int i37 = h.f389965a;
            int i38 = h.f389965a;
            int i39 = h.f389965a;
            if (gVar.f389962a > 0 && gVar2.f389962a > 0 && gVar3.f389962a > 0) {
                g0.INSTANCE.c(15686, this.f389953d, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue), str, Integer.valueOf(gVar.f389962a), Long.valueOf(gVar.f389963b), Long.valueOf(gVar.f389964c), Integer.valueOf(gVar2.f389962a), Long.valueOf(gVar2.f389963b), Long.valueOf(gVar2.f389964c), Integer.valueOf(gVar3.f389962a), Long.valueOf(gVar3.f389963b), Long.valueOf(gVar3.f389964c), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4), str3, Integer.valueOf(h.f389966b), Integer.valueOf(h.f389967c), Integer.valueOf(h.f389965a), Integer.valueOf(h.f389970f), Integer.valueOf(h.f389971g), Long.valueOf(this.f389954e), Long.valueOf(this.f389955f), Long.valueOf(this.f389956g), Integer.valueOf((h.f389968d - h.f389970f) + h.f389967c), Integer.valueOf(h.f389969e - h.f389971g));
                this.f389957h.B(h.f389965a, gVar2.f389964c, gVar3.f389964c, gVar.f389964c, h.f389967c + iIntValue3, iIntValue2, this.f389955f, this.f389956g, (h.f389968d - h.f389970f) + h.f389967c, h.f389969e - h.f389971g);
            }
            h.f389966b = 0;
            h.f389967c = 0;
            h.f389965a = 0;
            h.f389968d = 0;
            h.f389969e = 0;
            h.f389970f = 0;
            h.f389971g = 0;
            h.z(this.f389957h, this.f389953d);
            h.f389974j.clear();
        }
    }
}
