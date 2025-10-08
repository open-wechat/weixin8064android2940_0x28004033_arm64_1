package c24;

import androidx.recyclerview.widget.o1;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class q implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f19212a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19213b;

    public q(b0 b0Var, int i16) {
        this.f19212a = b0Var;
        this.f19213b = i16;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        b0 b0Var = this.f19212a;
        m2.j(b0Var.f19111h, "onChanged: " + i16 + ' ' + i17, null);
        ((j24.a1) b0Var.f19108e).e(this.f19213b, i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        b0 b0Var = this.f19212a;
        m2.j(b0Var.f19111h, "onInserted: " + i16 + ' ' + i17, null);
        StoryGalleryView storyGalleryView = ((j24.a1) b0Var.f19108e).f276243a;
        int i18 = storyGalleryView.f162208u;
        int i19 = this.f19213b;
        if (i18 != i19) {
            storyGalleryView.f162213y.post(new j24.x0(storyGalleryView, i19));
        } else {
            g24.x xVar = storyGalleryView.f162205r;
            if (xVar != null) {
                xVar.notifyItemRangeInserted(i16, i17);
            }
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        b0 b0Var = this.f19212a;
        m2.j(b0Var.f19111h, "onRemoved: " + i16 + ' ' + i17, null);
        ((j24.a1) b0Var.f19108e).f(this.f19213b, i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        m2.j(this.f19212a.f19111h, "onMoved: " + i16 + ' ' + i17, null);
    }
}
