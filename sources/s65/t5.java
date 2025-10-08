package s65;

import android.view.View;
import com.tencent.mm.view.StretchFrameLayout;

/* loaded from: classes6.dex */
public final class t5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ StretchFrameLayout f352641d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(StretchFrameLayout stretchFrameLayout) {
        super(1);
        this.f352641d = stretchFrameLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f352641d.mStretchIds.contains(Integer.valueOf(it.getId())));
    }
}
