package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class fm implements gq4.a {

    /* renamed from: a */
    public final String f158576a;

    /* renamed from: b */
    public final String f158577b;

    /* renamed from: c */
    public final boolean f158578c;

    /* renamed from: d */
    public final boolean f158579d;

    /* renamed from: e */
    public final int f158580e;

    /* renamed from: f */
    public String f158581f;

    /* renamed from: g */
    public boolean f158582g;

    /* renamed from: h */
    public String f158583h;

    public fm(String str, String str2, boolean z16, boolean z17, int i16) {
        this.f158578c = false;
        this.f158579d = false;
        this.f158576a = str;
        this.f158578c = z16;
        this.f158579d = z17;
        this.f158580e = i16;
        this.f158577b = str2;
    }

    @Override // gq4.a
    public String a() {
        SnsMethodCalculate.markStartTimeMs("getMsgId", "com.tencent.mm.plugin.sns.ui.SnsPostDescInfo");
        SnsMethodCalculate.markEndTimeMs("getMsgId", "com.tencent.mm.plugin.sns.ui.SnsPostDescInfo");
        return null;
    }

    @Override // gq4.a
    public int b() {
        SnsMethodCalculate.markStartTimeMs("getA8KeySnsItemScene", "com.tencent.mm.plugin.sns.ui.SnsPostDescInfo");
        SnsMethodCalculate.markEndTimeMs("getA8KeySnsItemScene", "com.tencent.mm.plugin.sns.ui.SnsPostDescInfo");
        return 1;
    }

    public boolean c() {
        SnsMethodCalculate.markStartTimeMs("isTranslatedPost", "com.tencent.mm.plugin.sns.ui.SnsPostDescInfo");
        int i16 = this.f158580e;
        int i17 = i16 != 1 ? i16 == 2 ? 4 : -1 : 2;
        com.tencent.mm.plugin.sns.model.r6 r6VarF = com.tencent.mm.plugin.sns.model.s6.f(this.f158576a);
        if (r6VarF == null || !r6VarF.f154889d || r6VarF.f154890e || (i17 & r6VarF.f154891f) == 0) {
            SnsMethodCalculate.markEndTimeMs("isTranslatedPost", "com.tencent.mm.plugin.sns.ui.SnsPostDescInfo");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("isTranslatedPost", "com.tencent.mm.plugin.sns.ui.SnsPostDescInfo");
        return true;
    }

    @Override // gq4.a
    public String getUserName() {
        SnsMethodCalculate.markStartTimeMs("getUserName", "com.tencent.mm.plugin.sns.ui.SnsPostDescInfo");
        String str = this.f158581f;
        SnsMethodCalculate.markEndTimeMs("getUserName", "com.tencent.mm.plugin.sns.ui.SnsPostDescInfo");
        return str;
    }
}
