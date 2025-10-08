package ir4;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.n3;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class l implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public static final l f272234d = new l();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        h65.j jVar;
        o.g(it, "it");
        int i16 = it.what;
        try {
            if (i16 == 1015) {
                Object obj = it.obj;
                jVar = obj instanceof h65.b ? (h65.b) obj : null;
                if (jVar != null) {
                    n nVar = n.f272236a;
                    Object objA = jVar.a(0);
                    o.f(objA, "$1(...)");
                    int iIntValue = ((Number) objA).intValue();
                    Object objA2 = jVar.a(1);
                    o.f(objA2, "$2(...)");
                    WeakReference weakReference = (WeakReference) objA2;
                    mr4.d dVarW = nVar.w(iIntValue);
                    if (dVarW != null) {
                        ((mr4.i) dVarW).f306428e = weakReference;
                    }
                }
            } else if (i16 != 1017) {
                switch (i16) {
                    case 1000:
                        Object obj2 = it.obj;
                        jVar = obj2 instanceof h65.f ? (h65.f) obj2 : null;
                        if (jVar != null) {
                            n nVar2 = n.f272236a;
                            Object objA3 = jVar.a(0);
                            o.f(objA3, "$1(...)");
                            long jLongValue = ((Number) objA3).longValue();
                            Object objA4 = jVar.a(1);
                            o.f(objA4, "$2(...)");
                            int iIntValue2 = ((Number) objA4).intValue();
                            Object objA5 = jVar.a(2);
                            o.f(objA5, "$3(...)");
                            String str = (String) objA5;
                            Object objA6 = jVar.a(3);
                            o.f(objA6, "$4(...)");
                            int iIntValue3 = ((Number) objA6).intValue();
                            Object objA7 = jVar.a(4);
                            o.f(objA7, "$5(...)");
                            boolean zBooleanValue = ((Boolean) objA7).booleanValue();
                            Object objA8 = jVar.a(5);
                            o.f(objA8, "$6(...)");
                            n.u(nVar2, jLongValue, iIntValue2, str, iIntValue3, zBooleanValue, ((Number) objA8).intValue());
                            break;
                        }
                        break;
                    case 1001:
                        Object obj3 = it.obj;
                        jVar = obj3 instanceof h65.f ? (h65.f) obj3 : null;
                        if (jVar != null) {
                            n nVar3 = n.f272236a;
                            Object objA9 = jVar.a(0);
                            o.f(objA9, "$1(...)");
                            long jLongValue2 = ((Number) objA9).longValue();
                            Object objA10 = jVar.a(1);
                            o.f(objA10, "$2(...)");
                            int iIntValue4 = ((Number) objA10).intValue();
                            Object objA11 = jVar.a(2);
                            o.f(objA11, "$3(...)");
                            String str2 = (String) objA11;
                            Object objA12 = jVar.a(3);
                            o.f(objA12, "$4(...)");
                            int iIntValue5 = ((Number) objA12).intValue();
                            Object objA13 = jVar.a(4);
                            o.f(objA13, "$5(...)");
                            boolean zBooleanValue2 = ((Boolean) objA13).booleanValue();
                            Object objA14 = jVar.a(5);
                            o.f(objA14, "$6(...)");
                            n.t(nVar3, jLongValue2, iIntValue4, str2, iIntValue5, zBooleanValue2, ((Number) objA14).intValue());
                            break;
                        }
                        break;
                    case 1002:
                        Object obj4 = it.obj;
                        jVar = obj4 instanceof h65.b ? (h65.b) obj4 : null;
                        if (jVar != null) {
                            n nVar4 = n.f272236a;
                            Object objA15 = jVar.a(0);
                            o.f(objA15, "$1(...)");
                            ((Number) objA15).longValue();
                            Object objA16 = jVar.a(1);
                            o.f(objA16, "$2(...)");
                            mr4.o oVar = mr4.o.f306446a;
                            mr4.o.f306452g.remove(Integer.valueOf(objA16.hashCode()));
                            break;
                        }
                        break;
                    case 1003:
                        Object obj5 = it.obj;
                        jVar = obj5 instanceof h65.d ? (h65.d) obj5 : null;
                        if (jVar != null) {
                            n nVar5 = n.f272236a;
                            Object objA17 = jVar.a(0);
                            o.f(objA17, "$1(...)");
                            long jLongValue3 = ((Number) objA17).longValue();
                            Object objA18 = jVar.a(1);
                            o.f(objA18, "$2(...)");
                            int iIntValue6 = ((Number) objA18).intValue();
                            Object objA19 = jVar.a(2);
                            o.f(objA19, "$3(...)");
                            String str3 = (String) objA19;
                            Object objA20 = jVar.a(3);
                            o.f(objA20, "$4(...)");
                            n.r(nVar5, jLongValue3, iIntValue6, str3, (Map) objA20);
                            break;
                        }
                        break;
                    case 1004:
                        Object obj6 = it.obj;
                        jVar = obj6 instanceof h65.e ? (h65.e) obj6 : null;
                        if (jVar != null) {
                            n nVar6 = n.f272236a;
                            Object objA21 = jVar.a(0);
                            o.f(objA21, "$1(...)");
                            long jLongValue4 = ((Number) objA21).longValue();
                            Object objA22 = jVar.a(1);
                            o.f(objA22, "$2(...)");
                            int iIntValue7 = ((Number) objA22).intValue();
                            Object objA23 = jVar.a(2);
                            o.f(objA23, "$3(...)");
                            String str4 = (String) objA23;
                            Object objA24 = jVar.a(3);
                            o.f(objA24, "$4(...)");
                            long jLongValue5 = ((Number) objA24).longValue();
                            Object objA25 = jVar.a(4);
                            o.f(objA25, "$5(...)");
                            n.s(nVar6, jLongValue4, iIntValue7, str4, jLongValue5, (Map) objA25);
                            break;
                        }
                        break;
                    case 1005:
                        Object obj7 = it.obj;
                        jVar = obj7 instanceof h65.d ? (h65.d) obj7 : null;
                        if (jVar != null) {
                            n nVar7 = n.f272236a;
                            Object objA26 = jVar.a(0);
                            o.f(objA26, "$1(...)");
                            long jLongValue6 = ((Number) objA26).longValue();
                            Object objA27 = jVar.a(1);
                            o.f(objA27, "$2(...)");
                            int iIntValue8 = ((Number) objA27).intValue();
                            Object objA28 = jVar.a(2);
                            o.f(objA28, "$3(...)");
                            String str5 = (String) objA28;
                            Object objA29 = jVar.a(3);
                            o.f(objA29, "$4(...)");
                            Map map = (Map) objA29;
                            mr4.d dVarW2 = nVar7.w(iIntValue8);
                            if (dVarW2 != null) {
                                dVarW2.a(jLongValue6, str5, map);
                                break;
                            }
                        }
                        break;
                    case 1006:
                        Object obj8 = it.obj;
                        jVar = obj8 instanceof h65.b ? (h65.b) obj8 : null;
                        if (jVar != null) {
                            n nVar8 = n.f272236a;
                            Object objA30 = jVar.a(0);
                            o.f(objA30, "$1(...)");
                            int iIntValue9 = ((Number) objA30).intValue();
                            Object objA31 = jVar.a(1);
                            o.f(objA31, "$2(...)");
                            n.q(nVar8, iIntValue9, (String) objA31);
                            break;
                        }
                        break;
                    case 1007:
                        Object obj9 = it.obj;
                        jVar = obj9 instanceof h65.c ? (h65.c) obj9 : null;
                        if (jVar != null) {
                            n nVar9 = n.f272236a;
                            Object objA32 = jVar.a(0);
                            o.f(objA32, "$1(...)");
                            Object objA33 = jVar.a(1);
                            o.f(objA33, "$2(...)");
                            long jLongValue7 = ((Number) objA33).longValue();
                            Object objA34 = jVar.a(2);
                            o.f(objA34, "$3(...)");
                            n.o(nVar9, (String) objA32, jLongValue7, ((Number) objA34).intValue());
                            break;
                        }
                        break;
                    case 1008:
                        Object obj10 = it.obj;
                        jVar = obj10 instanceof h65.c ? (h65.c) obj10 : null;
                        if (jVar != null) {
                            n nVar10 = n.f272236a;
                            Object objA35 = jVar.a(0);
                            o.f(objA35, "$1(...)");
                            Object objA36 = jVar.a(1);
                            o.f(objA36, "$2(...)");
                            long jLongValue8 = ((Number) objA36).longValue();
                            Object objA37 = jVar.a(2);
                            o.f(objA37, "$3(...)");
                            n.p(nVar10, (String) objA35, jLongValue8, ((Number) objA37).intValue());
                            break;
                        }
                        break;
                    case 1009:
                    case 1010:
                    case 1011:
                    case 1012:
                        Object obj11 = it.obj;
                        jVar = obj11 instanceof h65.e ? (h65.e) obj11 : null;
                        if (jVar != null) {
                            mr4.f fVar = mr4.f.f306422a;
                            Object objA38 = jVar.a(0);
                            o.f(objA38, "$1(...)");
                            boolean zBooleanValue3 = ((Boolean) objA38).booleanValue();
                            Object objA39 = jVar.a(1);
                            o.f(objA39, "$2(...)");
                            int iIntValue10 = ((Number) objA39).intValue();
                            Object objA40 = jVar.a(2);
                            o.f(objA40, "$3(...)");
                            int iIntValue11 = ((Number) objA40).intValue();
                            Object objA41 = jVar.a(3);
                            o.f(objA41, "$4(...)");
                            String str6 = (String) objA41;
                            Object objA42 = jVar.a(4);
                            o.f(objA42, "$5(...)");
                            fVar.c(zBooleanValue3, iIntValue10, iIntValue11, str6, ((Number) objA42).intValue());
                            break;
                        }
                        break;
                }
            } else {
                Object obj12 = it.obj;
                jVar = obj12 instanceof h65.c ? (h65.c) obj12 : null;
                if (jVar != null) {
                    n nVar11 = n.f272236a;
                    Object objA43 = jVar.a(0);
                    o.f(objA43, "$1(...)");
                    int iIntValue12 = ((Number) objA43).intValue();
                    Object objA44 = jVar.a(1);
                    o.f(objA44, "$2(...)");
                    boolean zBooleanValue4 = ((Boolean) objA44).booleanValue();
                    Object objA45 = jVar.a(2);
                    o.f(objA45, "$3(...)");
                    n.n(nVar11, iIntValue12, zBooleanValue4, ((Number) objA45).longValue());
                }
            }
        } catch (Exception unused) {
        }
        return true;
    }
}
