package com.tencent.mapsdk.internal;

import android.net.Uri;
import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.processor.RequestProcessor;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.tencentmap.mapsdk.maps.model.LocationRegion;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class mj implements RequestProcessor {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<String, Map<String, String>> f31859a;

    public mj(HashMap<String, Map<String, String>> map) {
        this.f31859a = map;
    }

    @Override // com.tencent.map.tools.net.processor.RequestProcessor
    public final void onRequest(NetRequest netRequest) {
        Map<String, String> map;
        LocationRegion.RegionName regionName = netRequest.mRegionName;
        LogUtil.c(kx.A, "RegionHostProcessor Region:" + regionName + " HostList:" + this.f31859a);
        HashMap<String, Map<String, String>> map2 = this.f31859a;
        if (map2 == null || map2.isEmpty() || regionName == LocationRegion.RegionName.EARTH || (map = this.f31859a.get(regionName.name())) == null) {
            return;
        }
        Uri uri = Uri.parse(netRequest.url);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey().equals(uri.getHost())) {
                String string = uri.buildUpon().encodedAuthority(entry.getValue()).build().toString();
                LogUtil.c(kx.A, "RegionHostProcessor change host from Url " + netRequest.url + " to " + string);
                netRequest.setUrl(string);
            }
        }
    }
}
