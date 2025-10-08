package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public int f156355a;

    /* renamed from: b, reason: collision with root package name */
    public String f156356b;

    /* renamed from: c, reason: collision with root package name */
    public String f156357c;

    /* renamed from: d, reason: collision with root package name */
    public int f156358d = 30;

    /* renamed from: e, reason: collision with root package name */
    public int f156359e;

    /* renamed from: f, reason: collision with root package name */
    public int f156360f;

    /* renamed from: g, reason: collision with root package name */
    public String f156361g;

    /* renamed from: h, reason: collision with root package name */
    public String f156362h;

    public void a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdSphereCardInfo");
        this.f156355a = x8.D1((String) map.get(str + ".displayType"), 0);
        String str2 = (String) map.get(str + ".title");
        if (str2 == null) {
            str2 = "";
        }
        this.f156356b = str2;
        String str3 = (String) map.get(str + ".description");
        if (str3 == null) {
            str3 = "";
        }
        this.f156357c = str3;
        this.f156358d = x8.O((String) map.get(str + ".markMaxAlpha"), 30);
        this.f156359e = x8.D1((String) map.get(str + ".titlePosition"), 0);
        this.f156360f = x8.D1((String) map.get(str + ".gestureDelayTime"), 0);
        String str4 = (String) map.get(str + ".sphereThumbUrl");
        if (str4 == null) {
            str4 = "";
        }
        this.f156362h = str4;
        String str5 = (String) map.get(str + ".sphereImageUrl");
        this.f156361g = str5 != null ? str5 : "";
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdSphereCardInfo");
    }
}
