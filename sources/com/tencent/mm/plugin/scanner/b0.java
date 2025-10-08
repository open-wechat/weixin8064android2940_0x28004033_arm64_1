package com.tencent.mm.plugin.scanner;

import android.content.Context;
import android.content.res.Resources;
import android.os.Vibrator;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public abstract class b0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x002e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final oh5.l a(android.content.Context r18, android.view.View r19, java.util.ArrayList r20, int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.b0.a(android.content.Context, android.view.View, java.util.ArrayList, int):oh5.l");
    }

    public static final void b(Context context, View view, ArrayList dataList, int i16, a0 a0Var) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        if (view == null || dataList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(dataList);
        oh5.l lVarA = a(context, view, arrayList, i16);
        ArrayList arrayList2 = (ArrayList) lVarA.f319907d;
        ArrayList arrayList3 = (ArrayList) lVarA.f319908e;
        m2.j("MicroMsg.ScanCodeViewHelper", "handleCode  dataList:" + dataList.size() + "  dstPointListOnCurrentDisplay:" + arrayList3.size() + ' ', null);
        try {
            Object systemService = context.getSystemService("vibrator");
            Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            if (vibrator != null) {
                vibrator.vibrate(10L);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanCodeViewHelper", e16, "", new Object[0]);
        }
        if (arrayList2.size() != 0) {
            if (a0Var != null) {
                a0Var.a(arrayList3, arrayList2, arrayList);
            }
        } else if (dataList.size() > 0) {
            Object obj = dataList.get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) obj;
            if (a0Var != null) {
                a0Var.b(imageQBarDataBean, arrayList);
            }
        }
    }
}
