package com.tencent.mapsdk.internal;

import com.tencent.map.sdk.comps.offlinemap.OfflineItem;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import java.io.File;

/* loaded from: classes11.dex */
public final class bz extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(ignore = true)
    public String f30513a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "md5")
    public String f30514b;

    /* renamed from: c, reason: collision with root package name */
    @Json(name = "pinyin")
    public String f30515c;

    /* renamed from: d, reason: collision with root package name */
    @Json(name = "size")
    public int f30516d;

    /* renamed from: e, reason: collision with root package name */
    @Json(name = "ver")
    public int f30517e;

    private boolean a(OfflineItem offlineItem) {
        return offlineItem.getPinyin().equals(this.f30515c);
    }

    private String b() {
        return this.f30515c + ".zip";
    }

    private String c() {
        return this.f30513a + File.separator + this.f30515c + this.f30517e + ".zip";
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("OfflineMapConfigCity{url='");
        stringBuffer.append(this.f30513a);
        stringBuffer.append("', md5='");
        stringBuffer.append(this.f30514b);
        stringBuffer.append("', pinyin='");
        stringBuffer.append(this.f30515c);
        stringBuffer.append("', size=");
        stringBuffer.append(this.f30516d);
        stringBuffer.append(", version=");
        stringBuffer.append(this.f30517e);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    private void b(mv mvVar) {
        if (mvVar != null) {
            mvVar.a(this.f30515c + "-md5", this.f30514b);
            mvVar.a(this.f30515c + "-version", this.f30517e);
        }
    }

    public final String a() {
        return this.f30515c + ".dat";
    }

    private boolean a(mv mvVar) {
        if (mvVar == null) {
            return false;
        }
        String strA = mvVar.a(this.f30515c + "-md5");
        if (this.f30517e == mvVar.b(this.f30515c + "-version", -1)) {
            return (strA == null || strA.equals(this.f30514b)) ? false : true;
        }
        return true;
    }
}
