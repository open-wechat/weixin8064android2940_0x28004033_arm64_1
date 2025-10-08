package n74;

import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import oh5.f0;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309326d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(TingCommentFooter tingCommentFooter) {
        super(0);
        this.f309326d = tingCommentFooter;
    }

    @Override // di5.a
    public Object invoke() {
        TingCommentFooter tingCommentFooter = this.f309326d;
        tingCommentFooter.animate().setInterpolator(new DecelerateInterpolator()).setDuration(220L).setListener(new x(tingCommentFooter)).translationY(0.0f).start();
        return f0.f319900a;
    }
}
