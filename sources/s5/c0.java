package s5;

import android.content.pm.PackageInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class c0 extends i {

    /* renamed from: d, reason: collision with root package name */
    public final Pattern f351876d;

    public c0(String str, String str2) {
        super(str, str2);
        this.f351876d = Pattern.compile("\\A\\d+");
    }

    @Override // s5.j
    public boolean b() {
        int i16;
        PackageInfo packageInfoA;
        boolean zB = super.b();
        if (!zB || (i16 = Build.VERSION.SDK_INT) >= 29) {
            return zB;
        }
        int i17 = r5.m.f342044a;
        if (i16 >= 26) {
            packageInfoA = o.a();
        } else {
            try {
                packageInfoA = r5.m.a();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                packageInfoA = null;
            }
        }
        if (packageInfoA == null) {
            return false;
        }
        Matcher matcher = this.f351876d.matcher(packageInfoA.versionName);
        return matcher.find() && Integer.parseInt(packageInfoA.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
