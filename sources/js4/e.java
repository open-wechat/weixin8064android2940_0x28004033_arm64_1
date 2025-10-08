package js4;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: c */
    public static DisplayMetrics f284024c = null;

    /* renamed from: d */
    public static DisplayMetrics f284025d = null;

    /* renamed from: e */
    public static DisplayMetrics f284026e = null;

    /* renamed from: f */
    public static boolean f284027f = true;

    /* renamed from: g */
    public static float f284028g = 1.0f;

    /* renamed from: h */
    public static boolean f284029h;

    /* renamed from: i */
    public static int f284030i;

    /* renamed from: j */
    public static g f284031j;

    /* renamed from: k */
    public static final Boolean f284032k = Boolean.FALSE;

    /* renamed from: l */
    public static final Boolean f284033l = Boolean.TRUE;

    /* renamed from: m */
    public static boolean f284034m = false;

    /* renamed from: n */
    public static final boolean f284035n;

    /* renamed from: a */
    public Method f284036a = null;

    /* renamed from: b */
    public Field f284037b = null;

    static {
        f284035n = false;
        String str = Build.BRAND;
        if (str != null) {
            String lowerCase = str.toLowerCase();
            if ((lowerCase.contains("huawei") || lowerCase.contains("honor")) && Build.VERSION.SDK_INT == 24) {
                f284035n = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x02f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0335 A[PHI: r1
  0x0335: PHI (r1v30 float) = (r1v29 float), (r1v35 float) binds: [B:294:0x0333, B:291:0x032c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x027a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e(android.util.DisplayMetrics r27) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js4.e.<init>(android.util.DisplayMetrics):void");
    }

    public static void a(e eVar, String str) {
        eVar.getClass();
        ql3.f.INSTANCE.idkeyStat(1055L, 1L, 1L, false);
        m2.j("MicroMsg.MMDensityManager", "killSelfAndCallUp, mIcheckDensitylistener:%s", f284031j);
        g gVar = f284031j;
        if (gVar != null) {
            ((os4.m) gVar).a();
        }
    }

    public static boolean c() {
        String str = Build.BRAND;
        if (x8.K0(str)) {
            return false;
        }
        if (f284035n) {
            return true;
        }
        if (f284032k.booleanValue() && oj.v()) {
            m2.j("MicroMsg.MMDensityManager", "dancy huaweiSpecial all!!", null);
            return true;
        }
        if (f284033l.booleanValue() && f284029h) {
            return true;
        }
        str.contains("samsung");
        return false;
    }

    public static DisplayMetrics d() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.setTo(f284025d);
        return displayMetrics;
    }

    public static float f() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.density;
    }

    public static int g() {
        return r4.H(a3.e()).getInt("screenResolution_target_field", 400);
    }

    public static boolean h() {
        return f284027f && !c();
    }

    public static void k(int i16) {
        r4.H(a3.e()).putInt("screenResolution_target_field", i16);
    }

    public Configuration b(Configuration configuration) {
        if (!h()) {
            return configuration;
        }
        Configuration configuration2 = new Configuration(configuration);
        configuration2.densityDpi = e().densityDpi;
        i();
        return configuration2;
    }

    public DisplayMetrics e() {
        if (!h()) {
            return f284026e;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.setTo(f284024c);
        return displayMetrics;
    }

    public final void i() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            DisplayMetrics displayMetricsE = e();
            if (this.f284036a == null) {
                Method declaredMethod = Bitmap.class.getDeclaredMethod("setDefaultDensity", Integer.TYPE);
                declaredMethod.setAccessible(true);
                this.f284036a = declaredMethod;
            }
            this.f284036a.invoke(null, Integer.valueOf(displayMetricsE.densityDpi));
            if (this.f284037b == null) {
                Field declaredField = DisplayMetrics.class.getDeclaredField("DENSITY_DEVICE");
                this.f284037b = declaredField;
                if (!f284034m) {
                    try {
                        declaredField.setAccessible(true);
                        Field declaredField2 = Field.class.getDeclaredField("accessFlags");
                        declaredField2.setAccessible(true);
                        declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
                    } catch (Exception e16) {
                        m2.n("MicroMsg.MMDensityManager", e16, "", new Object[0]);
                        f284034m = true;
                    }
                }
            }
            this.f284037b.setInt(null, displayMetricsE.densityDpi);
        } catch (Exception e17) {
            m2.n("MicroMsg.MMDensityManager", e17, "", new Object[0]);
        }
    }

    public final String j(DisplayMetrics displayMetrics) {
        return displayMetrics != null ? String.format("scaledDensity:%s densityDpi:%s density:%s", Float.valueOf(displayMetrics.scaledDensity), Integer.valueOf(displayMetrics.densityDpi), Float.valueOf(displayMetrics.density)) : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(android.content.res.Configuration r18, android.util.DisplayMetrics r19) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 838
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js4.e.l(android.content.res.Configuration, android.util.DisplayMetrics):void");
    }
}
