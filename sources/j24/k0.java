package j24;

import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276350d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(StoryGalleryView storyGalleryView) {
        super(0);
        this.f276350d = storyGalleryView;
    }

    @Override // di5.a
    public Object invoke() {
        StoryGalleryView storyGalleryView = this.f276350d;
        Object obj = ((ArrayList) storyGalleryView.f162215z.get(storyGalleryView.f162208u)).get(storyGalleryView.f162209v);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        e24.j jVarR0 = v14.w.f377876t.i().R0(((z14.f) obj).f441069e.f441075a);
        String string = jVarR0 != null && jVarR0.D0() ? storyGalleryView.getContext().getString(R.string.jmj) : storyGalleryView.getContext().getString(R.string.jlx);
        kotlin.jvm.internal.o.d(string);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(storyGalleryView.getContext());
        r1Var.g(string);
        r1Var.n(storyGalleryView.getContext().getString(R.string.jlx));
        r1Var.k(-65536);
        r1Var.a(true);
        r1Var.b(new c1(storyGalleryView, jVarR0));
        r1Var.o();
        m2.j("MicroMsg.StoryGalleryView", "delete click", null);
        return oh5.f0.f319900a;
    }
}
