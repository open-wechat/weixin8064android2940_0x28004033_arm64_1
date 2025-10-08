package com.tencent.mm.plugin.appbrand.appcache;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public class x7 extends k11.b {

    /* renamed from: q, reason: collision with root package name */
    public final String f71658q;

    public x7(String str, int i16, String str2, String str3, k11.a aVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        String strA = aVar.a();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        objArr[2] = strA == null ? "" : strA;
        String str4 = String.format("WxaDebugPkg_%s_%d_%s", objArr);
        String strE = m8.e(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strE);
        Object[] objArr2 = new Object[3];
        objArr2[0] = Integer.valueOf(str.hashCode());
        objArr2[1] = Integer.valueOf(i16);
        String strA2 = aVar.a();
        objArr2[2] = Integer.valueOf((strA2 == null ? "" : strA2).hashCode());
        sb6.append(String.format("debug_%d_%d_%d", objArr2));
        String string = sb6.toString();
        Object[] objArr3 = new Object[3];
        objArr3[0] = str;
        objArr3[1] = Integer.valueOf(i16);
        String strA3 = aVar.a();
        objArr3[2] = strA3 != null ? strA3 : "";
        super(str4, string, str3, str, String.format("%s_%d_%s", objArr3).hashCode(), i16);
        this.f71658q = str2;
    }
}
