package com.tencent.mm.plugin.location.ui.impl;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class c implements o20.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f136088a;

    public c(a aVar) {
        this.f136088a = aVar;
    }

    @Override // o20.e
    public void onLocationAddr(Addr addr) {
        addr.toString();
        a aVar = this.f136088a;
        aVar.getClass();
        String strB = addr.b();
        LocationInfo locationInfo = aVar.f136062h;
        Resources resources = aVar.f136058d.getResources();
        aVar.getClass();
        locationInfo.f135920m = resources.getString(R.string.ggg);
        Object obj = addr.f66789w;
        if (obj != null && obj.equals(aVar.f136062h.f135914d)) {
            aVar.f136062h.f135918h = strB;
        } else if (!x8.K0(addr.f66773d)) {
            aVar.f136063i.f136129a.setVisibility(0);
        }
        Object obj2 = addr.f66789w;
        if (obj2 == null || !aVar.f136064m.containsKey(obj2)) {
            return;
        }
        b13.c cVar = (b13.c) aVar.f136064m.get(addr.f66789w);
        cVar.setText(cVar.getPreText() + strB);
    }
}
