package s65;

import android.view.View;
import com.tencent.mm.view.StretchFrameLayout;

/* loaded from: classes6.dex */
public final class u5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StretchFrameLayout f352650d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(StretchFrameLayout stretchFrameLayout) {
        super(1);
        this.f352650d = stretchFrameLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f352650d.mStretchIds.contains(Integer.valueOf(it.getId())));
    }
}
