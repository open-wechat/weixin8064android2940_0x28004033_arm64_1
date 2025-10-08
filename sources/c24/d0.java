package c24;

import androidx.recyclerview.widget.o1;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class d0 implements o1 {

    /* renamed from: a */
    public final /* synthetic */ q0 f19131a;

    /* renamed from: b */
    public final /* synthetic */ List f19132b;

    public d0(q0 q0Var, List list) {
        this.f19131a = q0Var;
        this.f19132b = list;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        m2.j("MicroMsg.SelfGalleryPresenter", "onChanged: " + i16 + ' ' + i17, null);
        q0 q0Var = this.f19131a;
        q0Var.f19218i.clear();
        q0Var.f19218i.addAll(this.f19132b);
        ((j24.a1) q0Var.f19215f).h(0, q0Var.f19218i);
        ((j24.a1) q0Var.f19215f).d();
        ((j24.a1) q0Var.f19215f).e(0, i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        m2.j("MicroMsg.SelfGalleryPresenter", "onInserted: " + i16 + ' ' + i17, null);
        q0 q0Var = this.f19131a;
        q0Var.f19218i.clear();
        ArrayList arrayList = q0Var.f19218i;
        arrayList.addAll(this.f19132b);
        h hVar = q0Var.f19215f;
        ((j24.a1) hVar).h(0, arrayList);
        ((j24.a1) hVar).d();
        StoryGalleryView storyGalleryView = ((j24.a1) hVar).f276243a;
        if (storyGalleryView.f162208u != 0) {
            storyGalleryView.f162213y.post(new j24.x0(storyGalleryView, 0));
        } else {
            g24.x xVar = storyGalleryView.f162205r;
            if (xVar != null) {
                xVar.notifyItemRangeInserted(i16, i17);
            }
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        m2.j("MicroMsg.SelfGalleryPresenter", "onRemoved: " + i16 + ' ' + i17, null);
        q0 q0Var = this.f19131a;
        q0Var.f19218i.clear();
        q0Var.f19218i.addAll(this.f19132b);
        ((j24.a1) q0Var.f19215f).h(0, q0Var.f19218i);
        ((j24.a1) q0Var.f19215f).d();
        ((j24.a1) q0Var.f19215f).f(0, i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        m2.j("MicroMsg.SelfGalleryPresenter", "onMoved: " + i16 + ' ' + i17, null);
    }
}
