package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.os.Process;

/* loaded from: classes10.dex */
public abstract class c8 {
    public static void a(Context context, int i16, Number number) {
        com.tencent.mm.app.b5.e("MicroMsg.StartupILogsReport", "reportNumericValue: typeId:%s, value:%s", Integer.valueOf(i16), number);
        Integer numValueOf = Integer.valueOf(i16);
        String strV = x8.V(context, Process.myPid());
        if (strV == null) {
            strV = "";
        }
        com.tencent.mm.app.b5.b(21381, numValueOf, strV, number);
    }

    public static void b(Context context, int i16, String str) {
        String strReplace = str.replace(',', ';');
        com.tencent.mm.app.b5.e("MicroMsg.StartupILogsReport", "reportStringValue: typeId:%s, value:%s", Integer.valueOf(i16), strReplace);
        Integer numValueOf = Integer.valueOf(i16);
        String strV = x8.V(context, Process.myPid());
        if (strV == null) {
            strV = "";
        }
        com.tencent.mm.app.b5.b(21381, numValueOf, strV, 0, strReplace);
    }
}
