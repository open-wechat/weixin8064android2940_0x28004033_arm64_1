package com.tencent.mm.plugin.finder.ui;

import android.text.Editable;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class w9 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Editable f122213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(Editable editable) {
        super(3);
        this.f122213d = editable;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String nickname = (String) obj3;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        this.f122213d.setSpan(new ForegroundColorSpan(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f36137vo)), iIntValue, iIntValue2, 17);
        return oh5.f0.f319900a;
    }
}
