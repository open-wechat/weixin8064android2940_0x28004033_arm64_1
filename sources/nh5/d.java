package nh5;

/* loaded from: classes7.dex */
public class d extends b {

    /* renamed from: d, reason: collision with root package name */
    public final String f311514d;

    /* renamed from: e, reason: collision with root package name */
    public final String f311515e;

    public d(String str, String str2, String str3) {
        super(str);
        this.f311514d = str2;
        this.f311515e = str3;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str = this.f311514d;
        String str2 = this.f311515e;
        c cVar = new c(20, str, str2);
        String message = super.getMessage();
        if (str == null || str2 == null || str.equals(str2)) {
            return a.i(message, str, str2);
        }
        cVar.f311512b = 0;
        int iMin = Math.min(str.length(), str2.length());
        while (true) {
            int i16 = cVar.f311512b;
            if (i16 >= iMin || str.charAt(i16) != str2.charAt(cVar.f311512b)) {
                break;
            }
            cVar.f311512b++;
        }
        int length = str.length() - 1;
        int length2 = str2.length() - 1;
        while (true) {
            int i17 = cVar.f311512b;
            if (length2 < i17 || length < i17 || str.charAt(length) != str2.charAt(length2)) {
                break;
            }
            length2--;
            length--;
        }
        cVar.f311513c = str.length() - length;
        return a.i(message, cVar.a(str), cVar.a(str2));
    }
}
