package gd5;

/* loaded from: classes10.dex */
public class q implements c {

    /* renamed from: a, reason: collision with root package name */
    public static int f237622a;

    /* renamed from: b, reason: collision with root package name */
    public static int[] f237623b;

    public static void a(String str, Object obj) {
        synchronized (q.class) {
            if ("fingerprint_type".equals(str)) {
                f237622a = ((Integer) obj).intValue();
            } else if ("fingerprint_hardware_position".equals(str)) {
                f237623b = (int[]) obj;
            }
        }
    }
}
