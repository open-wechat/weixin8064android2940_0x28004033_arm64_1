package io2;

import android.text.Spannable;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import oh5.f0;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Spannable f271745d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Spannable spannable) {
        super(2);
        this.f271745d = spannable;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        this.f271745d.setSpan(new ForegroundColorSpan(a3.f181960a.getResources().getColor(R.color.f36137vo)), iIntValue, iIntValue2, 17);
        return f0.f319900a;
    }
}
