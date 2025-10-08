package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class q0 extends com.tencent.mm.ui.chatting.adapter.f0 {

    /* renamed from: j */
    public String f189975j;

    /* renamed from: k */
    public String f189976k;

    /* renamed from: l */
    public int f189977l;

    /* renamed from: m */
    public int f189978m;

    public q0(s0 s0Var, long j16, int i16, String str, long j17, String str2, String str3, String str4, String str5) {
        super(j16, i16, str, j17, str2, str3, str4, str5);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public boolean d(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (b(lowerCase)) {
            if (!x8.K0(this.f189975j) && this.f189975j.toLowerCase().contains(lowerCase)) {
                return true;
            }
        } else if (!x8.K0(this.f189975j) && c(lowerCase, this.f189975j.toLowerCase())) {
            return true;
        }
        return super.d(lowerCase);
    }
}
