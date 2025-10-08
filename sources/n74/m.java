package n74;

import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;

/* loaded from: classes3.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309311d;

    public m(TingCommentFooter tingCommentFooter) {
        this.f309311d = tingCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f309311d.n(true);
    }
}
