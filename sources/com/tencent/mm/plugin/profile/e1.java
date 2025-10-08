package com.tencent.mm.plugin.profile;

import android.content.Intent;
import android.text.SpannableString;
import com.tencent.mm.storage.d3;

/* loaded from: classes.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f144602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f144603e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(Intent intent, d3 d3Var) {
        super(1);
        this.f144602d = intent;
        this.f144603e = d3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String phone = (String) obj;
        kotlin.jvm.internal.o.g(phone, "phone");
        d1 d1Var = new d1(this.f144602d, this.f144603e, phone);
        SpannableString spannableString = new SpannableString(phone);
        spannableString.setSpan(d1Var, 0, phone.length(), 17);
        return spannableString;
    }
}
