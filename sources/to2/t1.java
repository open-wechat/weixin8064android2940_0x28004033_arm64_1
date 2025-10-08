package to2;

import android.util.ArrayMap;
import dz0.w6;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.gr2;
import wq4.kr2;

/* loaded from: classes2.dex */
public class t1 extends d05.o0 {

    /* renamed from: e */
    public final ArrayMap f366381e = new ArrayMap();

    /* renamed from: f */
    public final ArrayMap f366382f = new ArrayMap();

    public int A3(String source, int i16, String username) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(username, "username");
        ArrayMap arrayMap = this.f366382f;
        Integer num = (Integer) arrayMap.get(username);
        if (num == null) {
            num = -1;
        }
        int iIntValue = num.intValue();
        if (iIntValue != -1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabStateCacheVM", source + " use cache tab index=" + iIntValue, null);
            return iIntValue;
        }
        if (i16 == 1) {
            int iB3 = B3(source, "FinderMessageEntryRight", username);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabStateCacheVM", source + " use extInfo index=" + iB3, null);
            if (iB3 != -1) {
                return iB3;
            }
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f366381e.get(username);
        Integer num2 = concurrentHashMap != null ? (Integer) concurrentHashMap.get(Integer.valueOf(i16)) : null;
        boolean z16 = false;
        int iIntValue2 = num2 == null ? 0 : num2.intValue();
        Integer[] numArr = {0, 0, 0};
        E3(i16, numArr, username);
        oh5.l lVarC3 = C3(numArr, true);
        arrayMap.put(username, Integer.valueOf(iIntValue2));
        if ((iIntValue2 >= 0 && iIntValue2 < 3 ? numArr : null) != null && numArr[iIntValue2].intValue() == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabStateCacheVM", source + " red dot index =" + iIntValue2, null);
            return iIntValue2;
        }
        if (((Number) lVarC3.f319907d).intValue() > 0) {
            Object obj = lVarC3.f319908e;
            arrayMap.put(username, obj);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabStateCacheVM", source + " use num red dot index=" + ((Number) obj).intValue(), null);
            return ((Number) obj).intValue();
        }
        oh5.l lVarC32 = C3(numArr, false);
        if (iIntValue2 >= 0 && iIntValue2 < 3) {
            z16 = true;
        }
        if ((z16 ? numArr : null) != null && numArr[iIntValue2].intValue() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabStateCacheVM", source + " red dot index =" + iIntValue2, null);
            return iIntValue2;
        }
        if (((Number) lVarC32.f319907d).intValue() > 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(source);
            sb6.append(" use normal red dot index=");
            Object obj2 = lVarC32.f319908e;
            sb6.append(((Number) obj2).intValue());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabStateCacheVM", sb6.toString(), null);
            arrayMap.put(username, obj2);
            return ((Number) obj2).intValue();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabStateCacheVM", source + " use name cache username=" + username + ",index=" + iIntValue2 + ",type:" + i16, null);
        return iIntValue2;
    }

    public int B3(String source, String path, String str) {
        gr2 gr2Var;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(path, "path");
        kr2 kr2VarB0 = ((w6) bv4.n0.c(w6.class)).ke().b0(path, str);
        int i16 = 1;
        if (!(kr2VarB0 != null && kr2VarB0.f403379n == 5)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(source);
            sb6.append(" [getEnterTabIndexBy] username=");
            sb6.append(str);
            sb6.append(",path=");
            sb6.append(path);
            sb6.append(", index=-1,show_ext_info_type:");
            sb6.append(kr2VarB0 != null ? Integer.valueOf(kr2VarB0.f403379n) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabStateCacheVM", sb6.toString(), null);
            return -1;
        }
        com.tencent.mm.protobuf.g gVar = kr2VarB0.f403380o;
        byte[] bArrG = gVar != null ? gVar.g() : null;
        if (bArrG != null) {
            gr2Var = new gr2();
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m311constructorimpl(gr2Var.parseFrom(bArrG));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
        } else {
            gr2Var = new gr2();
        }
        if (gr2Var.getInteger(0) == 1) {
            i16 = 0;
        } else if (gr2Var.getInteger(0) != 2) {
            i16 = gr2Var.getInteger(0) == 3 ? 2 : -1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabStateCacheVM", source + " [getEnterTabIndexBy] username=" + str + ",path=" + path + ", index=" + i16, null);
        this.f366382f.put(str, Integer.valueOf(i16));
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0019 A[PHI: r3
  0x0019: PHI (r3v4 int) = (r3v2 int), (r3v5 int) binds: [B:41:0x0022, B:35:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l C3(java.lang.Integer[] r10, boolean r11) {
        /*
            r9 = this;
            int r0 = r10.length
            r1 = 0
            r2 = -1
            r3 = r1
            r4 = r3
            r5 = r2
        L6:
            if (r1 >= r0) goto L29
            r6 = r10[r1]
            int r7 = r4 + 1
            int r6 = r6.intValue()
            if (r11 == 0) goto L1b
            r8 = 2
            if (r6 != r8) goto L1b
            int r3 = r3 + 1
            if (r5 != r2) goto L25
        L19:
            r5 = r4
            goto L25
        L1b:
            if (r11 != 0) goto L25
            r8 = 1
            if (r6 != r8) goto L25
            int r3 = r3 + 1
            if (r5 != r2) goto L25
            goto L19
        L25:
            int r1 = r1 + 1
            r4 = r7
            goto L6
        L29:
            oh5.l r10 = new oh5.l
            java.lang.Integer r11 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r10.<init>(r11, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: to2.t1.C3(java.lang.Integer[], boolean):oh5.l");
    }

    public final int D3(kr2 kr2Var) {
        if (kr2Var != null) {
            return (kr2Var.f403373e <= 0 || kr2Var.f403372d != 2) ? 1 : 2;
        }
        return 0;
    }

    public void E3(int i16, Integer[] redDotFlags, String username) {
        kotlin.jvm.internal.o.g(redDotFlags, "redDotFlags");
        kotlin.jvm.internal.o.g(username, "username");
        if (i16 == 1) {
            kr2 kr2VarB0 = ((w6) bv4.n0.c(w6.class)).ke().b0("NotificationCenterLike", username);
            kr2 kr2VarB02 = ((w6) bv4.n0.c(w6.class)).ke().b0("NotificationCenterComment", username);
            kr2 kr2VarB03 = ((w6) bv4.n0.c(w6.class)).ke().b0("NotificationCenterFollow", username);
            redDotFlags[0] = Integer.valueOf(D3(kr2VarB0));
            redDotFlags[1] = Integer.valueOf(D3(kr2VarB02));
            redDotFlags[2] = Integer.valueOf(D3(kr2VarB03));
            return;
        }
        kr2 kr2VarB04 = ((w6) bv4.n0.c(w6.class)).ke().b0("MemberNotificationCenterLike", username);
        kr2 kr2VarB05 = ((w6) bv4.n0.c(w6.class)).ke().b0("MemberNotificationCenterComment", username);
        kr2 kr2VarB06 = ((w6) bv4.n0.c(w6.class)).ke().b0("MemberNotificationCenterJoin", username);
        redDotFlags[0] = Integer.valueOf(D3(kr2VarB04));
        redDotFlags[1] = Integer.valueOf(D3(kr2VarB05));
        redDotFlags[2] = Integer.valueOf(D3(kr2VarB06));
    }

    public final void F3(int i16, int i17, String username) {
        kotlin.jvm.internal.o.g(username, "username");
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTagCacheVm", "username:" + username + " type=" + i16 + " tabIndex=" + i17 + ' ', null);
        ArrayMap arrayMap = this.f366381e;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) arrayMap.get(username);
        if (concurrentHashMap != null) {
            concurrentHashMap.put(Integer.valueOf(i16), Integer.valueOf(i17));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap2.put(Integer.valueOf(i16), Integer.valueOf(i17));
            arrayMap.put(username, concurrentHashMap2);
        }
        this.f366382f.put(username, -1);
    }
}
