package com.tencent.mm.plugin.appbrand.app;

import android.os.Parcel;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/app/i8;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Parcel;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class i8 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Parcel parcel = (Parcel) obj;
        if (parcel != null) {
            try {
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                if (arrayListCreateStringArrayList != null) {
                    ((com.tencent.mm.plugin.appbrand.service.q4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.q4.class)).F6(arrayListCreateStringArrayList);
                }
            } catch (Exception unused) {
            }
        }
        if (rVar != null) {
            rVar.a(IPCVoid.f64407d);
        }
    }
}
