package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f156227a;

    /* renamed from: b, reason: collision with root package name */
    public final String f156228b;

    /* renamed from: c, reason: collision with root package name */
    public final String f156229c;

    /* renamed from: d, reason: collision with root package name */
    public int f156230d;

    /* renamed from: e, reason: collision with root package name */
    public int f156231e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f156232f;

    /* renamed from: g, reason: collision with root package name */
    public long f156233g;

    /* renamed from: h, reason: collision with root package name */
    public long f156234h;

    public c(String str, String str2, String str3, int i16) {
        this.f156227a = "";
        this.f156228b = "";
        this.f156229c = "";
        this.f156230d = 0;
        this.f156232f = new LinkedList();
        this.f156233g = 0L;
        this.f156234h = 0L;
        this.f156227a = str;
        this.f156228b = str2;
        this.f156229c = str3;
        this.f156230d = i16;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.storage.ADInfo$AdUnlikeInfo$AdUnlikeReason");
        String str = "AdUnlikeReason{, reasonIdCount=" + this.f156231e + ", reasonIdList=" + this.f156232f + ", unlikeStartTime=" + this.f156233g + ", unlikeEndTime=" + this.f156234h + '}';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.storage.ADInfo$AdUnlikeInfo$AdUnlikeReason");
        return str;
    }

    public c() {
        this.f156227a = "";
        this.f156228b = "";
        this.f156229c = "";
        this.f156230d = 0;
        this.f156232f = new LinkedList();
        this.f156233g = 0L;
        this.f156234h = 0L;
    }
}
