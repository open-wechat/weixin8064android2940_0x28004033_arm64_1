package com.tencent.mm.udr;

import android.os.Parcel;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/udr/n0;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Landroid/os/Parcel;", "<init>", "()V", "udr-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class n0 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString data = (IPCString) obj;
        kotlin.jvm.internal.o.g(data, "data");
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeTypedList(zv4.t.g().j(data.f64406d));
        } catch (Exception e16) {
            m2.e("UDRFeatureService", "GetResourceListTask, writeTypedList e = " + e16, null);
        }
        return parcelObtain;
    }
}
