package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f154576a;

    /* renamed from: b, reason: collision with root package name */
    public int f154577b;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f154581f = new byte[0];

    /* renamed from: c, reason: collision with root package name */
    public long f154578c = -1;

    /* renamed from: d, reason: collision with root package name */
    public boolean f154579d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f154580e = false;

    public k0(String str, int i16) {
        this.f154576a = str;
        this.f154577b = i16;
    }

    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("setStartTime", "com.tencent.mm.plugin.sns.model.DownloadManager$SingleImgDownloadByFeedReporter");
        if (!this.f154579d) {
            synchronized (this.f154581f) {
                try {
                    if (!this.f154579d) {
                        this.f154579d = true;
                        this.f154578c = j16;
                    }
                } finally {
                    SnsMethodCalculate.markEndTimeMs("setStartTime", "com.tencent.mm.plugin.sns.model.DownloadManager$SingleImgDownloadByFeedReporter");
                }
            }
        }
    }
}
