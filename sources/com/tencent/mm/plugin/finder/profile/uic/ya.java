package com.tencent.mm.plugin.finder.profile.uic;

import android.text.SpannableString;

/* loaded from: classes.dex */
public final class ya extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpannableString f117513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f117514e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f117515f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f117516g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ lb f117517h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f117518i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(SpannableString spannableString, int i16, int i17, StringBuilder sb6, lb lbVar, b32.s1 s1Var) {
        super(3);
        this.f117513d = spannableString;
        this.f117514e = i16;
        this.f117515f = i17;
        this.f117516g = sb6;
        this.f117517h = lbVar;
        this.f117518i = s1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String nickname = (String) obj3;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        this.f117513d.setSpan(new com.tencent.mm.plugin.finder.view.rj(nickname, this.f117514e, this.f117515f, false, false, new xa(this.f117517h, this.f117518i), 16, null), iIntValue, iIntValue2, 17);
        this.f117516g.append(nickname.concat("|"));
        return oh5.f0.f319900a;
    }
}
