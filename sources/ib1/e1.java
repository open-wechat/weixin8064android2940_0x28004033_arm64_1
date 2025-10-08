package ib1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class e1 {

    /* renamed from: a, reason: collision with root package name */
    public static final zc1.a0 f269091a = new zc1.a0();

    public static void a(String str, s3.f fVar) {
        if (TextUtils.isEmpty(str) || fVar == null) {
            m2.e("Luggage.RequestPermissionRegistry", "addCallback fail, invalid arguments", null);
        } else {
            f269091a.d(str, fVar);
        }
    }

    public static void b(String str, s3.f fVar) {
        if (TextUtils.isEmpty(str) || fVar == null) {
            m2.e("Luggage.RequestPermissionRegistry", "removeCallback fail, invalid arguments", null);
        } else {
            f269091a.e(str, fVar);
        }
    }

    public static void c(String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e("Luggage.RequestPermissionRegistry", "removeCallbacks fail, invalid arguments", null);
        } else {
            f269091a.f(str);
        }
    }

    public static void d(String str, int i16, String[] strArr, int[] iArr, boolean z16) {
        if (str == null || str.length() == 0) {
            m2.e("Luggage.RequestPermissionRegistry", "removeCallback fail, invalid id", null);
            return;
        }
        Set setC = f269091a.c(str);
        if (setC != null) {
            Iterator it = setC.iterator();
            while (it.hasNext()) {
                ((s3.f) it.next()).onRequestPermissionsResult(i16, strArr, iArr);
            }
            if (z16) {
                setC.clear();
            }
        }
    }
}
