package nh5;

/* loaded from: classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f311511a;

    /* renamed from: b, reason: collision with root package name */
    public int f311512b;

    /* renamed from: c, reason: collision with root package name */
    public int f311513c;

    public c(int i16, String str, String str2) {
        this.f311511a = str;
    }

    public final String a(String str) {
        String string = "[" + str.substring(this.f311512b, (str.length() - this.f311513c) + 1) + "]";
        int i16 = this.f311512b;
        String str2 = this.f311511a;
        if (i16 > 0) {
            StringBuilder sb6 = new StringBuilder();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.f311512b > 20 ? "..." : "");
            sb7.append(str2.substring(Math.max(0, this.f311512b - 20), this.f311512b));
            sb6.append(sb7.toString());
            sb6.append(string);
            string = sb6.toString();
        }
        if (this.f311513c <= 0) {
            return string;
        }
        StringBuilder sb8 = new StringBuilder();
        sb8.append(string);
        int iMin = Math.min((str2.length() - this.f311513c) + 1 + 20, str2.length());
        StringBuilder sb9 = new StringBuilder();
        sb9.append(str2.substring((str2.length() - this.f311513c) + 1, iMin));
        sb9.append((str2.length() - this.f311513c) + 1 >= str2.length() - 20 ? "" : "...");
        sb8.append(sb9.toString());
        return sb8.toString();
    }
}
