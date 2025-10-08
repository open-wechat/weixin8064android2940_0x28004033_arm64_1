package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.mv5;

/* loaded from: classes4.dex */
public class u1 implements gq4.a {

    /* renamed from: a */
    public final String f160675a;

    /* renamed from: b */
    public final String f160676b;

    /* renamed from: c */
    public final String f160677c;

    /* renamed from: d */
    public final String f160678d;

    /* renamed from: e */
    public final mv5 f160679e;

    /* renamed from: f */
    public Object f160680f;

    /* renamed from: g */
    public final View f160681g;

    /* renamed from: h */
    public final String f160682h;

    /* renamed from: i */
    public final int f160683i;

    /* renamed from: j */
    public final String f160684j;

    public u1(String str, String str2, mv5 mv5Var, String str3, String str4, View view, int i16, String str5, String str6) {
        this.f160675a = "";
        this.f160676b = "";
        this.f160677c = "";
        this.f160678d = "";
        this.f160683i = -1;
        this.f160675a = str;
        this.f160676b = str2;
        this.f160679e = mv5Var;
        this.f160678d = str3;
        this.f160677c = str4;
        this.f160681g = view;
        this.f160682h = str5;
        this.f160683i = i16;
        this.f160684j = str6;
    }

    @Override // gq4.a
    public String a() {
        SnsMethodCalculate.markStartTimeMs("getMsgId", "com.tencent.mm.plugin.sns.ui.CommentClickInfo");
        String str = String.format("%s_%s", this.f160684j, Integer.valueOf(this.f160679e.f405210m));
        SnsMethodCalculate.markEndTimeMs("getMsgId", "com.tencent.mm.plugin.sns.ui.CommentClickInfo");
        return str;
    }

    @Override // gq4.a
    public int b() {
        SnsMethodCalculate.markStartTimeMs("getA8KeySnsItemScene", "com.tencent.mm.plugin.sns.ui.CommentClickInfo");
        SnsMethodCalculate.markEndTimeMs("getA8KeySnsItemScene", "com.tencent.mm.plugin.sns.ui.CommentClickInfo");
        return 3;
    }

    public boolean c() {
        SnsMethodCalculate.markStartTimeMs("isTranslated", "com.tencent.mm.plugin.sns.ui.CommentClickInfo");
        StringBuilder sb6 = new StringBuilder();
        mv5 mv5Var = this.f160679e;
        int i16 = mv5Var.f405210m;
        sb6.append(i16 != 0 ? i16 : mv5Var.f405215r);
        sb6.append("");
        String strE = com.tencent.mm.plugin.sns.model.s6.e(this.f160676b, sb6.toString());
        int i17 = this.f160683i;
        int i18 = i17 != 1 ? i17 == 2 ? 4 : -1 : 2;
        com.tencent.mm.plugin.sns.model.r6 r6VarF = com.tencent.mm.plugin.sns.model.s6.f(strE);
        if (r6VarF == null || !r6VarF.f154889d || r6VarF.f154890e || (r6VarF.f154891f & i18) == 0) {
            SnsMethodCalculate.markEndTimeMs("isTranslated", "com.tencent.mm.plugin.sns.ui.CommentClickInfo");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("isTranslated", "com.tencent.mm.plugin.sns.ui.CommentClickInfo");
        return true;
    }

    @Override // gq4.a
    public String getUserName() {
        SnsMethodCalculate.markStartTimeMs("getUserName", "com.tencent.mm.plugin.sns.ui.CommentClickInfo");
        mv5 mv5Var = this.f160679e;
        if (mv5Var == null) {
            SnsMethodCalculate.markEndTimeMs("getUserName", "com.tencent.mm.plugin.sns.ui.CommentClickInfo");
            return null;
        }
        String str = mv5Var.f405204d;
        SnsMethodCalculate.markEndTimeMs("getUserName", "com.tencent.mm.plugin.sns.ui.CommentClickInfo");
        return str;
    }
}
