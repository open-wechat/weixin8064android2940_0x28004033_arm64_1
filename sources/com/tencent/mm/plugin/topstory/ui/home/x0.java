package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class x0 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public boolean f165120d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f165121e;

    public x0(j jVar) {
        this.f165121e = jVar;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "destroyItem pos:%s, v:%s", Integer.valueOf(i16), Integer.valueOf(obj.hashCode()));
        j jVar = this.f165121e;
        o94.y yVar = (o94.y) jVar.f165017q.get(i16);
        if (h94.b0.k(yVar.f317461b)) {
            return;
        }
        if (h94.b0.n(yVar.f317461b) && jVar.E) {
            return;
        }
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f165121e.f165017q.size();
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        j jVar = this.f165121e;
        boolean zK = h94.b0.k(((o94.y) ((ArrayList) jVar.f165017q).get(i16)).f317461b);
        boolean z16 = (zK && this.f165120d) ? false : true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "instantiateItem pos:%s, v:%s, needAddView:%s, isLongVideoTab:%s,isAddLongVideo:%s", Integer.valueOf(i16), Integer.valueOf(((c1) ((ArrayList) jVar.H).get(i16)).f164960a.hashCode()), Boolean.valueOf(z16), Boolean.valueOf(zK), Boolean.valueOf(this.f165120d));
        if (z16) {
            View view = ((c1) ((ArrayList) jVar.H).get(i16)).f164960a;
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) view.getParent()).removeView(view);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "instantiateItem remove from parent!", null);
            }
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
        }
        if (zK) {
            this.f165120d = true;
        }
        return ((c1) ((ArrayList) jVar.H).get(i16)).f164960a;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
