package com.tencent.mm.plugin.appbrand;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.List;
import qa1.a$$a;

/* loaded from: classes8.dex */
public final class e9 {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f73584a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public final SparseIntArray f73585b = new SparseIntArray();

    public e9(b9 b9Var) {
    }

    public final void a(int i16, List list) {
        SparseIntArray sparseIntArray = this.f73585b;
        if (sparseIntArray.size() <= 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceOnRuntimeReadyListenerMgr", "notify pending : %d", Integer.valueOf(i16));
        if (sparseIntArray.indexOfKey(i16) < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceOnRuntimeReadyListenerMgr", "not in pending notify", null);
            return;
        }
        sparseIntArray.delete(i16);
        for (int i17 = 0; i17 < list.size(); i17++) {
            ((a$$a) ((d9) list.get(i17))).f334047a.d();
        }
    }
}
