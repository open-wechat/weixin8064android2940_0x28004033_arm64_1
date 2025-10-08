package com.tencent.mapsdk.internal;

import com.tencent.map.sdk.comps.offlinemap.OfflineItem;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import java.util.List;

/* loaded from: classes11.dex */
public class cb extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "domain1")
    public String f30549a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "dirNew")
    public String f30550b;

    /* renamed from: c, reason: collision with root package name */
    @Json(name = "domain")
    public String f30551c;

    /* renamed from: d, reason: collision with root package name */
    @Json(name = "fileversion")
    public int f30552d;

    /* renamed from: e, reason: collision with root package name */
    @Json(name = "updateData")
    public List<bz> f30553e;

    public final bz a(OfflineItem offlineItem) {
        List<bz> list = this.f30553e;
        if (list != null) {
            for (bz bzVar : list) {
                if (offlineItem.getPinyin().equals(bzVar.f30515c)) {
                    bzVar.f30513a = "https://" + this.f30551c + this.f30550b;
                    return bzVar;
                }
            }
        }
        return null;
    }
}
