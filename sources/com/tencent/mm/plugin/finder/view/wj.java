package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.finder.view.base.MediaPlayBanner;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.bb2;
import wq4.bd2;
import wq4.q04;

/* loaded from: classes9.dex */
public final class wj extends s {

    /* renamed from: p */
    public final FrameLayout f125268p;

    /* renamed from: q */
    public FinderObject f125269q;

    /* renamed from: r */
    public final String f125270r;

    /* renamed from: s */
    public final uf2.h f125271s;

    /* renamed from: t */
    public final MediaPlayBanner f125272t;

    /* renamed from: u */
    public boolean f125273u;

    /* JADX WARN: Illegal instructions before constructor call */
    public wj(String str, FrameLayout parent, e64.j0 jumpInfo, e64.t pullDownParam, FinderObject finderObject) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        kotlin.jvm.internal.o.g(pullDownParam, "pullDownParam");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        super(context, finderObject, pullDownParam);
        this.f125268p = parent;
        this.f125269q = finderObject;
        this.f125270r = "Finder.TextStatusImageView";
        this.f125271s = p();
        Context context2 = parent.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        MediaPlayBanner mediaPlayBanner = new MediaPlayBanner(context2);
        this.f125272t = mediaPlayBanner;
        com.tencent.mm.ui.ad.b(parent.getContext()).inflate(R.layout.b_6, (ViewGroup) parent, true);
        ViewGroup viewGroup = (ViewGroup) parent.findViewById(R.id.ci6);
        viewGroup.addView(mediaPlayBanner, new FrameLayout.LayoutParams(-1, -1));
        viewGroup.addView(com.tencent.mm.ui.ad.b(parent.getContext()).inflate(R.layout.b_5, (ViewGroup) parent, false));
        mediaPlayBanner.getRecyclerView().setHasFixedSize(false);
        mediaPlayBanner.getRecyclerView().setFrozeTouch(true);
        mediaPlayBanner.setAdapter(new uj(this));
        mediaPlayBanner.setAutoPlay(false);
        ah0.v.b(parent, new vj(this));
    }

    @Override // com.tencent.mm.plugin.finder.view.s, y45.r
    public void f() {
        super.f();
        uf2.h hVar = this.f125271s;
        if (hVar != null) {
            hVar.pause();
        }
        this.f125272t.setAutoPlay(false);
        com.tencent.mm.sdk.platformtools.m2.j(this.f125270r, "[onPostClose]", null);
    }

    @Override // y45.r
    public void g() {
        this.f429916d = true;
        com.tencent.mm.sdk.platformtools.m2.j(this.f125270r, "[onPostOpen]", null);
        if (n()) {
            boolean z16 = false;
            uf2.h hVar = this.f125271s;
            if (hVar != null && !hVar.isPlaying()) {
                z16 = true;
            }
            if (z16) {
                hVar.play();
            }
        }
        this.f125272t.setAutoPlay(true);
    }

    @Override // v55.i0
    public String getTag() {
        return "Finder.TextStatusImageView";
    }

    @Override // y45.r
    public void h() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f125270r, "[onPreClose]", null);
        this.f125273u = false;
        m(n());
    }

    @Override // y45.r
    public void i() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f125270r, "[onPreOpen]", null);
        this.f125273u = true;
        m(n());
        l();
    }

    @Override // y45.r
    public void j(float f16) {
    }

    @Override // com.tencent.mm.plugin.finder.view.s
    public void m(boolean z16) {
        String str = "[checkShowValid] isFeedValid=" + z16 + " isViewOpen=" + this.f125273u;
        String str2 = this.f125270r;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        uf2.h hVar = this.f125271s;
        FrameLayout frameLayout = this.f125268p;
        if (z16) {
            View viewFindViewById = frameLayout.findViewById(R.id.heg);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (!this.f125273u || hVar == null) {
                return;
            }
            hVar.play();
            return;
        }
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_TEXT_STATUS_FEED_INVALID_WORDING_STRING, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) objM;
        if (str3.length() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "[checkShowValidLayout] wording=".concat(str3), null);
            TextView textView = (TextView) frameLayout.findViewById(R.id.hei);
            if (textView != null) {
                textView.setText(str3);
            }
        }
        View viewFindViewById2 = frameLayout.findViewById(R.id.heg);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f125273u) {
            View viewFindViewById3 = frameLayout.findViewById(R.id.heh);
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById4 = frameLayout.findViewById(R.id.h0d);
            if (viewFindViewById4 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View viewFindViewById5 = frameLayout.findViewById(R.id.h0d);
            if (viewFindViewById5 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById6 = frameLayout.findViewById(R.id.heh);
            if (viewFindViewById6 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/view/FinderTextStatusImageView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (hVar != null) {
            hVar.pause();
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.s
    public void o(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        super.o(finderObject);
        this.f125269q = finderObject;
        com.tencent.mm.sdk.platformtools.m2.s(this.f125270r, "[resetFinderObject] feedId=".concat(ah0.v.t(finderObject.getId())), null);
        q(finderObject);
        uf2.h hVar = this.f125271s;
        if (hVar != null) {
            hVar.release();
        }
        p();
        m(n());
    }

    @Override // y45.r, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TextStatusImageView", "onDestroy", null);
        this.f124968i = false;
        this.f124969m.dead();
        com.tencent.mm.sdk.platformtools.m2.j(this.f125270r, "[onDestroy]", null);
        uf2.h hVar = this.f125271s;
        if (hVar != null) {
            hVar.release();
        }
    }

    public final uf2.h p() {
        bd2 feedBgmInfo;
        o30 o30Var = FinderItem.Companion;
        FinderObject finderObject = this.f125269q;
        FinderObjectDesc objectDesc = o30Var.a(finderObject, finderObject.getObjectType()).getFeedObject().getObjectDesc();
        bb2 bb2Var = (objectDesc == null || (feedBgmInfo = objectDesc.getFeedBgmInfo()) == null) ? null : (bb2) feedBgmInfo.getCustom(0);
        if (bb2Var == null) {
            return null;
        }
        String string = bb2Var.getString(5);
        if (!(!(string == null || string.length() == 0))) {
            bb2Var = null;
        }
        if (bb2Var == null) {
            return null;
        }
        Context context = this.f125268p.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        a20 a20Var = a20.f118939a;
        return ((Boolean) ((o32.g) ((oh5.n) a20.f119191qc).getValue()).p()).booleanValue() ? new uf2.g(context, bb2Var) : new uf2.d(context, bb2Var);
    }

    public final void q(FinderObject finderObject) {
        LinkedList<q04> mediaList;
        androidx.recyclerview.widget.c2 adapter = this.f125272t.getAdapter();
        uw4.d dVar = adapter instanceof uw4.d ? (uw4.d) adapter : null;
        if (dVar == null || (mediaList = FinderItem.Companion.a(finderObject, finderObject.getObjectType()).getMediaList()) == null) {
            return;
        }
        dVar.f376499d = mediaList;
        dVar.notifyDataSetChanged();
    }
}
