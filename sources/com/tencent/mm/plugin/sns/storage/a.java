package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f156190a;

    /* renamed from: b, reason: collision with root package name */
    public String f156191b;

    /* renamed from: c, reason: collision with root package name */
    public String f156192c;

    /* renamed from: d, reason: collision with root package name */
    public String f156193d;

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.storage.ADInfo$AdActionExtAppJump");
        String str = "appId=" + this.f156190a + ", pkg=" + this.f156191b + ", appName=" + this.f156193d + ", pageUrl=" + this.f156192c;
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.storage.ADInfo$AdActionExtAppJump");
        return str;
    }
}
