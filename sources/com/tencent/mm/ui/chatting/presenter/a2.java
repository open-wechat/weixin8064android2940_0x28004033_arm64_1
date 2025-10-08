package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class a2 extends com.tencent.mm.ui.chatting.adapter.f0 {

    /* renamed from: j, reason: collision with root package name */
    public String f189858j;

    /* renamed from: k, reason: collision with root package name */
    public String f189859k;

    /* renamed from: l, reason: collision with root package name */
    public String f189860l;

    public a2(c2 c2Var, long j16, int i16, String str, long j17, String str2, String str3, String str4, String str5) {
        super(j16, i16, str, j17, str2, str3, str4, str5);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public int a() {
        return 3;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public boolean d(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (b(lowerCase)) {
            if (!x8.K0(this.f189859k) && this.f189859k.toLowerCase().contains(lowerCase)) {
                return true;
            }
        } else if (!x8.K0(this.f189859k) && c(lowerCase, this.f189859k.toLowerCase())) {
            return true;
        }
        return super.d(lowerCase);
    }
}
