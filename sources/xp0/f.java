package xp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.FancyTextView;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FancyTextView f425781d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(FancyTextView fancyTextView) {
        super(0);
        this.f425781d = fancyTextView;
    }

    @Override // di5.a
    public Object invoke() {
        return new tp0.c(false, new e(this.f425781d));
    }
}
