package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class i2 extends com.tencent.mm.ui.chatting.adapter.f0 {

    /* renamed from: j */
    public int f189930j;

    /* renamed from: k */
    public String f189931k;

    /* renamed from: l */
    public int f189932l;

    public i2(k2 k2Var, long j16, int i16, String str, long j17, String str2, String str3, String str4, String str5) {
        super(j16, i16, str, j17, str2, str3, str4, str5);
        this.f189932l = 0;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public int a() {
        return this.f186765b;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public boolean d(String str) {
        if (str == null) {
            return false;
        }
        boolean zD = super.d(str);
        return !zD ? this.f186766c.contains(str) : zD;
    }

    public String toString() {
        return "PayMediaHistoryListItem{appId='null', desc='" + this.f189931k + "', timestamp=" + this.f186764a + ", type=" + this.f186765b + ", title='" + this.f186766c + "', msgId=" + this.f186767d + ", username='" + this.f186768e + "', nickname='" + this.f186769f + "', remarkName='" + this.f186770g + "', nameInRoom='" + this.f186771h + "'}";
    }
}
