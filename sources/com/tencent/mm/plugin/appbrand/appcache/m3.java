package com.tencent.mm.plugin.appbrand.appcache;

import android.text.TextUtils;
import java.util.Set;

/* loaded from: classes8.dex */
public class m3 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f71269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f71270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Set f71271f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Set f71272g;

    public m3(q3 q3Var, int i16, long j16, long j17, Set set, Set set2) {
        this.f71269d = i16;
        this.f71270e = j16;
        this.f71271f = set;
        this.f71272g = set2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        int i17;
        WxaCommonLibRecord wxaCommonLibRecord = (WxaCommonLibRecord) obj;
        if (TextUtils.isEmpty(wxaCommonLibRecord.f71019f) && (i17 = wxaCommonLibRecord.f71017d) < (i16 = this.f71269d)) {
            long j16 = this.f71270e;
            long j17 = wxaCommonLibRecord.f71023m;
            if (j16 - j17 > 86400) {
                boolean zContains = this.f71271f.contains(Integer.valueOf(i17));
                Set set = this.f71272g;
                boolean zContains2 = set != null ? set.contains(Integer.valueOf(i17)) : false;
                if (!zContains && !zContains2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processDownloadFailCommLibFiles, version=%d, createTime=%d, maxVersion=%d", Integer.valueOf(i17), Long.valueOf(j17), Integer.valueOf(i16));
                    return Boolean.TRUE;
                }
            }
        }
        return Boolean.FALSE;
    }
}
