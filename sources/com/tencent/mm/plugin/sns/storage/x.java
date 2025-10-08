package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public int f156426a;

    /* renamed from: b, reason: collision with root package name */
    public int f156427b;

    /* renamed from: c, reason: collision with root package name */
    public int f156428c;

    /* renamed from: d, reason: collision with root package name */
    public String f156429d;

    /* renamed from: e, reason: collision with root package name */
    public int f156430e;

    /* renamed from: f, reason: collision with root package name */
    public int f156431f;

    /* renamed from: g, reason: collision with root package name */
    public int f156432g;

    /* renamed from: h, reason: collision with root package name */
    public int f156433h;

    public static x a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$SnsAdLongPressGestureInfo");
        if (!map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$SnsAdLongPressGestureInfo");
            return null;
        }
        x xVar = new x();
        xVar.f156426a = x8.D1((String) map.get(str + ".pressStartTime"), 0);
        xVar.f156427b = x8.D1((String) map.get(str + ".pressEndTime"), 0);
        xVar.f156428c = x8.D1((String) map.get(str + ".pressDuration"), 0);
        String str2 = (String) map.get(str + ".spriteImageUrl");
        if (str2 == null) {
            str2 = "";
        }
        xVar.f156429d = str2;
        xVar.f156430e = x8.D1((String) map.get(str + ".spriteType"), 0);
        xVar.f156431f = x8.D1((String) map.get(str + ".spriteSizeType"), 0);
        xVar.f156432g = x8.D1((String) map.get(str + ".spriteDuration"), 0);
        int iD1 = x8.D1((String) map.get(str + ".minimumPressDuration"), 0);
        xVar.f156433h = iD1;
        if (xVar.f156432g == 0) {
            xVar.f156432g = 4000;
        }
        if (iD1 == 0) {
            xVar.f156433h = 500;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$SnsAdLongPressGestureInfo");
        return xVar;
    }
}
