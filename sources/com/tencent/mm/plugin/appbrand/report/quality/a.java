package com.tencent.mm.plugin.appbrand.report.quality;

/* loaded from: classes8.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final String a() {
        bn5.a aVar = new bn5.a();
        byte[] byteArray = b.f83065b.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        int length = byteArray.length;
        int i16 = 0;
        while (true) {
            String str = "0";
            if (i16 >= length) {
                break;
            }
            String strValueOf = String.valueOf((int) byteArray[i16]);
            if (!(strValueOf.length() == 0)) {
                str = strValueOf;
            }
            aVar.c(str);
            i16++;
        }
        return aVar.f17157e == 0 ? "0" : aVar.toString();
    }
}
