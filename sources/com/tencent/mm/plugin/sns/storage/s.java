package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public String f156383a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f156384b = "";

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f156385c = new ArrayList();

    public s(ADXml aDXml) {
    }

    public String a(int i16) {
        SnsMethodCalculate.markStartTimeMs("getDefaultTitle", "com.tencent.mm.plugin.sns.storage.ADXml$AdVoteInfo");
        if (i16 >= 0) {
            ArrayList arrayList = this.f156385c;
            if (i16 < arrayList.size()) {
                String str = ((t) arrayList.get(i16)).f156392a;
                SnsMethodCalculate.markEndTimeMs("getDefaultTitle", "com.tencent.mm.plugin.sns.storage.ADXml$AdVoteInfo");
                return str;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getDefaultTitle", "com.tencent.mm.plugin.sns.storage.ADXml$AdVoteInfo");
        return "";
    }

    public String b(int i16) {
        SnsMethodCalculate.markStartTimeMs("getSelectedTitle", "com.tencent.mm.plugin.sns.storage.ADXml$AdVoteInfo");
        if (i16 >= 0) {
            ArrayList arrayList = this.f156385c;
            if (i16 < arrayList.size()) {
                String str = ((t) arrayList.get(i16)).f156396e;
                SnsMethodCalculate.markEndTimeMs("getSelectedTitle", "com.tencent.mm.plugin.sns.storage.ADXml$AdVoteInfo");
                return str;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSelectedTitle", "com.tencent.mm.plugin.sns.storage.ADXml$AdVoteInfo");
        return "";
    }
}
