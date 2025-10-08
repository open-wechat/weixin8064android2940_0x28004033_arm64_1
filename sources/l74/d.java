package l74;

import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.CommentInputRequest;
import di5.l;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CommentInputRequest f296457d;

    /* renamed from: e */
    public final /* synthetic */ c0 f296458e;

    /* renamed from: f */
    public final /* synthetic */ f f296459f;

    /* renamed from: g */
    public final /* synthetic */ boolean f296460g;

    /* renamed from: h */
    public final /* synthetic */ FinderCommentInfo f296461h;

    /* renamed from: i */
    public final /* synthetic */ l f296462i;

    public d(CommentInputRequest commentInputRequest, c0 c0Var, f fVar, boolean z16, FinderCommentInfo finderCommentInfo, l lVar) {
        this.f296457d = commentInputRequest;
        this.f296458e = c0Var;
        this.f296459f = fVar;
        this.f296460g = z16;
        this.f296461h = finderCommentInfo;
        this.f296462i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView replyBtn;
        InputMethodManager inputMethodManager;
        CommentInputRequest commentInputRequest = this.f296457d;
        Boolean show = commentInputRequest.getShow();
        Boolean bool = Boolean.TRUE;
        boolean zB = o.b(show, bool);
        c0 c0Var = this.f296458e;
        f fVar = this.f296459f;
        if ((zB && c0Var.f292771d && !fVar.f296472i) || this.f296460g) {
            f.a(fVar, commentInputRequest);
        }
        boolean z16 = fVar.f296472i;
        FinderCommentInfo finderCommentInfo = this.f296461h;
        if (z16) {
            f.c(fVar, finderCommentInfo, c0Var.f292771d);
        }
        fVar.h(commentInputRequest);
        if (o.b(commentInputRequest.getShow(), bool)) {
            f.c(fVar, finderCommentInfo, c0Var.f292771d);
            boolean z17 = c0Var.f292771d;
            fVar.getClass();
            m2.j("MicroMsg.TingCommentController", "showCommentInputView needInitCommentFooter: " + z17 + " showInputBar: " + fVar.f296472i, null);
            TingCommentFooter tingCommentFooter = fVar.f296467d;
            if (tingCommentFooter != null && z17 && !fVar.f296473j && (inputMethodManager = (InputMethodManager) tingCommentFooter.getContext().getSystemService("input_method")) != null) {
                inputMethodManager.showSoftInput(tingCommentFooter.getEditText(), 0);
            }
        } else {
            f.b(fVar);
        }
        TingCommentFooter tingCommentFooter2 = fVar.f296467d;
        if (tingCommentFooter2 == null || (replyBtn = tingCommentFooter2.getReplyBtn()) == null) {
            return;
        }
        replyBtn.setOnClickListener(new c(fVar, finderCommentInfo, this.f296462i));
    }
}
