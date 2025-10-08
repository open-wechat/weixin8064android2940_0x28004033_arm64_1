package n74;

import android.view.View;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;

/* loaded from: classes3.dex */
public final class v implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f309323e;

    public v(TingCommentFooter tingCommentFooter, di5.a aVar) {
        this.f309322d = tingCommentFooter;
        this.f309323e = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        this.f309322d.getSmileyPanel().removeOnLayoutChangeListener(this);
        this.f309323e.invoke();
    }
}
