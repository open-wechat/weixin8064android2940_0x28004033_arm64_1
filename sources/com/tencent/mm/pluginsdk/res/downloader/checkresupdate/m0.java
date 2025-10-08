package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import android.database.SQLException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.database.SQLiteException;
import java.util.LinkedList;
import java.util.List;
import wq4.iz;
import wq4.tf5;
import wq4.vf5;

/* loaded from: classes8.dex */
public abstract class m0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: f */
    public static final SparseArray f179323f = new SparseArray();

    /* renamed from: d */
    public volatile u0 f179324d;

    /* renamed from: e */
    public final List f179325e = new LinkedList();

    /* JADX WARN: Removed duplicated region for block: B:34:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public m0() {
        /*
            r6 = this;
            r6.<init>()
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r6.f179325e = r0
            int[] r0 = com.tencent.mm.pluginsdk.res.downloader.checkresupdate.c0.f179261c
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L3c
            r4 = r0[r3]
            android.util.SparseArray r5 = com.tencent.mm.pluginsdk.res.downloader.checkresupdate.m0.f179323f
            java.lang.Object r5 = r5.get(r4)
            sp4.a r5 = (sp4.a) r5
            if (r5 == 0) goto L2d
            r5 = 39
            if (r4 != r5) goto L29
            boolean r5 = com.tencent.mm.plugin.ipcall.k.a()
            if (r5 != 0) goto L29
            r5 = 1
            goto L2a
        L29:
            r5 = r2
        L2a:
            if (r5 == 0) goto L2d
            goto L39
        L2d:
            wq4.vf5 r5 = new wq4.vf5
            r5.<init>()
            r5.f412469d = r4
            java.util.List r4 = r6.f179325e
            r4.add(r5)
        L39:
            int r3 = r3 + 1
            goto Lf
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.checkresupdate.m0.<init>():void");
    }

    public abstract v0 K();

    public abstract String L();

    public abstract iz M(v0 v0Var);

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f179324d = u0Var;
        L();
        try {
            for (vf5 vf5Var : this.f179325e) {
                List<com.tencent.mm.pluginsdk.res.downloader.model.n0> listA = y.a(vf5Var.f412469d);
                StringBuilder sb6 = new StringBuilder("{ ");
                for (com.tencent.mm.pluginsdk.res.downloader.model.n0 n0Var : listA) {
                    int iO = x8.O(n0Var.field_fileVersion, -1);
                    if (iO >= 0) {
                        if (37 == n0Var.field_resType && TextUtils.isEmpty(p.c().b(n0Var.field_resType, n0Var.field_subType))) {
                            byte[] bArr = c0.f179259a;
                            p.c().d(n0Var.field_resType, n0Var.field_subType, x8.O(n0Var.field_fileVersion, -1), false);
                        } else {
                            if (96 == n0Var.field_resType && TextUtils.isEmpty(p.c().b(n0Var.field_resType, n0Var.field_subType))) {
                                p.c().d(n0Var.field_resType, n0Var.field_subType, x8.O(n0Var.field_fileVersion, -1), false);
                            }
                            if (38 == n0Var.field_resType && n0Var.field_needRetry && TextUtils.isEmpty(p.c().b(n0Var.field_resType, n0Var.field_subType))) {
                                m2.j(L(), "before doScene, res(%d.%d) needRetry and cachedFilePath isEmpty, skip add fileVersion into req", Integer.valueOf(n0Var.field_resType), Integer.valueOf(n0Var.field_subType));
                            } else if (83 == n0Var.field_resType && TextUtils.isEmpty(p.c().b(n0Var.field_resType, n0Var.field_subType))) {
                                p.c().d(n0Var.field_resType, n0Var.field_subType, x8.O(n0Var.field_fileVersion, -1), false);
                            } else {
                                tf5 tf5Var = new tf5();
                                tf5Var.f410732d = n0Var.field_subType;
                                tf5Var.f410733e = iO;
                                tf5Var.f410734f = n0Var.field_keyVersion;
                                tf5Var.f410735g = n0Var.field_EID;
                                vf5Var.f412470e.add(tf5Var);
                                sb6.append(n0Var.field_subType);
                                sb6.append(";");
                                sb6.append(iO);
                                sb6.append(", ");
                            }
                        }
                    }
                }
                sb6.append(" }");
                m2.j(L(), "before doScene, add subtypeList(%s) in type(%d)", sb6.toString(), Integer.valueOf(vf5Var.f412469d));
            }
            return dispatch(sVar, K(), this);
        } catch (SQLException | SQLiteException e16) {
            m2.e(L(), "doScene get SQLException(%s), return -1", e16);
            return -1;
        }
    }

    @Override // com.tencent.mm.network.l0
    public final void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j(L(), "onGYNetEnd errType(%d), errCode(%d)", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            iz izVarM = M(v0Var);
            String strL = L();
            Object[] objArr = new Object[1];
            objArr[0] = x8.L0(izVarM.f401981d) ? "null" : String.valueOf(izVarM.f401981d.size());
            m2.j(strL, "response.Res.size() = %s", objArr);
            if (!x8.L0(izVarM.f401981d)) {
                ot4.d.b(new l0(this, izVarM.f401981d), "NetSceneCheckResUpdate-ResponseHandlingThread");
            }
        }
        this.f179324d.onSceneEnd(i17, i18, str, this);
    }
}
