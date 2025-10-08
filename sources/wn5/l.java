package wn5;

import rn5.s;

/* loaded from: classes11.dex */
public abstract class l implements s {

    /* renamed from: d */
    public static final int f394045d;

    /* renamed from: e */
    public static final int f394046e;

    /* renamed from: f */
    public static final g f394047f;

    /* renamed from: g */
    public static final g f394048g;

    static {
        f394045d = 128;
        if (i.f394044b) {
            f394045d = 16;
        }
        String property = System.getProperty("rx.ring-buffer.size");
        if (property != null) {
            try {
                f394045d = Integer.parseInt(property);
            } catch (NumberFormatException e16) {
                System.err.println("Failed to set 'rx.buffer.size' with value " + property + " => " + e16.getMessage());
            }
        }
        f394046e = f394045d;
        f394047f = new j();
        f394048g = new k();
    }
}
