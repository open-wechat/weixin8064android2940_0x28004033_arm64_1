package com.tencent.mm.ipcinvoker.extension;

import android.os.Bundle;
import android.os.Parcel;
import com.tencent.mm.ipcinvoker.v0;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.IPCHost;
import java.util.Map;

/* loaded from: classes10.dex */
public class b implements a {
    @Override // com.tencent.mm.ipcinvoker.extension.a
    public boolean a(Object obj) {
        return obj instanceof we0.a;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public Object b(Parcel parcel) {
        String string = parcel.readString();
        Bundle bundle = parcel.readBundle();
        Map map = v0.f64408a;
        we0.a aVar = (we0.a) ze0.c.d(string, we0.a.class);
        if (aVar == null) {
            return null;
        }
        IPCHost iPCHost = (IPCHost) aVar;
        if (bundle != null) {
            iPCHost.f88813d = bundle.getStringArray("hosts");
        }
        return aVar;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public void c(Object obj, Parcel parcel) {
        we0.a aVar = (we0.a) obj;
        parcel.writeString(aVar.getClass().getName());
        Bundle bundle = new Bundle();
        bundle.putStringArray("hosts", ((IPCHost) aVar).f88813d);
        parcel.writeBundle(bundle);
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public String getName() {
        return b.class.getName();
    }
}
