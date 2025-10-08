package cz1;

/* loaded from: classes9.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f207018a;

    /* renamed from: b, reason: collision with root package name */
    public final String f207019b;

    /* renamed from: c, reason: collision with root package name */
    public final int f207020c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f207021d;

    public o(int i16, String str, int i17) {
        this.f207021d = false;
        this.f207018a = i16;
        this.f207019b = str;
        this.f207021d = false;
        this.f207020c = i17;
    }

    public String toString() {
        return "QrCodeModel{type=" + this.f207018a + ", url='" + this.f207019b + "', flagTimeout=" + this.f207021d + '}';
    }

    public o(boolean z16) {
        this.f207021d = false;
        this.f207021d = z16;
    }
}
