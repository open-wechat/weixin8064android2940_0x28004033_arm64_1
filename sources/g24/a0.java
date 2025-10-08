package g24;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.story.ui.view.StoryMsgListView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class a0 extends androidx.viewpager.widget.a {

    /* renamed from: d */
    public boolean f235226d;

    /* renamed from: e */
    public final ArrayList f235227e;

    /* renamed from: f */
    public final ArrayList f235228f;

    /* renamed from: g */
    public final ArrayList f235229g;

    /* renamed from: h */
    public e24.j f235230h;

    /* renamed from: i */
    public di5.l f235231i;

    /* renamed from: m */
    public di5.a f235232m;

    /* renamed from: n */
    public di5.l f235233n;

    /* renamed from: o */
    public di5.a f235234o;

    public a0(boolean z16, ArrayList visitors, ArrayList comments, ArrayList pages, int i16, kotlin.jvm.internal.i iVar) {
        visitors = (i16 & 2) != 0 ? new ArrayList() : visitors;
        comments = (i16 & 4) != 0 ? new ArrayList() : comments;
        pages = (i16 & 8) != 0 ? new ArrayList() : pages;
        kotlin.jvm.internal.o.g(visitors, "visitors");
        kotlin.jvm.internal.o.g(comments, "comments");
        kotlin.jvm.internal.o.g(pages, "pages");
        this.f235226d = z16;
        this.f235227e = visitors;
        this.f235228f = comments;
        this.f235229g = pages;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object view) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(view, "view");
        container.removeView((View) view);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f235229g.size();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        boolean z16 = this.f235226d;
        ArrayList arrayList = this.f235227e;
        ArrayList arrayList2 = this.f235228f;
        ArrayList arrayList3 = this.f235229g;
        if (z16) {
            if (i16 == 0) {
                StoryMsgListView storyMsgListView = (StoryMsgListView) arrayList3.get(i16);
                int i17 = StoryMsgListView.f162112o;
                storyMsgListView.b(0, arrayList2, arrayList, this.f235230h);
                ((StoryMsgListView) arrayList3.get(i16)).setOnBlankClick(this.f235232m);
                ((StoryMsgListView) arrayList3.get(i16)).setOnContentTopOverScroll(this.f235233n);
                ((StoryMsgListView) arrayList3.get(i16)).setOnContentTopOverScrollStop(this.f235234o);
            } else {
                ((StoryMsgListView) arrayList3.get(i16)).setOnCommentItemClick(this.f235231i);
                ((StoryMsgListView) arrayList3.get(i16)).setOnBlankClick(this.f235232m);
                ((StoryMsgListView) arrayList3.get(i16)).setOnContentTopOverScroll(this.f235233n);
                ((StoryMsgListView) arrayList3.get(i16)).setOnContentTopOverScrollStop(this.f235234o);
                StoryMsgListView storyMsgListView2 = (StoryMsgListView) arrayList3.get(i16);
                int i18 = StoryMsgListView.f162112o;
                storyMsgListView2.b(1, arrayList2, arrayList, this.f235230h);
            }
            StoryMsgListView storyMsgListView3 = (StoryMsgListView) arrayList3.get(i16);
            int iC = nk.c(container.getContext()) + lk.a(container.getContext(), 48) + lk.a(container.getContext(), 24);
            ViewGroup.LayoutParams layoutParams = storyMsgListView3.f162113d.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iC;
            storyMsgListView3.requestLayout();
        } else {
            ((StoryMsgListView) arrayList3.get(i16)).setOnCommentItemClick(this.f235231i);
            ((StoryMsgListView) arrayList3.get(i16)).setOnBlankClick(this.f235232m);
            ((StoryMsgListView) arrayList3.get(i16)).setOnContentTopOverScroll(this.f235233n);
            ((StoryMsgListView) arrayList3.get(i16)).setOnContentTopOverScrollStop(this.f235234o);
            StoryMsgListView storyMsgListView4 = (StoryMsgListView) arrayList3.get(i16);
            int i19 = StoryMsgListView.f162112o;
            storyMsgListView4.b(1, arrayList2, arrayList, this.f235230h);
            StoryMsgListView storyMsgListView5 = (StoryMsgListView) arrayList3.get(i16);
            int iC2 = nk.c(container.getContext()) + lk.a(container.getContext(), 24);
            ViewGroup.LayoutParams layoutParams2 = storyMsgListView5.f162113d.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iC2;
            storyMsgListView5.requestLayout();
        }
        container.addView((View) arrayList3.get(i16));
        Object obj = arrayList3.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return obj;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(obj, "obj");
        return kotlin.jvm.internal.o.b(view, obj);
    }
}
