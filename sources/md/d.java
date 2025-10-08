package md;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f303879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f303880e;

    public d(g gVar, long j16) {
        this.f303880e = gVar;
        this.f303879d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f303879d <= 0) {
            return;
        }
        synchronized (this.f303880e.f303892j) {
            long j16 = this.f303879d;
            if (j16 < 5120) {
                if (this.f303880e.f303892j.a(0)) {
                    f fVar = this.f303880e.f303892j;
                    fVar.put(0, fVar.get(0) + 1);
                } else {
                    this.f303880e.f303892j.put(0, 1);
                }
            } else if (j16 < 10240) {
                if (this.f303880e.f303892j.a(1)) {
                    f fVar2 = this.f303880e.f303892j;
                    fVar2.put(1, fVar2.get(1) + 1);
                } else {
                    this.f303880e.f303892j.put(1, 1);
                }
            } else if (j16 < 20480) {
                if (this.f303880e.f303892j.a(2)) {
                    f fVar3 = this.f303880e.f303892j;
                    fVar3.put(2, fVar3.get(2) + 1);
                } else {
                    this.f303880e.f303892j.put(2, 1);
                }
            } else if (j16 < 51200) {
                if (this.f303880e.f303892j.a(3)) {
                    f fVar4 = this.f303880e.f303892j;
                    fVar4.put(3, fVar4.get(3) + 1);
                } else {
                    this.f303880e.f303892j.put(3, 1);
                }
            } else if (j16 < 102400) {
                if (this.f303880e.f303892j.a(4)) {
                    f fVar5 = this.f303880e.f303892j;
                    fVar5.put(4, fVar5.get(4) + 1);
                } else {
                    this.f303880e.f303892j.put(4, 1);
                }
            } else if (j16 < 153600) {
                if (this.f303880e.f303892j.a(5)) {
                    f fVar6 = this.f303880e.f303892j;
                    fVar6.put(5, fVar6.get(5) + 1);
                } else {
                    this.f303880e.f303892j.put(5, 1);
                }
            } else if (j16 < 204800) {
                if (this.f303880e.f303892j.a(6)) {
                    f fVar7 = this.f303880e.f303892j;
                    fVar7.put(6, fVar7.get(6) + 1);
                } else {
                    this.f303880e.f303892j.put(6, 1);
                }
            } else if (j16 < 512000) {
                if (this.f303880e.f303892j.a(7)) {
                    f fVar8 = this.f303880e.f303892j;
                    fVar8.put(7, fVar8.get(7) + 1);
                } else {
                    this.f303880e.f303892j.put(7, 1);
                }
            } else if (j16 < 1048576) {
                if (this.f303880e.f303892j.a(8)) {
                    f fVar9 = this.f303880e.f303892j;
                    fVar9.put(8, fVar9.get(8) + 1);
                } else {
                    this.f303880e.f303892j.put(8, 1);
                }
            } else if (j16 < 2097152) {
                if (this.f303880e.f303892j.a(9)) {
                    f fVar10 = this.f303880e.f303892j;
                    fVar10.put(9, fVar10.get(9) + 1);
                } else {
                    this.f303880e.f303892j.put(9, 1);
                }
            } else if (j16 < 3145728) {
                if (this.f303880e.f303892j.a(10)) {
                    f fVar11 = this.f303880e.f303892j;
                    fVar11.put(10, fVar11.get(10) + 1);
                } else {
                    this.f303880e.f303892j.put(10, 1);
                }
            } else if (this.f303880e.f303892j.a(11)) {
                f fVar12 = this.f303880e.f303892j;
                fVar12.put(11, fVar12.get(11) + 1);
            } else {
                this.f303880e.f303892j.put(11, 1);
            }
        }
    }
}
