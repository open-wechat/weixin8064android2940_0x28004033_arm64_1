package nt2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.base.CustomViewPager;

/* loaded from: classes9.dex */
public class i extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f314623d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f314624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f314623d = oh5.h.a(new h(this));
        this.f314624e = oh5.h.a(new g(this));
    }

    public final int I3() {
        return ((Number) ((oh5.n) this.f314624e).getValue()).intValue();
    }

    public final CustomViewPager J3() {
        return (CustomViewPager) ((oh5.n) this.f314623d).getValue();
    }
}
