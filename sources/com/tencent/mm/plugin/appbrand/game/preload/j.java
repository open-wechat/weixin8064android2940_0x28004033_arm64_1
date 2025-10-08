package com.tencent.mm.plugin.appbrand.game.preload;

import com.tencent.mm.autogen.mmdata.rpt.WeAppPreDownloadStruct;
import com.tencent.mm.sdk.platformtools.x8;
import fl.l;
import fl.m;

/* loaded from: classes8.dex */
public class j {

    /* renamed from: j, reason: collision with root package name */
    public static volatile j f73781j;

    /* renamed from: a, reason: collision with root package name */
    public String f73782a;

    /* renamed from: b, reason: collision with root package name */
    public int f73783b;

    /* renamed from: c, reason: collision with root package name */
    public int f73784c;

    /* renamed from: d, reason: collision with root package name */
    public int f73785d;

    /* renamed from: e, reason: collision with root package name */
    public String f73786e;

    /* renamed from: f, reason: collision with root package name */
    public int f73787f;

    /* renamed from: g, reason: collision with root package name */
    public int f73788g = -1;

    /* renamed from: h, reason: collision with root package name */
    public boolean f73789h = false;

    /* renamed from: i, reason: collision with root package name */
    public int f73790i;

    public static j a() {
        if (f73781j == null) {
            synchronized (j.class) {
                if (f73781j == null) {
                    f73781j = new j();
                }
            }
        }
        return f73781j;
    }

    public void b(int i16, int i17) {
        if (x8.K0(this.f73786e) || x8.K0(this.f73782a)) {
            return;
        }
        WeAppPreDownloadStruct weAppPreDownloadStruct = new WeAppPreDownloadStruct();
        weAppPreDownloadStruct.f59439d = weAppPreDownloadStruct.b("SessionId", this.f73786e, true);
        weAppPreDownloadStruct.f59440e = weAppPreDownloadStruct.b("AppId", this.f73782a, true);
        weAppPreDownloadStruct.f59441f = this.f73783b;
        int i18 = this.f73784c;
        m mVar = null;
        weAppPreDownloadStruct.f59442g = i18 != 1 ? i18 != 2 ? i18 != 3 ? null : l.test : l.debug : l.release;
        int i19 = this.f73785d;
        if (i19 != 0) {
            switch (i19) {
                case 1000:
                    mVar = m.normal;
                    break;
                case 1001:
                    mVar = m.plugin;
                    break;
                case 1002:
                    mVar = m.wxstore;
                    break;
                case 1003:
                    mVar = m.merchant;
                    break;
                case 1004:
                    mVar = m.wagame;
                    break;
                case 1005:
                    mVar = m.gift;
                    break;
            }
        } else {
            mVar = m.undefined;
        }
        weAppPreDownloadStruct.f59443h = mVar;
        weAppPreDownloadStruct.f59444i = this.f73787f;
        weAppPreDownloadStruct.f59445j = i16;
        weAppPreDownloadStruct.f59446k = i17;
        weAppPreDownloadStruct.f59447l = this.f73789h ? 1L : 0L;
        weAppPreDownloadStruct.f59448m = this.f73788g;
        weAppPreDownloadStruct.f59449n = this.f73790i;
        weAppPreDownloadStruct.k();
    }
}
