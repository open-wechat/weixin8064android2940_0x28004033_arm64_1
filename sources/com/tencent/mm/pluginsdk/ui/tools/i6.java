package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import dl.fq;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class i6 {

    /* renamed from: a, reason: collision with root package name */
    public static final i6 f181266a = new i6();

    public final ArrayList a(RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent) {
        fq fqVar;
        fq fqVar2;
        fq fqVar3;
        fq fqVar4;
        fq fqVar5;
        fq fqVar6;
        fq fqVar7;
        fq fqVar8;
        fq fqVar9;
        fq fqVar10;
        fq fqVar11;
        fq fqVar12;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (recogQBarOfImageFileResultEvent != null && (fqVar12 = recogQBarOfImageFileResultEvent.f52010g) != null && (arrayList = fqVar12.f212847b) != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof String) {
                    arrayList3.add(next);
                }
            }
        }
        int i16 = 1;
        int i17 = (recogQBarOfImageFileResultEvent == null || (fqVar11 = recogQBarOfImageFileResultEvent.f52010g) == null) ? 1 : fqVar11.f212852g;
        if (recogQBarOfImageFileResultEvent != null && (fqVar10 = recogQBarOfImageFileResultEvent.f52010g) != null) {
            i16 = fqVar10.f212853h;
        }
        int i18 = 0;
        boolean z16 = (recogQBarOfImageFileResultEvent == null || (fqVar9 = recogQBarOfImageFileResultEvent.f52010g) == null) ? false : fqVar9.f212857l;
        String str = (recogQBarOfImageFileResultEvent == null || (fqVar8 = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar8.f212846a;
        if (str == null) {
            str = "";
        }
        for (Object obj : arrayList3) {
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            ImageQBarDataBean imageQBarDataBean = new ImageQBarDataBean();
            imageQBarDataBean.f149281d = (String) obj;
            i6 i6Var = f181266a;
            imageQBarDataBean.f149284g = i6Var.g((recogQBarOfImageFileResultEvent == null || (fqVar7 = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar7.f212849d, i18);
            imageQBarDataBean.f149282e = i6Var.f((recogQBarOfImageFileResultEvent == null || (fqVar6 = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar6.f212848c, i18);
            imageQBarDataBean.f149283f = i6Var.f((recogQBarOfImageFileResultEvent == null || (fqVar5 = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar5.f212850e, i18);
            imageQBarDataBean.f149290p = i6Var.f((recogQBarOfImageFileResultEvent == null || (fqVar4 = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar4.f212851f, i18);
            imageQBarDataBean.f149285h = i6Var.e((recogQBarOfImageFileResultEvent == null || (fqVar3 = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar3.f212854i, i18) / i17;
            imageQBarDataBean.f149286i = i6Var.e((recogQBarOfImageFileResultEvent == null || (fqVar2 = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar2.f212855j, i18) / i16;
            imageQBarDataBean.f149287m = i17;
            imageQBarDataBean.f149288n = i16;
            imageQBarDataBean.f149289o = str;
            imageQBarDataBean.f149291q = z16;
            ArrayList arrayList4 = (recogQBarOfImageFileResultEvent == null || (fqVar = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar.f212858m;
            if (arrayList4 != null && arrayList4.size() > 3 && arrayList4.size() >= i18 * 4) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Float.valueOf(i6Var.e(arrayList4, i18)));
                arrayList5.add(Float.valueOf(i6Var.e(arrayList4, i19)));
                arrayList5.add(Float.valueOf(i6Var.e(arrayList4, i18 + 2)));
                arrayList5.add(Float.valueOf(i6Var.e(arrayList4, i18 + 3)));
                imageQBarDataBean.f149292r = arrayList5;
            }
            arrayList2.add(imageQBarDataBean);
            i18 = i19;
        }
        return arrayList2;
    }

    public final int b(RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent) {
        fq fqVar;
        int iF = f((recogQBarOfImageFileResultEvent == null || (fqVar = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar.f212848c, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.QBarOfImageFileResultEventDataParser", "getEventCodeType " + iF, null);
        return iF;
    }

    public final int c(RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent) {
        fq fqVar;
        int iF = f((recogQBarOfImageFileResultEvent == null || (fqVar = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar.f212850e, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.QBarOfImageFileResultEventDataParser", "getEventCodeVersion " + iF, null);
        return iF;
    }

    public final String d(RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent) {
        fq fqVar;
        String strG = g((recogQBarOfImageFileResultEvent == null || (fqVar = recogQBarOfImageFileResultEvent.f52010g) == null) ? null : fqVar.f212847b, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.QBarOfImageFileResultEventDataParser", "getEventResult ".concat(strG), null);
        return strG;
    }

    public final float e(ArrayList arrayList, int i16) {
        float fFloatValue = 0.0f;
        if (!(arrayList == null || arrayList.isEmpty()) && i16 >= 0 && i16 < arrayList.size()) {
            try {
                Object obj = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                fFloatValue = ((Float) obj).floatValue();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.scanner.QBarOfImageFileResultEventDataParser", e16, "", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.QBarOfImageFileResultEventDataParser", "getValueFloat:" + fFloatValue + "   index:" + i16, null);
        return fFloatValue;
    }

    public final int f(ArrayList arrayList, int i16) {
        int iIntValue = 0;
        if (!(arrayList == null || arrayList.isEmpty()) && i16 >= 0 && i16 < arrayList.size()) {
            try {
                Object obj = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                iIntValue = ((Integer) obj).intValue();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.scanner.QBarOfImageFileResultEventDataParser", e16, "", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.QBarOfImageFileResultEventDataParser", "getValueInt:" + iIntValue + "   index:" + i16, null);
        return iIntValue;
    }

    public final String g(ArrayList arrayList, int i16) {
        String str = "";
        if (!(arrayList == null || arrayList.isEmpty()) && i16 >= 0 && i16 < arrayList.size()) {
            try {
                Object obj = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                str = (String) obj;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.scanner.QBarOfImageFileResultEventDataParser", e16, "", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.QBarOfImageFileResultEventDataParser", "getValueString:" + str + "   index:" + i16, null);
        return str;
    }
}
