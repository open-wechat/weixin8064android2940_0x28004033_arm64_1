package com.tencent.mm.ui;

import android.os.Looper;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: g */
    public static final /* synthetic */ int f195810g = 0;

    /* renamed from: a */
    public long f195811a;

    /* renamed from: b */
    public long f195812b;

    /* renamed from: c */
    public boolean f195813c;

    /* renamed from: d */
    public final int f195814d;

    /* renamed from: e */
    public final int f195815e;

    /* renamed from: f */
    public final /* synthetic */ k3 f195816f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(k3 k3Var, Looper looper) {
        super(looper);
        this.f195816f = k3Var;
        this.f195814d = hashCode() | 1910;
        this.f195815e = hashCode() | 1914;
        k3Var.f195855c = new ArrayList(32);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0056  */
    @Override // com.tencent.mm.sdk.platformtools.q3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleMessage(android.os.Message r14) {
        /*
            r13 = this;
            int r0 = r14.what
            int r1 = r13.f195815e
            com.tencent.mm.ui.k3 r2 = r13.f195816f
            int r3 = r13.f195814d
            if (r0 != r1) goto L5c
            r13.removeMessages(r3)
            long r0 = java.lang.System.currentTimeMillis()
            r4 = 1
            r13.f195813c = r4
            java.lang.Object r14 = r14.obj
            boolean r4 = r14 instanceof java.lang.Boolean
            if (r4 == 0) goto L22
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            r13.f195813c = r14
        L22:
            long r4 = r13.f195812b
            long r6 = r0 - r4
            com.tencent.mm.ui.l3 r14 = r2.f195857e
            int r8 = r14.f195899m
            long r9 = (long) r8
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 > 0) goto L56
            long r4 = r0 - r4
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L56
            long r4 = r13.f195811a
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 == 0) goto L46
            long r9 = r0 - r4
            int r14 = r14.f195900n
            long r11 = (long) r14
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r14 > 0) goto L56
        L46:
            long r4 = r0 - r4
            int r14 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r14 < 0) goto L56
            boolean r14 = r13.f195813c
            if (r14 != 0) goto L51
            goto L56
        L51:
            long r4 = (long) r8
            r13.sendEmptyMessageDelayed(r3, r4)
            goto L59
        L56:
            com.tencent.mm.ui.k3.a(r2)
        L59:
            r13.f195812b = r0
            goto L61
        L5c:
            if (r0 != r3) goto L61
            com.tencent.mm.ui.k3.a(r2)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.j3.handleMessage(android.os.Message):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(k3 k3Var, String str) {
        super(str);
        this.f195816f = k3Var;
        this.f195814d = hashCode() | 1910;
        this.f195815e = hashCode() | 1914;
        k3Var.f195855c = new ArrayList(32);
    }
}
