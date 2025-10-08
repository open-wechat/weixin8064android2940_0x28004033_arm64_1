package com.tencent.mm.plugin.base.stub;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class i0 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Uri f88340h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f88341i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String[] f88342j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ WXCommProvider f88343k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(WXCommProvider wXCommProvider, long j16, Integer num, Uri uri, int i16, String[] strArr) {
        super(j16, num);
        this.f88343k = wXCommProvider;
        this.f88340h = uri;
        this.f88341i = i16;
        this.f88342j = strArr;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        this.f88340h.toString();
        int i16 = this.f88341i;
        if (i16 != 1) {
            m2.e("MicroMsg.WXCommProvider", "delete fail, invalid code = %d", Integer.valueOf(i16));
            return null;
        }
        int i17 = 0;
        for (String str : this.f88342j) {
            if (!x8.K0(str)) {
                WXCommProvider wXCommProvider = this.f88343k;
                if (wXCommProvider.f88254e.contains(str) && wXCommProvider.f88254e.edit().remove(str).commit()) {
                    i17++;
                }
            }
        }
        return Integer.valueOf(i17);
    }
}
