package com.tencent.mm.plugin.fav.ui;

import wq4.zk0;

/* loaded from: classes13.dex */
public class pb extends com.tencent.mm.sdk.event.n {
    public pb() {
        super(0);
    }

    public final String b(zk0 zk0Var) {
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(vz1.o1.U(zk0Var));
        if (r6Var.m()) {
            return r6Var.o();
        }
        if (zk0Var.G == null) {
            return "";
        }
        com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(vz1.o1.F() + rj.k.g(zk0Var.G.getBytes()));
        return r6Var2.m() ? r6Var2.o() : "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02ae  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r29) throws org.json.JSONException, java.security.NoSuchAlgorithmException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 2234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.pb.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}
