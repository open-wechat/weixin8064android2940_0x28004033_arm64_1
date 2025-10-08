package ft2;

/* loaded from: classes10.dex */
public class f2 {

    /* renamed from: b, reason: collision with root package name */
    public i2 f233403b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f233405d;

    /* renamed from: a, reason: collision with root package name */
    public boolean f233402a = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f233404c = false;

    public String toString() {
        StringBuilder sb6 = new StringBuilder("isOcr: ");
        sb6.append(this.f233402a);
        sb6.append(" cropArea: ");
        i2 i2Var = this.f233403b;
        sb6.append(i2Var == null ? "" : i2Var.toString());
        sb6.append(" coverIsVideo: ");
        sb6.append(this.f233404c);
        return sb6.toString();
    }
}
