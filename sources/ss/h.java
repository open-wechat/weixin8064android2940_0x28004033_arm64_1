package ss;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.w6;
import hs.b0;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import mh3.z;
import oh3.g2;
import wk5.n0;

/* loaded from: classes7.dex */
public abstract class h implements qs.f {

    /* renamed from: a */
    public static final a f358443a = new a(null);

    public static /* synthetic */ void e(h hVar, String str, xn4.h hVar2, g73.f fVar, int i16, int i17, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyData");
        }
        if ((i17 & 8) != 0) {
            i16 = 1;
        }
        hVar.d(str, hVar2, fVar, i16);
    }

    public static /* synthetic */ void g(h hVar, String str, xn4.h hVar2, g73.f fVar, int i16, int i17, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyThumbImg");
        }
        if ((i17 & 8) != 0) {
            i16 = 1;
        }
        hVar.f(str, hVar2, fVar, i16);
    }

    @Override // qs.f
    public Object a(qs.j jVar, Continuation continuation) {
        return new i73.q(0);
    }

    @Override // qs.f
    public Object b(qs.j jVar, Continuation continuation) {
        return new i73.n(0);
    }

    public final void c(xn4.h recordDataItem) {
        kotlin.jvm.internal.o.g(recordDataItem, "recordDataItem");
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 9, "");
        recordDataItem.set(i16 + 8, "");
        recordDataItem.set(i16 + 5, "");
        recordDataItem.set(i16 + 4, "");
        recordDataItem.i1("");
        recordDataItem.k1("");
        recordDataItem.m1("");
        recordDataItem.j1("");
        recordDataItem.set(i16 + 7, 0L);
        recordDataItem.set(i16 + 6, "");
        recordDataItem.d1("");
        recordDataItem.set(i16 + 11, 0L);
        recordDataItem.set(i16 + 10, "");
        recordDataItem.G0("");
    }

    public final void d(String str, xn4.h recordDataItem, g73.f simpleMsgInfo, int i16) throws IOException {
        kotlin.jvm.internal.o.g(recordDataItem, "recordDataItem");
        kotlin.jvm.internal.o.g(simpleMsgInfo, "simpleMsgInfo");
        if (n0.K(recordDataItem.getString(recordDataItem.f329097d + 3))) {
            throw new UnsupportedOperationException("dataId is blank, put in fillRecordDataItemAfterInsertDB");
        }
        int i17 = simpleMsgInfo.f236587d;
        long j16 = simpleMsgInfo.getLong(i17 + 0);
        long j17 = simpleMsgInfo.getLong(i17 + 1);
        String msgTalker = simpleMsgInfo.getString(i17 + 3);
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        String strNa = ((z) ((a80.k) bv4.n0.c(a80.k.class))).Na(recordDataItem, msgTalker, j16, j17, i16);
        if (!w6.k(str)) {
            m2.j(m(), "copyDataImg not exist from:" + str, null);
            return;
        }
        if (y1.g(str)) {
            int iCa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Ca(str, strNa, 1);
            if (iCa == 0) {
                m2.j(m(), "copyData success hevc to jpg from:" + str + " to:" + strNa, null);
            } else {
                m2.j(m(), "copyData fail hevc to jpg ret:" + iCa + " from:" + str + " to:" + strNa, null);
            }
        } else {
            long jD = w6.d(str, strNa, true);
            if (jD <= 0) {
                m2.j(m(), "copyData fail from:" + str + " to:" + strNa, null);
            } else {
                m2.j(m(), "copyData success length:" + jD + " from:" + str + " to:" + strNa, null);
            }
        }
        ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ca(strNa, 19, null, null);
        m();
    }

    public final void f(String str, xn4.h recordDataItem, g73.f simpleMsgInfo, int i16) throws IOException {
        kotlin.jvm.internal.o.g(recordDataItem, "recordDataItem");
        kotlin.jvm.internal.o.g(simpleMsgInfo, "simpleMsgInfo");
        int i17 = recordDataItem.f329097d + 3;
        if (n0.K(recordDataItem.getString(i17))) {
            throw new UnsupportedOperationException("dataId is blank, put in fillRecordDataItemAfterInsertDB");
        }
        int i18 = simpleMsgInfo.f236587d;
        long j16 = simpleMsgInfo.getLong(i18 + 0);
        long j17 = simpleMsgInfo.getLong(i18 + 1);
        String msgTalker = simpleMsgInfo.getString(i18 + 3);
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        ((z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
        String strG = g2.G(recordDataItem.getString(i17), msgTalker, j16, j17, i16);
        kotlin.jvm.internal.o.f(strG, "getThumbPath(...)");
        if (!w6.k(str)) {
            m2.j(m(), "copyThumbImg not exist from:" + str, null);
            return;
        }
        long jD = w6.d(str, strG, true);
        if (jD == 0) {
            m2.j(m(), "copyThumbImg fail from:" + str + " to:" + strG, null);
        } else {
            m2.j(m(), "copyThumbImg success length:" + jD + " from:" + str + " to:" + strG, null);
        }
        ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ca(strG, 19, null, null);
        m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0421  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(qs.j r23, int r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 1314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.h.h(qs.j, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(qs.j r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ss.c
            if (r0 == 0) goto L13
            r0 = r9
            ss.c r0 = (ss.c) r0
            int r1 = r0.f358414f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f358414f = r1
            goto L18
        L13:
            ss.c r0 = new ss.c
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f358412d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f358414f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r9)
            goto L74
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            i73.k r2 = r7.f339432a
            i73.c r2 = (i73.c) r2
            java.lang.String r2 = r2.j()
            r9.append(r2)
            java.lang.String r2 = "_down_data_"
            r9.append(r2)
            xn4.h r2 = r7.f339434c
            int r4 = r2.f329097d
            int r4 = r4 + 3
            java.lang.String r4 = r2.getString(r4)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            is.h r4 = new is.h
            gt.b r5 = gt.b.f255612e
            r4.<init>(r9, r5, r2, r8)
            g73.d r7 = r7.f339435d
            r4.f272264e = r7
            r4.f272265f = r3
            is.a r7 = is.f.f272253f
            is.f r7 = r7.a()
            r0.f358414f = r3
            java.lang.Object r9 = r7.I3(r4, r0)
            if (r9 != r1) goto L74
            return r1
        L74:
            is.i r9 = (is.i) r9
            is.g r7 = r9.f272268a
            is.g r8 = is.g.f272254d
            if (r7 != r8) goto L7d
            goto L7e
        L7d:
            r3 = 0
        L7e:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.h.i(qs.j, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(qs.j r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ss.d
            if (r0 == 0) goto L13
            r0 = r9
            ss.d r0 = (ss.d) r0
            int r1 = r0.f358417f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f358417f = r1
            goto L18
        L13:
            ss.d r0 = new ss.d
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f358415d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f358417f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r9)
            goto L75
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            i73.k r2 = r7.f339432a
            i73.c r2 = (i73.c) r2
            java.lang.String r2 = r2.j()
            r9.append(r2)
            java.lang.String r2 = "_down_thumb_"
            r9.append(r2)
            xn4.h r2 = r7.f339434c
            int r4 = r2.f329097d
            int r4 = r4 + 3
            java.lang.String r4 = r2.getString(r4)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            is.h r4 = new is.h
            gt.b r5 = gt.b.f255611d
            r4.<init>(r9, r5, r2, r8)
            g73.d r7 = r7.f339435d
            r4.f272264e = r7
            r7 = 4
            r4.f272265f = r7
            is.a r7 = is.f.f272253f
            is.f r7 = r7.a()
            r0.f358417f = r3
            java.lang.Object r9 = r7.I3(r4, r0)
            if (r9 != r1) goto L75
            return r1
        L75:
            is.i r9 = (is.i) r9
            is.g r7 = r9.f272268a
            is.g r8 = is.g.f272254d
            if (r7 != r8) goto L7e
            goto L7f
        L7e:
            r3 = 0
        L7f:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.h.j(qs.j, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String k(g73.f recordMsgInfo, xn4.h dataItem, int i16) {
        kotlin.jvm.internal.o.g(recordMsgInfo, "recordMsgInfo");
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(((gs.m) ((b0) bv4.n0.c(b0.class))).Ma().o());
        sb6.append('/');
        sb6.append(recordMsgInfo.getLong(recordMsgInfo.f236587d + 0));
        sb6.append('/');
        sb6.append(i16);
        sb6.append('_');
        byte[] bytes = dataItem.getString(dataItem.f329097d + 3).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        sb6.append("_t.jpg");
        return sb6.toString();
    }

    public final String l(g73.f simpleMsgInfo) {
        kotlin.jvm.internal.o.g(simpleMsgInfo, "simpleMsgInfo");
        return simpleMsgInfo instanceof g73.d ? ((g73.d) simpleMsgInfo).k() : "";
    }

    public String m() {
        return "MicroMsg.AppMsg.BaseRecordSendApi";
    }

    public final String n(g73.f recordMsgInfo, xn4.h dataItem, int i16) {
        kotlin.jvm.internal.o.g(recordMsgInfo, "recordMsgInfo");
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(((gs.m) ((b0) bv4.n0.c(b0.class))).Ma().o());
        sb6.append('/');
        sb6.append(recordMsgInfo.getLong(recordMsgInfo.f236587d + 0));
        sb6.append('/');
        sb6.append(i16);
        sb6.append('_');
        byte[] bytes = dataItem.getString(dataItem.f329097d + 3).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        sb6.append("_t.jpg");
        return sb6.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(qs.j r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 871
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.h.o(qs.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0349  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object p(qs.j r25, java.lang.String r26, int r27, boolean r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 861
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.h.p(qs.j, java.lang.String, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x036c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object q(qs.j r25, java.lang.String r26, boolean r27, kotlin.coroutines.Continuation r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.h.q(qs.j, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
