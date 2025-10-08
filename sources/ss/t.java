package ss;

import bv4.n0;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import mh3.z;
import oh3.g2;
import p53.t0;

/* loaded from: classes7.dex */
public final class t extends h {
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0216 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0217 A[PHI: r2
  0x0217: PHI (r2v40 java.lang.Object) = (r2v32 java.lang.Object), (r2v1 java.lang.Object) binds: [B:63:0x0214, B:12:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // ss.h, qs.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(qs.j r23, kotlin.coroutines.Continuation r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.t.a(qs.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ss.h, qs.f
    public Object b(qs.j params, Continuation continuation) throws IOException {
        kotlin.jvm.internal.o.g(params, "params");
        g73.d dVar = params.f339435d;
        if (dVar != null) {
            String strL = l(dVar);
            bv4.m mVarC = n0.c(t0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            h.g(this, t0.Gg((t0) mVarC, dVar, strL, false, 4, null), params.f339434c, params.f339433b, 0, 8, null);
        } else {
            g73.f fVar = params.f339436e;
            if (fVar != null) {
                int i16 = a80.k.f1541b0;
                int i17 = fVar.f236587d;
                long j16 = fVar.getLong(i17 + 0);
                long j17 = fVar.getLong(i17 + 1);
                String msgTalker = fVar.getString(i17 + 3);
                xn4.h dataItem = params.f339434c;
                kotlin.jvm.internal.o.g(dataItem, "dataItem");
                kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
                ((z) ((a80.k) n0.c(a80.k.class))).getClass();
                String strG = g2.G(dataItem.getString(dataItem.f329097d + 3), msgTalker, j16, j17, 1);
                kotlin.jvm.internal.o.f(strG, "getThumbPath(...)");
                f(strG, dataItem, params.f339433b, 1);
            }
        }
        return super.b(params, continuation);
    }

    @Override // ss.h
    public String m() {
        return "MicroMsg.AppMsg.ThumbOnlyRecordSendApi";
    }
}
