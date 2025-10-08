package od4;

import android.content.Context;
import android.media.ToneGenerator;
import android.provider.Settings;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f318772c;

    /* renamed from: d, reason: collision with root package name */
    public static Context f318773d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f318774a;

    /* renamed from: b, reason: collision with root package name */
    public final ToneGenerator f318775b;

    static {
        HashMap map = new HashMap();
        f318772c = map;
        map.put("1", 1);
        map.put("2", 2);
        map.put("3", 3);
        map.put("4", 4);
        map.put("5", 5);
        map.put("6", 6);
        map.put("7", 7);
        map.put("8", 8);
        map.put("9", 9);
        map.put("0", 0);
        map.put("#", 11);
        map.put("*", 10);
    }

    public c(Context context) {
        Object obj = new Object();
        this.f318774a = obj;
        f318773d = context;
        if (context != null) {
            try {
                synchronized (obj) {
                    boolean z16 = true;
                    if (Settings.System.getInt(f318773d.getContentResolver(), "dtmf_tone", 1) != 1) {
                        z16 = false;
                    }
                    if (z16 && this.f318775b == null) {
                        this.f318775b = new ToneGenerator(3, 66);
                    }
                }
            } catch (Exception e16) {
                e16.getMessage();
                this.f318775b = null;
            }
        }
    }
}
