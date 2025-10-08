package gh;

import com.tencent.matrix.hook.junwind.PthreadHackJni;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oh5.l;
import oh5.o;

/* loaded from: classes8.dex */
public abstract class e {
    public static final h a() {
        PthreadHackJni.f34067c.a();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Thread thread = new Thread(new g(atomicInteger, atomicBoolean, "Matrix.PthreadHackJni.test.affinity"), "Matrix.PthreadHackJni.test.affinity");
        thread.start();
        o oVar = new o(atomicInteger, atomicBoolean, thread);
        AtomicInteger atomicInteger2 = (AtomicInteger) oVar.f319915d;
        AtomicBoolean atomicBoolean2 = (AtomicBoolean) oVar.f319916e;
        while (atomicInteger2.get() == 0) {
        }
        try {
            PthreadHackJni.e(true);
            int i16 = atomicInteger2.get();
            boolean[] zArrF = c.f();
            if (!c.a(zArrF)) {
                zArrF = c.d();
            }
            String subReason = "";
            String subReason2 = "null";
            if (zArrF != null && c.a(zArrF)) {
                boolean[] zArrB = PthreadHackJni.b(i16);
                if (zArrB != null && zArrB.length == zArrF.length) {
                    Integer numValueOf = Integer.valueOf(PthreadHackJni.f(i16, zArrF));
                    if (!(numValueOf.intValue() != 0)) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        String subReason3 = String.valueOf(numValueOf.intValue());
                        kotlin.jvm.internal.o.g(subReason3, "subReason");
                        return new h(-3, "SetEffFail", subReason3);
                    }
                    boolean[] zArrB2 = PthreadHackJni.b(i16);
                    if (zArrB2 != null && Arrays.equals(zArrF, zArrB2)) {
                        Integer numValueOf2 = Integer.valueOf(PthreadHackJni.f(i16, zArrB));
                        if (!(numValueOf2.intValue() != 0)) {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            String subReason4 = String.valueOf(numValueOf2.intValue());
                            kotlin.jvm.internal.o.g(subReason4, "subReason");
                            return new h(-5, "RevertFail", subReason4);
                        }
                        boolean[] zArrB3 = PthreadHackJni.b(i16);
                        if (zArrB3 != null && Arrays.equals(zArrB, zArrB3)) {
                            String reason = (6 & 2) != 0 ? "" : null;
                            if ((6 & 4) == 0) {
                                subReason = null;
                            }
                            kotlin.jvm.internal.o.g(reason, "reason");
                            kotlin.jvm.internal.o.g(subReason, "subReason");
                            return new h(0, reason, subReason);
                        }
                        if (zArrB3 != null) {
                            subReason2 = "Mismatch:" + c.b(zArrB) + '|' + c.b(zArrB3);
                        }
                        kotlin.jvm.internal.o.g(subReason2, "subReason");
                        return new h(-6, "RevertFailCheck", subReason2);
                    }
                    if (zArrB2 != null) {
                        subReason2 = "Mismatch:" + c.b(zArrF) + '|' + c.b(zArrB2);
                    }
                    kotlin.jvm.internal.o.g(subReason2, "subReason");
                    return new h(-4, "SetEffFailCheck", subReason2);
                }
                if (zArrB != null) {
                    subReason2 = "MismatchNum:" + zArrF.length + '|' + zArrB.length;
                }
                kotlin.jvm.internal.o.g(subReason2, "subReason");
                return new h(-2, "GetOldFail", subReason2);
            }
            if (zArrF == null) {
                subReason = "null";
            } else if (!c.a(zArrF)) {
                subReason = "invalid";
            }
            return new h(-1, "GetEffFail", subReason);
        } finally {
            PthreadHackJni.e(false);
            atomicBoolean2.set(true);
        }
    }

    public static final h b() {
        h hVar;
        h hVar2;
        PthreadHackJni.f34067c.a();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        new Thread(new g(atomicInteger, atomicBoolean, "Matrix.PthreadHackJni.test.tidPriority"), "Matrix.PthreadHackJni.test.tidPriority").start();
        while (atomicInteger.get() == 0) {
        }
        try {
            PthreadHackJni.e(true);
            int i16 = atomicInteger.get();
            l lVarC = PthreadHackJni.c(i16);
            int iIntValue = ((Number) lVarC.f319907d).intValue();
            int iIntValue2 = ((Number) lVarC.f319908e).intValue();
            if (iIntValue < 0 || iIntValue2 < 0) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(iIntValue);
                sb6.append(':');
                sb6.append(iIntValue2);
                String subReason = sb6.toString();
                kotlin.jvm.internal.o.g(subReason, "subReason");
                hVar = new h(-1, "GetOldFail", subReason);
            } else {
                PthreadHackJni pthreadHackJni = PthreadHackJni.f34067c;
                pthreadHackJni.a();
                Integer numValueOf = Integer.valueOf(PthreadHackJni.nativeSetTidSchedPolicy(i16, 5, 0));
                if (!(numValueOf.intValue() != 0)) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    String subReason2 = String.valueOf(numValueOf.intValue());
                    kotlin.jvm.internal.o.g(subReason2, "subReason");
                    hVar = new h(-2, "SetNewFail", subReason2);
                } else {
                    l lVarC2 = PthreadHackJni.c(i16);
                    int iIntValue3 = ((Number) lVarC2.f319907d).intValue();
                    int iIntValue4 = ((Number) lVarC2.f319908e).intValue();
                    if (iIntValue3 == 5 && iIntValue4 == 0) {
                        pthreadHackJni.a();
                        Integer numValueOf2 = Integer.valueOf(PthreadHackJni.nativeSetTidSchedPolicy(i16, iIntValue, iIntValue2));
                        Integer num = numValueOf2.intValue() != 0 ? numValueOf2 : null;
                        if (num == null) {
                            l lVarC3 = PthreadHackJni.c(i16);
                            int iIntValue5 = ((Number) lVarC3.f319907d).intValue();
                            int iIntValue6 = ((Number) lVarC3.f319908e).intValue();
                            if (iIntValue5 == iIntValue && iIntValue6 == iIntValue2) {
                                hVar2 = new h(0, "", "");
                            } else {
                                StringBuilder sb7 = new StringBuilder();
                                sb7.append(iIntValue);
                                sb7.append(':');
                                sb7.append(iIntValue2);
                                sb7.append('|');
                                sb7.append(iIntValue5);
                                sb7.append(':');
                                sb7.append(iIntValue6);
                                String subReason3 = sb7.toString();
                                kotlin.jvm.internal.o.g(subReason3, "subReason");
                                hVar2 = new h(-5, "RevertFailCheck", subReason3);
                            }
                            return hVar2;
                        }
                        String subReason4 = String.valueOf(num.intValue());
                        kotlin.jvm.internal.o.g(subReason4, "subReason");
                        hVar = new h(-4, "RevertFail", subReason4);
                    } else {
                        StringBuilder sb8 = new StringBuilder();
                        sb8.append(5);
                        sb8.append(':');
                        sb8.append(0);
                        sb8.append('|');
                        sb8.append(iIntValue3);
                        sb8.append(':');
                        sb8.append(iIntValue4);
                        String subReason5 = sb8.toString();
                        kotlin.jvm.internal.o.g(subReason5, "subReason");
                        hVar = new h(-3, "SetNewFailCheck", subReason5);
                    }
                }
            }
            return hVar;
        } finally {
            PthreadHackJni.e(false);
            atomicBoolean.set(true);
        }
    }
}
