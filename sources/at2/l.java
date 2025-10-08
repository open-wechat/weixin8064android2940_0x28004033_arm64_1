package at2;

/* loaded from: classes10.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f9123a = {0, 0, 0, 0};

    public void a(int i16) {
        if (i16 < 1 || i16 > 4) {
            return;
        }
        int i17 = i16 - 1;
        int[] iArr = this.f9123a;
        iArr[i17] = iArr[i17] + 1;
    }

    public String b() {
        StringBuilder sb6 = new StringBuilder();
        int[] iArr = this.f9123a;
        sb6.append(iArr[0]);
        sb6.append("#");
        sb6.append(iArr[1]);
        sb6.append("#");
        sb6.append(iArr[2]);
        sb6.append("#");
        sb6.append(iArr[3]);
        return sb6.toString();
    }
}
