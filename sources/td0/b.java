package td0;

/* loaded from: classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public int f363623a;

    /* renamed from: b, reason: collision with root package name */
    public String f363624b;

    public b(int i16, String str) {
        this.f363623a = i16;
        this.f363624b = str;
    }

    public static b a(int i16, Object... objArr) {
        b bVar = new b();
        bVar.f363623a = i16;
        StringBuilder sb6 = new StringBuilder();
        int length = objArr.length - 1;
        for (int i17 = 0; i17 < length; i17++) {
            sb6.append(String.valueOf(objArr[i17]));
            sb6.append(',');
        }
        sb6.append(String.valueOf(objArr[length]));
        bVar.f363624b = sb6.toString();
        return bVar;
    }
}
