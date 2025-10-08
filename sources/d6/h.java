package d6;

import android.content.ComponentName;
import android.content.Context;
import t5.a0;

/* loaded from: classes11.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final String f208244a = a0.e("PackageManagerHelper");

    public static void a(Context context, Class cls, boolean z16) {
        String str = f208244a;
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z16 ? 1 : 2, 1);
            a0 a0VarC = a0.c();
            Object[] objArr = new Object[2];
            objArr[0] = cls.getName();
            objArr[1] = z16 ? "enabled" : "disabled";
            a0VarC.a(str, String.format("%s %s", objArr), new Throwable[0]);
        } catch (Exception e16) {
            a0 a0VarC2 = a0.c();
            Object[] objArr2 = new Object[2];
            objArr2[0] = cls.getName();
            objArr2[1] = z16 ? "enabled" : "disabled";
            a0VarC2.a(str, String.format("%s could not be %s", objArr2), e16);
        }
    }
}
