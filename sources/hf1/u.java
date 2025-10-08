package hf1;

import android.view.View;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;

/* loaded from: classes3.dex */
public final class u implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f261087e;

    public u(BizCommentFooter bizCommentFooter, di5.a aVar) {
        this.f261086d = bizCommentFooter;
        this.f261087e = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        this.f261086d.getSmileyPanel().removeOnLayoutChangeListener(this);
        this.f261087e.invoke();
    }
}
