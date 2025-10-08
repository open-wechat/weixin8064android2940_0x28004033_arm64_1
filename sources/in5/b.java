package in5;

/* loaded from: classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f271250a;

    /* renamed from: b, reason: collision with root package name */
    public int f271251b;

    /* renamed from: c, reason: collision with root package name */
    public int f271252c;

    public b(int i16, String str, String str2) {
        this.f271250a = str;
    }

    public final String a(String str) {
        String string = "[" + str.substring(this.f271251b, (str.length() - this.f271252c) + 1) + "]";
        int i16 = this.f271251b;
        String str2 = this.f271250a;
        if (i16 > 0) {
            StringBuilder sb6 = new StringBuilder();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.f271251b > 20 ? "..." : "");
            sb7.append(str2.substring(Math.max(0, this.f271251b - 20), this.f271251b));
            sb6.append(sb7.toString());
            sb6.append(string);
            string = sb6.toString();
        }
        if (this.f271252c <= 0) {
            return string;
        }
        StringBuilder sb8 = new StringBuilder();
        sb8.append(string);
        int iMin = Math.min((str2.length() - this.f271252c) + 1 + 20, str2.length());
        StringBuilder sb9 = new StringBuilder();
        sb9.append(str2.substring((str2.length() - this.f271252c) + 1, iMin));
        sb9.append((str2.length() - this.f271252c) + 1 >= str2.length() - 20 ? "" : "...");
        sb8.append(sb9.toString());
        return sb8.toString();
    }
}
