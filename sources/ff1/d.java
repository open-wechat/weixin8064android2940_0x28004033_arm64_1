package ff1;

import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.CommentInputRequest;
import di5.l;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CommentInputRequest f228643d;

    /* renamed from: e */
    public final /* synthetic */ c0 f228644e;

    /* renamed from: f */
    public final /* synthetic */ f f228645f;

    /* renamed from: g */
    public final /* synthetic */ boolean f228646g;

    /* renamed from: h */
    public final /* synthetic */ FinderCommentInfo f228647h;

    /* renamed from: i */
    public final /* synthetic */ l f228648i;

    public d(CommentInputRequest commentInputRequest, c0 c0Var, f fVar, boolean z16, FinderCommentInfo finderCommentInfo, l lVar) {
        this.f228643d = commentInputRequest;
        this.f228644e = c0Var;
        this.f228645f = fVar;
        this.f228646g = z16;
        this.f228647h = finderCommentInfo;
        this.f228648i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView replyBtn;
        InputMethodManager inputMethodManager;
        CommentInputRequest commentInputRequest = this.f228643d;
        Boolean show = commentInputRequest.getShow();
        Boolean bool = Boolean.TRUE;
        boolean zB = o.b(show, bool);
        c0 c0Var = this.f228644e;
        f fVar = this.f228645f;
        if ((zB && c0Var.f292771d && !fVar.f228658i) || this.f228646g) {
            f.a(fVar, commentInputRequest);
        }
        boolean z16 = fVar.f228658i;
        FinderCommentInfo finderCommentInfo = this.f228647h;
        if (z16) {
            f.c(fVar, finderCommentInfo, c0Var.f292771d);
        }
        fVar.h(commentInputRequest);
        if (o.b(commentInputRequest.getShow(), bool)) {
            f.c(fVar, finderCommentInfo, c0Var.f292771d);
            boolean z17 = c0Var.f292771d;
            fVar.getClass();
            m2.j("MicroMsg.BizCommentController", "showCommentInputView needInitCommentFooter: " + z17 + " showInputBar: " + fVar.f228658i, null);
            BizCommentFooter bizCommentFooter = fVar.f228653d;
            if (bizCommentFooter != null && z17 && !fVar.f228659j && (inputMethodManager = (InputMethodManager) bizCommentFooter.getContext().getSystemService("input_method")) != null) {
                inputMethodManager.showSoftInput(bizCommentFooter.getEditText(), 0);
            }
        } else {
            f.b(fVar);
        }
        BizCommentFooter bizCommentFooter2 = fVar.f228653d;
        if (bizCommentFooter2 == null || (replyBtn = bizCommentFooter2.getReplyBtn()) == null) {
            return;
        }
        replyBtn.setOnClickListener(new c(fVar, finderCommentInfo, this.f228648i));
    }
}
