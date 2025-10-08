package hf1;

import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;

/* loaded from: classes3.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261075d;

    public l(BizCommentFooter bizCommentFooter) {
        this.f261075d = bizCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f261075d.n(true);
    }
}
