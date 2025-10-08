package oh3;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public final class y0 extends ug0.g {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f319883f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f319883f = oh5.h.a(v0.f319852d);
    }

    public final boolean I3(c80.a aVar) {
        String strN3 = N3(aVar);
        xn4.h hVar = aVar.f20623a;
        boolean z16 = aVar.f20624b;
        if (z16 && w6.k(strN3) && w6.l(strN3) == hVar.getLong(hVar.f329097d + 7)) {
            aVar.f20632j = strN3;
            return true;
        }
        if (z16 || !w6.k(strN3) || w6.l(strN3) != hVar.getLong(hVar.f329097d + 11)) {
            return false;
        }
        aVar.f20632j = strN3;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x009a -> B:42:0x0226). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0181 -> B:37:0x0187). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object J3(java.util.List r19, java.lang.String r20, java.util.List r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.y0.J3(java.util.List, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void K3(bn4.b bVar, List list, List list2, int i16, r6 r6Var, c80.b bVar2, c80.a aVar) {
        xn4.w wVarK;
        LinkedList linkedListK;
        int i17 = 0;
        for (Object obj : list) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            xn4.h hVar = (xn4.h) obj;
            if (!x8.K0(hVar.getString(hVar.f329097d + 4))) {
                list2.add(new c80.a(hVar, true, false, i16, i17, r6Var, bVar, bVar2, aVar));
            } else if (!x8.K0(hVar.g0())) {
                list2.add(new c80.a(hVar, true, true, i16, i17, r6Var, bVar, bVar2, aVar));
            }
            int i19 = hVar.f329097d;
            if (!x8.K0(hVar.getString(i19 + 8))) {
                list2.add(new c80.a(hVar, false, false, i16, i17, r6Var, bVar, bVar2, aVar));
            } else if (!x8.K0(hVar.e0())) {
                list2.add(new c80.a(hVar, false, true, i16, i17, r6Var, bVar, bVar2, aVar));
            }
            if (hVar.getInteger(i19 + 2) == 17 || hVar.getInteger(i19 + 2) == 21) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordAttachUploadFSC", "need embedded check dataItem dataId:" + hVar.getString(i19 + 3) + " dataType:" + hVar.getInteger(i19 + 2), null);
                xn4.h0 h0VarL = hVar.L();
                if (h0VarL != null && (wVarK = h0VarL.k()) != null && (linkedListK = wVarK.k()) != null) {
                    K3(bVar, linkedListK, list2, i16 + 1, r6Var, bVar2, new c80.a(hVar, false, false, i16, i17, r6Var, bVar, bVar2, aVar));
                }
            }
            i17 = i18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0336  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0128 -> B:30:0x012b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object L3(java.util.List r19, java.util.List r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.y0.L3(java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object M3(c80.a r19, java.lang.String r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 753
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.y0.M3(c80.a, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String N3(c80.a aVar) {
        String strO = new r6(aVar.f20628f, O3(aVar, true)).o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    public final String O3(c80.a aVar, boolean z16) {
        String strValueOf = String.valueOf(aVar.f20627e);
        c80.a aVar2 = aVar;
        while (true) {
            Integer numValueOf = null;
            if ((aVar2 != null ? aVar2.f20631i : null) == null) {
                break;
            }
            StringBuilder sb6 = new StringBuilder();
            c80.a aVar3 = aVar2.f20631i;
            if (aVar3 != null) {
                numValueOf = Integer.valueOf(aVar3.f20627e);
            }
            sb6.append(numValueOf);
            sb6.append('_');
            sb6.append(strValueOf);
            strValueOf = sb6.toString();
            aVar2 = aVar2.f20631i;
        }
        StringBuilder sb7 = new StringBuilder();
        xn4.h hVar = aVar.f20623a;
        sb7.append(hVar.getString(hVar.f329097d + 3));
        sb7.append('_');
        sb7.append(aVar.f20624b ? "thumb" : "data");
        sb7.append('_');
        sb7.append(z16 ? "upload" : "download");
        sb7.append('_');
        sb7.append(strValueOf);
        return sb7.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P3(c80.b r11, kotlin.coroutines.Continuation r12) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.y0.P3(c80.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x086b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0957  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x09f7  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04bc  */
    /* JADX WARN: Type inference failed for: r1v74, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v79, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v88, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v30, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x05f5 -> B:20:0x00e0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x084c -> B:158:0x0860). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Q3(c80.b r51, kotlin.coroutines.Continuation r52) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 2575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.y0.Q3(c80.b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
