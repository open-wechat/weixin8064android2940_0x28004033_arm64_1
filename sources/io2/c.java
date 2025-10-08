package io2;

import android.text.Spannable;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import oh5.f0;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Spannable f271711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Spannable spannable) {
        super(3);
        this.f271711d = spannable;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String nickname = (String) obj3;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        this.f271711d.setSpan(new ForegroundColorSpan(a3.f181960a.getResources().getColor(R.color.f35954qk)), iIntValue, iIntValue2, 17);
        return f0.f319900a;
    }
}
