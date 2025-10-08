package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class i8 {

    /* renamed from: a, reason: collision with root package name */
    public String f154542a;

    /* renamed from: b, reason: collision with root package name */
    public String f154543b;

    /* renamed from: c, reason: collision with root package name */
    public int f154544c;

    /* renamed from: d, reason: collision with root package name */
    public q84 f154545d;

    /* renamed from: e, reason: collision with root package name */
    public int f154546e;

    /* renamed from: f, reason: collision with root package name */
    public String f154547f;

    /* renamed from: g, reason: collision with root package name */
    public int f154548g;

    /* renamed from: h, reason: collision with root package name */
    public int f154549h;

    /* renamed from: i, reason: collision with root package name */
    public int f154550i;

    /* renamed from: j, reason: collision with root package name */
    public int f154551j;

    /* renamed from: k, reason: collision with root package name */
    public int f154552k;

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.model.VideoTask");
        String str = "cdnMediaId " + this.f154543b + " isPlayMode " + this.f154544c + " createTime " + this.f154546e + " snsLocalId " + this.f154547f + " postName " + this.f154542a + " url " + this.f154545d.f408102g + " videoFlag " + this.f154545d.U + " progress " + this.f154549h + " totalLength " + this.f154550i + " moovOffset " + this.f154551j + " moovLength " + this.f154552k;
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.model.VideoTask");
        return str;
    }
}
