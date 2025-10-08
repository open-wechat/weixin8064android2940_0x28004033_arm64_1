package com.tencent.mm.plugin.lite.jsapi.comms;

import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.vfs.r6;

/* loaded from: classes10.dex */
public class a implements dm.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f134994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f134995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f134996f;

    public a(long j16, String str, b bVar) {
        this.f134994d = j16;
        this.f134995e = str;
        this.f134996f = bVar;
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppDownloadVideo", "download video mediaId:%s, rawMediaId:%s", str, d.f135017a);
        if (d.f135017a.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppDownloadVideo", "download video cost time:%d", Long.valueOf(System.currentTimeMillis() - this.f134994d));
            String str2 = this.f134995e;
            if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppDownloadVideo", "download video[%s] success", str2);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppDownloadVideo", "download video[%s] fail, ret:%d", str2, Integer.valueOf(i16));
            }
            b bVar = this.f134996f;
            if (i16 == 0 && !TextUtils.isEmpty(d.f135018b)) {
                r6 r6Var = new r6(d.f135018b);
                if (r6Var.m()) {
                    com.tencent.mm.sdk.platformtools.m2.j("LiteAppDownloadVideo", "download file size:%d", Long.valueOf(r6Var.z()));
                    bVar.a(d.f135018b, 0, 0);
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppDownloadVideo", "download video[%s] fail", str2);
            if (bVar != null) {
                bVar.a(d.f135018b, 2, i16);
            }
        }
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
    }
}
