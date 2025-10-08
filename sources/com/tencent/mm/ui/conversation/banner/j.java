package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class j {
    public static yp4.a a(Context context, i iVar, Object[] objArr) {
        yp4.a mVar;
        int iOrdinal = iVar.ordinal();
        if (iOrdinal == 0) {
            return new a0(context);
        }
        boolean zBooleanValue = false;
        if (iOrdinal == 1) {
            if (objArr == null || objArr.length != 2) {
                return null;
            }
            Object obj = objArr[0];
            String string = obj != null ? obj.toString() : null;
            Object obj2 = objArr[1];
            String string2 = obj2 != null ? obj2.toString() : null;
            if (n8.b().o() == null) {
                m2.s("MicroMsg.BannerFactory", "recommend banner stg is null. this may be caused by account async init.", null);
            }
            if (n8.b().o() == null) {
                return null;
            }
            if (n8.b().o().f(string) || n8.b().o().f(string2)) {
                return new l(context, string, string2);
            }
            return null;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                if (iOrdinal == 4) {
                    return new k0(context);
                }
                if (iOrdinal == 5) {
                    return new m0(context);
                }
                if (iOrdinal == 7) {
                    return new o0(context);
                }
                if (iOrdinal == 9) {
                    return new e(context);
                }
                if (iOrdinal == 12) {
                    return new q0(context);
                }
                if (iOrdinal == 14) {
                    return new sw4.e(context, (objArr == null || objArr.length <= 0) ? pt0.c.Main : (pt0.c) objArr[0]);
                }
                if (iOrdinal != 15) {
                    return null;
                }
                return new l05.g(context);
            }
            if (objArr == null || objArr.length != 3) {
                return null;
            }
            Object obj3 = objArr[0];
            String string3 = obj3 != null ? obj3.toString() : null;
            Object obj4 = objArr[1];
            String string4 = obj4 != null ? obj4.toString() : null;
            Object obj5 = objArr[2];
            if (obj5 != null && (obj5 instanceof Boolean)) {
                zBooleanValue = ((Boolean) obj5).booleanValue();
            }
            if ((!j1.a() || n8.b().p() == null || !n8.b().p().f(string3)) && !n8.b().p().f(string4)) {
                return null;
            }
            mVar = new o(context, string3, string4, zBooleanValue);
        } else {
            if (objArr == null || objArr.length != 3) {
                return null;
            }
            Object obj6 = objArr[0];
            String string5 = obj6 != null ? obj6.toString() : null;
            Object obj7 = objArr[1];
            String string6 = obj7 != null ? obj7.toString() : null;
            Object obj8 = objArr[2];
            if (obj8 != null && (obj8 instanceof Boolean)) {
                zBooleanValue = ((Boolean) obj8).booleanValue();
            }
            if ((!j1.a() || n8.b().p() == null || !n8.b().p().f(string5)) && !n8.b().p().f(string6)) {
                return null;
            }
            mVar = new m(context, string5, string6, zBooleanValue);
        }
        return mVar;
    }
}
