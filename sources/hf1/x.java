package hf1;

import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;
import oh5.f0;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(BizCommentFooter bizCommentFooter) {
        super(0);
        this.f261090d = bizCommentFooter;
    }

    @Override // di5.a
    public Object invoke() {
        BizCommentFooter bizCommentFooter = this.f261090d;
        bizCommentFooter.animate().setInterpolator(new DecelerateInterpolator()).setDuration(220L).setListener(new w(bizCommentFooter)).translationY(0.0f).start();
        return f0.f319900a;
    }
}
