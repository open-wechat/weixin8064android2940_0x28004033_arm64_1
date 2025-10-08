package com.tencent.mm.plugin.sns.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public String f156365a;

    /* renamed from: b, reason: collision with root package name */
    public String f156366b;

    /* renamed from: c, reason: collision with root package name */
    public String f156367c;

    /* renamed from: d, reason: collision with root package name */
    public final List f156368d = new ArrayList();

    public void a(String str, Map map, String str2) {
        String str3;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdTurnInfo");
        boolean z16 = x8.f182599a;
        String str4 = (String) map.get(str2 + ".adxml.adTurnActionExtWeApp.appUserName");
        if (!TextUtils.isEmpty(str4)) {
            this.f156365a = str4;
            this.f156367c = (String) map.get(str2 + ".adxml.adTurnActionExtWeApp.appVersion");
            this.f156366b = (String) map.get(str2 + ".adxml.adTurnActionExtWeApp.relativePagePath");
        }
        String str5 = str2 + ".adxml.adTurnInfo.materialInfo";
        int i16 = 0;
        while (true) {
            if (i16 > 0) {
                str3 = str5 + i16;
            } else {
                str3 = str5;
            }
            if (map.get(str3 + ".displayType") == null) {
                break;
            }
            if (((String) map.get(str3 + ".displayType")).length() <= 0) {
                break;
            }
            w wVar = new w();
            boolean z17 = x8.f182599a;
            x8.C1((String) map.get(str3 + ".displayType"));
            ((ArrayList) this.f156368d).add(wVar);
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdTurnInfo");
    }
}
