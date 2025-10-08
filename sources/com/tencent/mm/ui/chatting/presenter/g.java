package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class g extends com.tencent.mm.ui.chatting.adapter.f0 {

    /* renamed from: j */
    public final String f189904j;

    /* renamed from: k */
    public final rn0.q f189905k;

    /* renamed from: l */
    public final long f189906l;

    /* renamed from: m */
    public final String f189907m;

    /* renamed from: n */
    public final String f189908n;

    /* renamed from: o */
    public final String f189909o;

    public g(i iVar, long j16, int i16, String str, long j17, String str2, String str3, String str4, String str5, String str6, rn0.q qVar, long j18, String str7, String str8, String str9) {
        super(j16, i16, str, j17, str2, str3, str4, str5);
        this.f189904j = str6;
        this.f189905k = qVar;
        this.f189906l = j18;
        this.f189907m = str7;
        this.f189908n = str8;
        this.f189909o = str9;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public int a() {
        return 33;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public boolean d(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        boolean zB = b(lowerCase);
        String str2 = this.f189907m;
        if (zB) {
            if (!x8.K0(str2) && str2.toLowerCase().contains(lowerCase)) {
                return true;
            }
        } else if (!x8.K0(str2) && c(lowerCase, str2.toLowerCase())) {
            return true;
        }
        return super.d(lowerCase);
    }
}
