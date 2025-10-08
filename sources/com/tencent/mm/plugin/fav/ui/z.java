package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.autogen.mmdata.rpt.FavAddQualityStruct;
import java.util.LinkedList;
import wq4.zk0;

/* loaded from: classes7.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final vz1.d2 f95956d;

    /* renamed from: e */
    public final FavAddQualityStruct f95957e;

    public z(vz1.d2 d2Var, FavAddQualityStruct favAddQualityStruct) {
        this.f95956d = d2Var;
        this.f95957e = favAddQualityStruct;
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0200  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.util.List r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.z.a(java.util.List):boolean");
    }

    @Override // java.lang.Runnable
    public void run() {
        vz1.d2 d2Var = this.f95956d;
        LinkedList linkedList = d2Var.field_favProto.f410838f;
        if (linkedList.size() > 0) {
            int size = linkedList.size();
            boolean z16 = false;
            if (d2Var.field_type == 18 && d2Var.field_sourceType == 6) {
                boolean z17 = false;
                for (int i16 = 0; i16 < size; i16++) {
                    zk0 zk0Var = (zk0) linkedList.get(i16);
                    if (!zk0Var.f416108s1 || !zk0Var.f416112u1) {
                        z17 = true;
                    }
                }
                z16 = z17;
            } else if (a(linkedList)) {
                z16 = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavAddService", "run addfavservice copyrunable info.field_type = %d, needCheckCdn=%s", Integer.valueOf(d2Var.field_type), Boolean.valueOf(z16));
            com.tencent.mm.sdk.platformtools.x3.h(new y(this, z16));
        }
    }
}
