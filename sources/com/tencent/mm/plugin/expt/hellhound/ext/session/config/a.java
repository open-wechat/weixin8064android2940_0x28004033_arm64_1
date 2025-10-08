package com.tencent.mm.plugin.expt.hellhound.ext.session.config;

import android.app.Activity;
import java.lang.reflect.Field;
import wq4.no5;

/* loaded from: classes11.dex */
public abstract class a {
    public static boolean a(Activity activity, no5 no5Var) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        if (activity != null && no5Var != null) {
            Class<?> cls = Class.forName(no5Var.f405879d);
            String str = no5Var.f405880e;
            if (str != null && !str.isEmpty()) {
                String[] strArrSplit = no5Var.f405880e.split(",");
                if (strArrSplit.length <= 0) {
                    return false;
                }
                String[] strArrSplit2 = strArrSplit[0].split("\\|");
                Field declaredField = cls.getDeclaredField(strArrSplit2[0]);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(activity);
                if (strArrSplit.length == 1) {
                    return no5Var.f405881f.equals(obj);
                }
                int i16 = 1;
                while (i16 < strArrSplit.length) {
                    Class<?> cls2 = Class.forName(strArrSplit2[1]);
                    String[] strArrSplit3 = strArrSplit[i16].split("\\|");
                    Field declaredField2 = cls2.getDeclaredField(strArrSplit3[0]);
                    declaredField2.setAccessible(true);
                    obj = declaredField2.get(obj);
                    i16++;
                    strArrSplit2 = strArrSplit3;
                }
                return no5Var.f405881f.equals(obj);
            }
        }
        return false;
    }
}
