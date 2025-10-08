package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class r2 extends com.tencent.mm.ui.chatting.adapter.f0 {

    /* renamed from: j */
    public q2 f189991j;

    /* renamed from: k */
    public String f189992k;

    /* renamed from: l */
    public String f189993l;

    /* renamed from: m */
    public final /* synthetic */ t2 f189994m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(t2 t2Var, long j16, int i16, String str, long j17, String str2, String str3, String str4, String str5) {
        super(j16, i16, str, j17, str2, str3, str4, str5);
        this.f189994m = t2Var;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.f0
    public boolean d(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (b(lowerCase)) {
            if (!x8.K0(this.f189993l) && !this.f189993l.toLowerCase().equalsIgnoreCase(this.f189994m.f189995d.getString(R.string.me9)) && this.f189993l.toLowerCase().contains(lowerCase)) {
                return true;
            }
        } else if (!x8.K0(this.f189993l) && c(lowerCase, this.f189993l.toLowerCase())) {
            return true;
        }
        return super.d(lowerCase);
    }
}
