package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ICommLibReader f85437d;

    public b3(ICommLibReader iCommLibReader) {
        this.f85437d = iCommLibReader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f3.f85460f.remove(this.f85437d);
        s3 s3VarO = f3.f85458d.o();
        List listS0 = s3VarO != null ? s3VarO.S0(Integer.MAX_VALUE) : ph5.p0.f327427d;
        ArrayList arrayList = new ArrayList();
        Iterator it = listS0.iterator();
        while (true) {
            WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = null;
            if (!it.hasNext()) {
                break;
            }
            q3 q3Var = (q3) it.next();
            WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfoA = WxaPkgV8SnapshotInfo.f85413v.a(q3Var);
            if (wxaPkgV8SnapshotInfoA != null) {
                z7 z7VarA = z7.a(wxaPkgV8SnapshotInfoA.f85418f);
                String str = z7VarA.f199965f;
                if (str != null) {
                    String strK = e8.k(str, false, false);
                    if (!str.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                    wxaPkgV8SnapshotInfo = wxaPkgV8SnapshotInfoA;
                } else {
                    f3.f85458d.b(ph5.b0.c(q3Var), new a3(wxaPkgV8SnapshotInfoA));
                }
            }
            if (wxaPkgV8SnapshotInfo != null) {
                arrayList.add(wxaPkgV8SnapshotInfo);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "done#onCommLibUsingVersionUpdate, existSnapshotCount: " + arrayList.size(), null);
        k2.f85501a.getClass();
        if (k2.f85503c) {
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "done#onCommLibUsingVersionUpdate, existSnapshot: " + ((WxaPkgV8SnapshotInfo) it5.next()), null);
            }
        }
    }
}
