package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class a0 extends com.tencent.mm.ui.chatting.adapter.f0 {

    /* renamed from: j */
    public int f189855j;

    /* renamed from: k */
    public String f189856k;

    public a0(c0 c0Var, long j16, int i16, String str, long j17, String str2, String str3, String str4, String str5) {
        super(j16, i16, str, j17, str2, str3, str4, str5);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public int a() {
        return 6;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public boolean d(String str) {
        if (str != null) {
            return super.d(str.toLowerCase());
        }
        return false;
    }
}
