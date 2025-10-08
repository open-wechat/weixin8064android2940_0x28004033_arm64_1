package com.tencent.mm.plugin.base.stub;

import android.database.MatrixCursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public class z implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MatrixCursor f88404a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f88405b;

    public z(MatrixCursor matrixCursor, CountDownLatch countDownLatch) {
        this.f88404a = matrixCursor;
        this.f88405b = countDownLatch;
    }

    @Override // e65.f
    public void a(Object obj) {
        List<g91.e> list = (List) obj;
        if (list == null || list.isEmpty()) {
            m2.e("MicroMsg.WXBizLogic", "prefetchPkgDownloadInfos is null ", null);
        } else {
            for (g91.e eVar : list) {
                m2.j("MicroMsg.WXBizLogic", "fetchPkgInfo addRow %s", eVar);
                try {
                    this.f88404a.addRow(new Object[]{eVar.f236844i, eVar.f236843h, Long.valueOf(eVar.f236845m), x8.l(eVar.c())});
                } catch (IOException e16) {
                    m2.e("MicroMsg.WXBizLogic", "fetchPkgInfo metaToByteArray e=%s", e16);
                }
            }
        }
        this.f88405b.countDown();
    }
}
