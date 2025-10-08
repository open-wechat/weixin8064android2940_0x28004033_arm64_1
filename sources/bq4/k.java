package bq4;

import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class k implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ l f17425d;

    public k(l lVar) {
        this.f17425d = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        ArrayList<NetworkDeviceInfo> parcelableArrayList = bundle != null ? bundle.getParcelableArrayList("deviceList") : null;
        ArrayList arrayList = new ArrayList();
        if (parcelableArrayList != null) {
            for (NetworkDeviceInfo networkDeviceInfo : parcelableArrayList) {
                com.tencent.mm.pluginsdk.ui.otherway.u uVar = new com.tencent.mm.pluginsdk.ui.otherway.u();
                uVar.f180580f = networkDeviceInfo;
                arrayList.add(uVar);
            }
        }
        l lVar = this.f17425d;
        m2.j(lVar.f17426e, "get device open way count: " + arrayList.size(), null);
        new q3(Looper.getMainLooper()).post(new j(lVar, arrayList));
    }
}
