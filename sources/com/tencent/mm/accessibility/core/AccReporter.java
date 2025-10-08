package com.tencent.mm.accessibility.core;

import android.content.ContentResolver;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.tencent.mm.accessibility.core.AccConstants;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.autogen.mmdata.rpt.RedScreenSoftwareUseStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import ie0.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.b1;
import ph5.d0;
import ph5.h0;
import ph5.n0;
import ph5.o1;
import ph5.r0;
import ql3.f;
import rg0.j1;
import sf1.i;
import tf1.j;
import tf1.k;
import tq4.jg;
import tq4.kg;
import tq4.rh;
import z55.b;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0014\u0010\n\u001a\u00020\u00042\n\u0010\t\u001a\u00020\u0007\"\u00020\bH\u0002J\u0014\u0010\u000b\u001a\u00020\u00042\n\u0010\t\u001a\u00020\u0007\"\u00020\bH\u0002J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002J\"\u0010\u0010\u001a\u00020\u00042\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f0\u000e0\fH\u0002J\u0006\u0010\u0011\u001a\u00020\u0004J\u0006\u0010\u0012\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0004J\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0014J\u0006\u0010\u0016\u001a\u00020\u0004R\u0014\u0010\u0017\u001a\u00020\u000f8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001a\u0010\u001b\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/accessibility/core/AccReporter;", "", "", "time", "Loh5/f0;", "saveReportTime", "getLastRepReportTime", "", "", "types", "addHasReportedType", "overwriteHasReportedType", "", "getHasReportedType", "Loh5/l;", "", "reportInternal", "initListener", "releaseListener", "reportAppTypeIfNeed", "", "getAccServiceTypeArray", "reportTouchExplorationEnable", "TAG", "Ljava/lang/String;", "Lz55/b;", "autoAuthCallback", "Lz55/b;", "<init>", "()V", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class AccReporter {
    public static final AccReporter INSTANCE = new AccReporter();
    public static final String TAG = "MicroMsg.Acc.AccReporter";
    private static b autoAuthCallback;

    private AccReporter() {
    }

    private final void addHasReportedType(int... iArr) {
        Set setU0 = n0.U0(getHasReportedType());
        o.g(iArr, "<this>");
        Integer[] numArr = new Integer[iArr.length];
        int length = iArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            numArr[i16] = Integer.valueOf(iArr[i16]);
        }
        h0.v(setU0, numArr);
        r4.G().putString(AccConstants.ReportMMKVKey.HasReportDataString, n0.e0(setU0, ";", null, null, 0, null, null, 62, null));
    }

    private final List<Integer> getHasReportedType() {
        String string = r4.G().getString(AccConstants.ReportMMKVKey.HasReportDataString, "");
        List listB0 = wk5.n0.b0(string == null ? "" : string, new String[]{";"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            Integer numG = wk5.h0.g((String) it.next());
            if (numG != null) {
                arrayList.add(numG);
            }
        }
        return arrayList;
    }

    private final long getLastRepReportTime() {
        return r4.G().getLong(AccConstants.ReportMMKVKey.LastReportTimeLong, 0L);
    }

    private final void overwriteHasReportedType(int... iArr) {
        Collection collectionA;
        r4 r4VarG = r4.G();
        o.g(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            if (length != 1) {
                collectionA = new LinkedHashSet(b1.c(iArr.length));
                for (int i16 : iArr) {
                    collectionA.add(Integer.valueOf(i16));
                }
            } else {
                collectionA = o1.a(Integer.valueOf(iArr[0]));
            }
        } else {
            collectionA = r0.f327433d;
        }
        r4VarG.putString(AccConstants.ReportMMKVKey.HasReportDataString, n0.e0(collectionA, ";", null, null, 0, null, null, 62, null));
    }

    private final void reportInternal(List<l> list) {
        for (l lVar : list) {
            m2.j(TAG, "reportInternal: " + lVar, null);
            RedScreenSoftwareUseStruct redScreenSoftwareUseStruct = new RedScreenSoftwareUseStruct();
            redScreenSoftwareUseStruct.f57020d = (long) ((Number) lVar.f319907d).intValue();
            redScreenSoftwareUseStruct.f57021e = redScreenSoftwareUseStruct.b("PackageName", (String) lVar.f319908e, true);
            redScreenSoftwareUseStruct.k();
        }
    }

    private final void saveReportTime(long j16) {
        r4.G().putLong(AccConstants.ReportMMKVKey.LastReportTimeLong, j16);
    }

    public final List<l> getAccServiceTypeArray() {
        ContentResolver contentResolver = a3.f181960a.getContentResolver();
        ArrayList arrayList = new ArrayList();
        arrayList.add("enabled_accessibility_services");
        arrayList.add(contentResolver);
        Object obj = new Object();
        Collections.reverse(arrayList);
        String str = (String) a.k(obj, arrayList.toArray(), "com/tencent/mm/accessibility/core/AccReporter", "getAccServiceTypeArray", "()Ljava/util/List;", "android/provider/Settings$Secure", "getString", "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        ArrayList arrayList2 = new ArrayList();
        if (str != null) {
            TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
            simpleStringSplitter.setString(str);
            while (simpleStringSplitter.hasNext()) {
                String next = simpleStringSplitter.next();
                o.f(next, "next(...)");
                m2.j(TAG, "getAccServiceTypeArray: ".concat(next), null);
                if (wk5.n0.y(next, AccConstants.ServiceName.TalkBack, false) && wk5.n0.y(next, AccConstants.ServicePackage.TalkBack, false)) {
                    arrayList2.add(new l(1, AccConstants.ServiceName.TalkBack));
                } else if (wk5.n0.y(next, AccConstants.ServiceName.ScreenReader, false) && wk5.n0.y(next, AccConstants.ServicePackage.ScreenReader, false)) {
                    arrayList2.add(new l(2, AccConstants.ServiceName.ScreenReader));
                } else if (wk5.n0.y(next, AccConstants.ServiceName.JieShuo, false) && wk5.n0.y(next, AccConstants.ServicePackage.JieShuo, false)) {
                    arrayList2.add(new l(4, AccConstants.ServiceName.JieShuo));
                } else if (wk5.n0.y(next, AccConstants.ServiceName.DianMing, false) && wk5.n0.y(next, AccConstants.ServicePackage.DianMing, false)) {
                    arrayList2.add(new l(3, AccConstants.ServiceName.DianMing));
                } else {
                    arrayList2.add(new l(0, next));
                }
            }
        }
        return arrayList2;
    }

    public final void initListener() {
        k kVar = (k) bv4.n0.c(k.class);
        autoAuthCallback = ((i) kVar).f355233d.x(new j() { // from class: com.tencent.mm.accessibility.core.AccReporter.initListener.1
            @Override // tf1.j
            public void onAuthResponse(jg req, kg resp, boolean z16) {
                o.g(req, "req");
                o.g(resp, "resp");
                AccReporter.INSTANCE.reportAppTypeIfNeed();
            }

            @Override // tf1.j
            public void onRegResponse(rh resp, String alias, int i16, String nick, String mobile, int i17) {
                o.g(resp, "resp");
                o.g(alias, "alias");
                o.g(nick, "nick");
                o.g(mobile, "mobile");
            }
        });
    }

    public final void releaseListener() {
        b bVar = autoAuthCallback;
        if (bVar != null) {
            bVar.dead();
        }
    }

    public final void reportAppTypeIfNeed() {
        if (j1.a() && AccUtil.INSTANCE.isAccessibilityEnabled()) {
            boolean z16 = !DateUtils.isToday(getLastRepReportTime());
            List<l> accServiceTypeArray = getAccServiceTypeArray();
            if (!accServiceTypeArray.isEmpty()) {
                if (z16) {
                    reportInternal(accServiceTypeArray);
                    ArrayList arrayList = new ArrayList(d0.q(accServiceTypeArray, 10));
                    Iterator<T> it = accServiceTypeArray.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((Number) ((l) it.next()).f319907d).intValue()));
                    }
                    int[] iArrP0 = n0.P0(arrayList);
                    overwriteHasReportedType(Arrays.copyOf(iArrP0, iArrP0.length));
                } else {
                    List<Integer> hasReportedType = getHasReportedType();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : accServiceTypeArray) {
                        if (!hasReportedType.contains(((l) obj).f319907d)) {
                            arrayList2.add(obj);
                        }
                    }
                    reportInternal(arrayList2);
                    ArrayList arrayList3 = new ArrayList(d0.q(accServiceTypeArray, 10));
                    Iterator<T> it5 = accServiceTypeArray.iterator();
                    while (it5.hasNext()) {
                        arrayList3.add(Integer.valueOf(((Number) ((l) it5.next()).f319907d).intValue()));
                    }
                    int[] iArrP02 = n0.P0(arrayList3);
                    addHasReportedType(Arrays.copyOf(iArrP02, iArrP02.length));
                }
                saveReportTime(System.currentTimeMillis());
            }
        }
    }

    public final void reportTouchExplorationEnable() {
        f.INSTANCE.idkeyStat(AccConstants.ReportKey.ID, 0L, 1L, false);
    }
}
