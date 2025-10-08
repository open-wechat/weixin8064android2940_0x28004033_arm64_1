package s3;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes9.dex */
public abstract class h extends u3.j {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f351581c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(Activity activity, String[] strArr, int i16) {
        HashSet hashSet = new HashSet();
        for (int i17 = 0; i17 < strArr.length; i17++) {
            if (TextUtils.isEmpty(strArr[i17])) {
                throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i17], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i17));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i18 = 0;
            for (int i19 = 0; i19 < strArr.length; i19++) {
                if (!hashSet.contains(Integer.valueOf(i19))) {
                    strArr2[i18] = strArr[i19];
                    i18++;
                }
            }
        }
        if (activity instanceof g) {
            ((g) activity).validateRequestPermissionsRequestCode(i16);
        }
        c.b(activity, strArr, i16);
    }

    public static boolean e(Activity activity, String str) {
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return i16 >= 32 ? e.a(activity, str) : i16 == 31 ? d.b(activity, str) : c.c(activity, str);
        }
        return false;
    }
}
