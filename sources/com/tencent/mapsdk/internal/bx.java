package com.tencent.mapsdk.internal;

import com.tencent.map.sdk.comps.offlinemap.OfflineCity;
import com.tencent.map.sdk.comps.offlinemap.OfflineNation;
import com.tencent.map.sdk.comps.offlinemap.OfflineProvince;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;

/* loaded from: classes11.dex */
public class bx extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
    public String f30490a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "pinyin")
    public String f30491b;

    /* renamed from: c, reason: collision with root package name */
    @Json(name = "cityList")
    public List<bx> f30492c;

    public final OfflineCity a(OfflineProvince offlineProvince) {
        OfflineCity offlineCity = new OfflineCity();
        offlineCity.setName(this.f30490a);
        offlineCity.setPinyin(this.f30491b);
        offlineCity.setProvince(offlineProvince);
        return offlineCity;
    }

    private OfflineProvince a(List<OfflineCity> list) {
        OfflineProvince offlineProvince = new OfflineProvince();
        offlineProvince.setName(this.f30490a);
        offlineProvince.setPinyin(this.f30491b);
        offlineProvince.setCities(list);
        return offlineProvince;
    }

    private OfflineNation a() {
        OfflineNation offlineNation = new OfflineNation();
        offlineNation.setName(this.f30490a);
        offlineNation.setPinyin(this.f30491b);
        return offlineNation;
    }
}
