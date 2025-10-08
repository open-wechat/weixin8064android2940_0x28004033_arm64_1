package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class b3 extends com.tencent.mm.ui.chatting.adapter.f0 {

    /* renamed from: j */
    public String f189870j;

    /* renamed from: k */
    public String f189871k;

    /* renamed from: l */
    public String f189872l;

    /* renamed from: m */
    public c3 f189873m;

    public b3(e3 e3Var, long j16, int i16, String str, long j17, String str2, String str3, String str4, String str5, c3 c3Var) {
        super(j16, i16, str, j17, str2, str3, str4, str5);
        this.f189873m = c3Var;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public boolean d(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (b(lowerCase)) {
            if (!x8.K0(this.f189871k) && this.f189871k.toLowerCase().contains(lowerCase)) {
                return true;
            }
        } else if (!x8.K0(this.f189871k) && c(lowerCase, this.f189871k.toLowerCase())) {
            return true;
        }
        return super.d(lowerCase);
    }
}
