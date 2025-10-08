package hg3;

import android.content.res.Resources;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class t implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f261499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f261500e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pg3.f f261501f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f261502g;

    public t(RecyclerView recyclerView, u uVar, pg3.f fVar, di5.l lVar) {
        this.f261499d = recyclerView;
        this.f261500e = uVar;
        this.f261501f = fVar;
        this.f261502g = lVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        this.f261499d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int iA = this.f261500e.a(this.f261501f);
        m2.j("MicroMsg.BizProfileServiceInfoDrawerPresenter", "content measure callback, height: " + iA, null);
        this.f261502g.invoke(Integer.valueOf(iA));
    }
}
