package hf1;

import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;
import com.tencent.mm.ui.widget.dialog.v1;
import oh5.f0;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f261094e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(BizCommentFooter bizCommentFooter, v1 v1Var) {
        super(1);
        this.f261093d = bizCommentFooter;
        this.f261094e = v1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        BizCommentFooter bizCommentFooter = this.f261093d;
        if (iIntValue != bizCommentFooter.getScene()) {
            BizCommentFooter.c(bizCommentFooter);
        }
        this.f261094e.o();
        return f0.f319900a;
    }
}
