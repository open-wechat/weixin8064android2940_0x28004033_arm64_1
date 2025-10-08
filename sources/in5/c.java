package in5;

/* loaded from: classes7.dex */
public class c extends AssertionError {

    /* renamed from: d, reason: collision with root package name */
    public final String f271253d;

    /* renamed from: e, reason: collision with root package name */
    public final String f271254e;

    public c(String str, String str2, String str3) {
        super(str);
        this.f271253d = str2;
        this.f271254e = str3;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str = this.f271253d;
        String str2 = this.f271254e;
        b bVar = new b(20, str, str2);
        String message = super.getMessage();
        if (str == null || str2 == null || str.equals(str2)) {
            return a.b(message, str, str2);
        }
        bVar.f271251b = 0;
        int iMin = Math.min(str.length(), str2.length());
        while (true) {
            int i16 = bVar.f271251b;
            if (i16 >= iMin || str.charAt(i16) != str2.charAt(bVar.f271251b)) {
                break;
            }
            bVar.f271251b++;
        }
        int length = str.length() - 1;
        int length2 = str2.length() - 1;
        while (true) {
            int i17 = bVar.f271251b;
            if (length2 < i17 || length < i17 || str.charAt(length) != str2.charAt(length2)) {
                break;
            }
            length2--;
            length--;
        }
        bVar.f271252c = str.length() - length;
        return a.b(message, bVar.a(str), bVar.a(str2));
    }
}
