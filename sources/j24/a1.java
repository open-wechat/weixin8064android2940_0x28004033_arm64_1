package j24;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryHorizontalControlView;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryVerticalControlView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tw4.u7;

/* loaded from: classes4.dex */
public final class a1 implements c24.h {

    /* renamed from: a */
    public final /* synthetic */ StoryGalleryView f276243a;

    /* renamed from: b */
    public final /* synthetic */ Context f276244b;

    public a1(StoryGalleryView storyGalleryView, Context context) {
        this.f276243a = storyGalleryView;
        this.f276244b = context;
    }

    public void a(int i16) {
        int i17 = StoryGalleryView.f162191l1;
        StringBuilder sb6 = new StringBuilder("deleteGroup: exitCheck ");
        StoryGalleryView storyGalleryView = this.f276243a;
        sb6.append(storyGalleryView.getDeleteWhenFirstEmpty());
        sb6.append(' ');
        sb6.append(i16);
        sb6.append(' ');
        sb6.append(storyGalleryView.f162208u);
        m2.j("MicroMsg.StoryGalleryView", sb6.toString(), null);
        if (storyGalleryView.getDeleteWhenFirstEmpty() && i16 == 0 && storyGalleryView.f162208u <= 0) {
            q14.h hVar = storyGalleryView.C;
            if (hVar != null) {
                hVar.Y0();
                return;
            }
            return;
        }
        ArrayList items = storyGalleryView.f162215z;
        if (i16 >= 0 && i16 < items.size()) {
            items.remove(i16);
            k kVar = storyGalleryView.f162211x;
            kVar.getClass();
            kotlin.jvm.internal.o.g(items, "items");
            ArrayList arrayList = kVar.f276344d;
            arrayList.clear();
            arrayList.addAll(items);
            kVar.notifyItemRemoved(i16);
            g24.h hVar2 = storyGalleryView.L.f162171s;
            if (hVar2 != null && i16 >= 0) {
                ArrayList arrayList2 = hVar2.f235259d;
                if (i16 < arrayList2.size() - 2) {
                    int i18 = i16 + 1;
                    arrayList2.remove(i18);
                    hVar2.notifyItemRemoved(i18);
                }
            }
        }
        if (items.size() <= 1) {
            p pVar = storyGalleryView.Q;
            pVar.getClass();
            ah0.v.V(new n(pVar));
        }
        if (items.isEmpty()) {
            q14.h hVar3 = storyGalleryView.C;
            if (hVar3 != null) {
                hVar3.X1();
            }
            View view = storyGalleryView.F;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "deleteGroup", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "deleteGroup", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        q14.h hVar4 = storyGalleryView.C;
        if (hVar4 != null) {
            hVar4.z2();
        }
        if (storyGalleryView.mIsActive) {
            return;
        }
        View view2 = storyGalleryView.F;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "deleteGroup", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList4.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "deleteGroup", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = storyGalleryView.F;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "deleteGroup", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "deleteGroup", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void b(boolean z16) {
        r3 r3Var = this.f276243a.N;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (!z16) {
            Context context = this.f276244b;
            u7.makeText(context, context.getResources().getString(R.string.jlw), 0).show();
            return;
        }
        int i16 = v14.k.f377866a;
        r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_STORY_ONE_DAY_POST_COUNT_INT_SYNC;
        kotlin.jvm.internal.o.e(r2VarD.m(y2Var, 0), "null cannot be cast to non-null type kotlin.Int");
        rg0.j1.u().d().x(y2Var, Integer.valueOf(Math.max(0, ((Integer) r4).intValue() - 1)));
    }

    public void c(int i16) {
        int i17 = StoryGalleryView.f162191l1;
        StringBuilder sb6 = new StringBuilder("notifyGroup, groupIndex:");
        sb6.append(i16);
        sb6.append(", selectedRow:");
        StoryGalleryView storyGalleryView = this.f276243a;
        sb6.append(storyGalleryView.f162208u);
        m2.o("MicroMsg.StoryGalleryView", sb6.toString(), new Object[0]);
        if (storyGalleryView.f162208u != i16) {
            storyGalleryView.f162213y.post(new v0(storyGalleryView, i16));
            return;
        }
        g24.x xVar = storyGalleryView.f162205r;
        if (xVar != null) {
            xVar.notifyDataSetChanged();
        }
    }

    public void d() {
        GalleryHorizontalControlView galleryHorizontalControlView;
        StoryGalleryView storyGalleryView = this.f276243a;
        int size = storyGalleryView.f162215z.size();
        int i16 = storyGalleryView.f162208u;
        boolean z16 = false;
        if (i16 >= 0 && i16 < size) {
            z16 = true;
        }
        if (!z16 || (galleryHorizontalControlView = storyGalleryView.f162204q) == null) {
            return;
        }
        Object obj = storyGalleryView.f162215z.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        galleryHorizontalControlView.a((List) obj);
    }

    public void e(int i16, int i17, int i18) {
        StoryGalleryView storyGalleryView = this.f276243a;
        if (storyGalleryView.f162208u != i16) {
            storyGalleryView.f162213y.post(new w0(storyGalleryView, i16));
            return;
        }
        g24.x xVar = storyGalleryView.f162205r;
        if (xVar != null) {
            xVar.notifyItemRangeChanged(i17, i18);
        }
    }

    public void f(int i16, int i17, int i18) {
        StoryGalleryView storyGalleryView = this.f276243a;
        if (storyGalleryView.f162208u != i16) {
            storyGalleryView.f162213y.post(new y0(storyGalleryView, i16));
            return;
        }
        g24.x xVar = storyGalleryView.f162205r;
        if (xVar != null) {
            xVar.notifyItemRangeRemoved(i17, i18);
        }
    }

    public void g(boolean z16, boolean z17) {
        if (!z17) {
            if (z16) {
                Context context = this.f276244b;
                tw4.e1.r(context, "", context.getResources().getString(R.string.jmi));
                return;
            }
            return;
        }
        GalleryVerticalControlView galleryVerticalControlView = this.f276243a.L;
        if (z16) {
            galleryVerticalControlView.getClass();
        }
        galleryVerticalControlView.f162161f.setVisibility(8);
    }

    public void h(int i16, List items) {
        g24.x xVar;
        kotlin.jvm.internal.o.g(items, "items");
        int i17 = StoryGalleryView.f162191l1;
        StringBuilder sb6 = new StringBuilder("updateGroup, groupIndex:");
        sb6.append(i16);
        sb6.append(", items:");
        sb6.append(items.size());
        sb6.append(", active:");
        StoryGalleryView storyGalleryView = this.f276243a;
        sb6.append(storyGalleryView.mIsActive);
        sb6.append(", galleryType:");
        sb6.append(storyGalleryView.getGalleryType());
        m2.o("MicroMsg.StoryGalleryView", sb6.toString(), new Object[0]);
        ArrayList items2 = storyGalleryView.f162215z;
        if (i16 >= items2.size()) {
            return;
        }
        ((ArrayList) items2.get(i16)).clear();
        ((ArrayList) items2.get(i16)).addAll(items);
        k kVar = storyGalleryView.f162211x;
        kVar.getClass();
        kotlin.jvm.internal.o.g(items2, "items");
        ArrayList arrayList = kVar.f276344d;
        arrayList.clear();
        arrayList.addAll(items2);
        if (storyGalleryView.f162208u == i16 && (xVar = storyGalleryView.f162205r) != null) {
            ArrayList arrayList2 = xVar.f235298f;
            arrayList2.clear();
            arrayList2.addAll(items);
        }
        if (items2.size() == 1 && items.isEmpty()) {
            q14.h hVar = storyGalleryView.C;
            if (hVar != null) {
                hVar.X1();
            }
            View view = storyGalleryView.F;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "updateGroup", "(ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "updateGroup", "(ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (storyGalleryView.getGalleryType() == q14.k.SelfTabGallery) {
                storyGalleryView.holderView.setVisibility(0);
                d24.d dVar = d24.d.f207627a;
                d24.d.f207628b.f57995d = 1L;
                dVar.b();
            } else {
                storyGalleryView.holderView.setVisibility(8);
            }
        } else {
            storyGalleryView.post(new z0(storyGalleryView));
            q14.h hVar2 = storyGalleryView.C;
            if (hVar2 != null) {
                hVar2.z2();
            }
            storyGalleryView.holderView.setVisibility(8);
            if (!storyGalleryView.mIsActive) {
                View view2 = storyGalleryView.F;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList4);
                ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "updateGroup", "(ILjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList4.get(0)).floatValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "updateGroup", "(ILjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                View view3 = storyGalleryView.F;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "updateGroup", "(ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$galleryGroupUpdateCallback$1", "updateGroup", "(ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (i16 == 0 && !storyGalleryView.mIsActive && storyGalleryView.getGalleryType() != q14.k.HistoryGallery && storyGalleryView.getGalleryType() != q14.k.MultiUserGallery) {
            storyGalleryView.v(0, 0);
        } else if (i16 == 1) {
            storyGalleryView.getGalleryType();
        }
    }

    public void i(int i16) {
        StoryGalleryView storyGalleryView = this.f276243a;
        if (i16 <= 1) {
            p pVar = storyGalleryView.Q;
            pVar.getClass();
            ah0.v.V(new n(pVar));
        }
        storyGalleryView.f162215z.clear();
        for (int i17 = 0; i17 < i16; i17++) {
            storyGalleryView.f162215z.add(new ArrayList());
        }
    }
}
