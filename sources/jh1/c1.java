package jh1;

import java.util.List;

/* loaded from: classes7.dex */
public final class c1 extends f0 {

    /* renamed from: y */
    public static final /* synthetic */ int f279923y = 0;

    /* renamed from: w */
    public final List f279924w;

    /* renamed from: x */
    public final String f279925x;

    public /* synthetic */ c1(com.tencent.wechat.aff.affroam.g gVar, List list, int i16, kotlin.jvm.internal.i iVar) {
        this(gVar, (i16 & 2) != 0 ? ph5.p0.f327427d : list);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0014  */
    @Override // jh1.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f279951j
            monitor-enter(r0)
            com.tencent.wechat.aff.affroam.q0 r1 = r3.f279952k     // Catch: java.lang.Throwable -> L17
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PREPARING     // Catch: java.lang.Throwable -> L17
            if (r1 == r2) goto L14
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_RUNNING     // Catch: java.lang.Throwable -> L17
            if (r1 == r2) goto L14
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_IMPORTING     // Catch: java.lang.Throwable -> L17
            if (r1 != r2) goto L12
            goto L14
        L12:
            r1 = 0
            goto L15
        L14:
            r1 = 1
        L15:
            monitor-exit(r0)
            return r1
        L17:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jh1.c1.b():boolean");
    }

    @Override // jh1.f0
    public String n() {
        return this.f279925x;
    }

    @Override // jh1.f0
    public void s() {
        if (k()) {
            return;
        }
        this.f279957p = false;
        this.f279959r = this.f279942a;
        this.f279958q = new b1(this);
        i();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(com.tencent.wechat.aff.affroam.g pkgInfo, List restoreConvList) {
        super(pkgInfo, com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_RESTORE);
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(restoreConvList, "restoreConvList");
        this.f279924w = restoreConvList;
        this.f279925x = "MicroMsg.RoamRestoreTask";
    }
}
