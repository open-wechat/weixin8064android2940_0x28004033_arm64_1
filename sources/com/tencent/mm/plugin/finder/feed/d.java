package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderMixAllFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.ui.FinderAllTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderCollectionUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderAllFeedGridFragment;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import wq4.al2;
import wq4.jp1;
import wq4.ss0;

/* loaded from: classes2.dex */
public abstract class d extends j1 {

    /* renamed from: v */
    public final Fragment f100660v;

    /* renamed from: w */
    public final String f100661w;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(MMActivity context, Fragment fragment, int i16, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        boolean z17 = (i18 & 16) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        super(context, i16, i17, z17, 0, false, 48, null);
        this.f100660v = fragment;
        this.f100661w = "Finder.FinderAllFeedUIContract.AllFeedViewCallback";
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) throws JSONException {
        FinderAuthInfo finderAuthInfo;
        FinderAuthInfo finderAuthInfo2;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0 || iX >= u().f103191e.getSize()) {
            return;
        }
        sf2.j5 j5Var = (sf2.j5) u().f103191e.getDataListJustForAdapter().get(iX);
        StringBuilder sb6 = new StringBuilder("onGridItemClick dataList:");
        DataBuffer<T> dataListJustForAdapter = u().f103191e.getDataListJustForAdapter();
        ArrayList arrayList = new ArrayList(ph5.d0.q(dataListJustForAdapter, 10));
        for (T t16 : dataListJustForAdapter) {
            arrayList.add("type:" + t16.h() + "_id:" + t16.getItemId());
        }
        sb6.append(arrayList);
        String string = sb6.toString();
        String str = this.f100661w;
        Integer numValueOf = null;
        numValueOf = null;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        boolean z16 = j5Var instanceof BaseFinderFeed;
        MMActivity context = this.f101159d;
        boolean z17 = false;
        if (z16) {
            StringBuilder sb7 = new StringBuilder("onGridItemClick ");
            sb7.append(iX);
            sb7.append(" id:");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            sb7.append(baseFinderFeed.getFeedObject().getId());
            sb7.append(", pos:");
            sb7.append(i16);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
            if (baseFinderFeed.getFeedObject().isLiveFeed()) {
                jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
                if (liveInfo != null && liveInfo.getInteger(2) == 2) {
                    z17 = true;
                }
                if (z17) {
                    long id6 = baseFinderFeed.getFeedObject().getId();
                    String objectNonceId = baseFinderFeed.getFeedObject().getObjectNonceId();
                    kotlin.jvm.internal.o.g(context, "context");
                    com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                    new g32.w3(id6, objectNonceId, 279, 1, "", true, null, null, 0L, null, false, false, null, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null).j().s(new b(j5Var, this, iX, view));
                    return;
                }
            }
            Q(baseFinderFeed, iX, view);
            return;
        }
        if (j5Var instanceof sf2.a0) {
            StringBuilder sb8 = new StringBuilder("onGridItemClick item pos:");
            sb8.append(i16);
            sb8.append(" fixPos:");
            sb8.append(iX);
            sb8.append(" topicId ");
            sf2.a0 a0Var = (sf2.a0) j5Var;
            ss0 ss0Var = (ss0) a0Var.f355242d.getCustom(2);
            sb8.append(ah0.v.t(ss0Var != null ? ss0Var.getLong(0) : 0L));
            sb8.append('}');
            com.tencent.mm.sdk.platformtools.m2.j(str, sb8.toString(), null);
            ss0 ss0Var2 = (ss0) a0Var.f355242d.getCustom(2);
            if (ss0Var2 != null) {
                Intent intent = new Intent();
                b32.s1 s1Var = a0Var.f355243e;
                intent.putExtra("collection_info", ss0Var2.toByteArray());
                intent.putExtra("collection_author_username", s1Var != null ? s1Var.O0() : null);
                intent.putExtra("collection_nickname", s1Var != null ? s1Var.G0() : null);
                intent.putExtra("collection_avatar_url", s1Var != null ? s1Var.getAvatarUrl() : null);
                intent.putExtra("collection_authicon_url", (s1Var == null || (finderAuthInfo2 = s1Var.field_authInfo) == null) ? null : finderAuthInfo2.getAuthIconUrl());
                if (s1Var != null && (finderAuthInfo = s1Var.field_authInfo) != null) {
                    numValueOf = Integer.valueOf(finderAuthInfo.getAuthIconType());
                }
                intent.putExtra("collection_authicon_type", numValueOf);
                intent.putExtra("collection_ref_comment_scene", 349);
                intent.setClass(context, FinderCollectionUI.class);
                z22.x.e(intent, view, 0L, false, false, null, 30, null);
                MMActivity mMActivity = this.f101159d;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(mMActivity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderAllFeedUIContract$AllFeedViewCallback", "onGridItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                mMActivity.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(mMActivity, "com/tencent/mm/plugin/finder/feed/FinderAllFeedUIContract$AllFeedViewCallback", "onGridItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
        if (u().f103191e.getSize() <= this.f101165m * 3) {
            BaseFeedLoader baseFeedLoader = u().f103191e;
            kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderMixAllFeedLoader");
            if (((FinderMixAllFeedLoader) baseFeedLoader).f101668g) {
                RefreshLoadMoreLayout.K(this.f101166n, false, 1, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean L() {
        return !(this instanceof ua);
    }

    public final void Q(BaseFinderFeed baseFinderFeed, int i16, View view) throws JSONException {
        int i17;
        Integer numValueOf;
        Intent intent = new Intent();
        t0 t0VarU = u();
        ArrayList arrayList = new ArrayList();
        BaseFeedLoader baseFeedLoader = t0VarU.f103191e;
        DataBuffer dataList = baseFeedLoader.getDataList();
        Integer numValueOf2 = null;
        if (!(dataList instanceof DataBuffer)) {
            dataList = null;
        }
        int i18 = 1;
        if (dataList != null) {
            Iterator<T> it = baseFeedLoader.getDataList().iterator();
            while (it.hasNext()) {
                sf2.j5 j5Var = (sf2.j5) it.next();
                if (j5Var instanceof BaseFinderFeed) {
                    ((BaseFinderFeed) j5Var).getFeedObject().setCommentScene(0);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it5 = dataList.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                if (!(((sf2.j5) next) instanceof sf2.a0)) {
                    arrayList2.add(next);
                }
            }
            arrayList.addAll(arrayList2);
        }
        ah0.v.a0(arrayList, new c(baseFinderFeed));
        Iterator it6 = arrayList.iterator();
        int i19 = 0;
        while (true) {
            if (!it6.hasNext()) {
                i19 = -1;
                break;
            } else {
                if (((sf2.j5) it6.next()).getItemId() == baseFinderFeed.getItemId()) {
                    break;
                } else {
                    i19++;
                }
            }
        }
        if (i19 < 0 || i19 == i16) {
            i17 = i16;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f100661w, "saveCache modify pos from " + i16 + " to " + i19, null);
            i17 = i19;
        }
        baseFeedLoader.passTo(new com.tencent.mm.plugin.finder.feed.model.s9(arrayList, baseFeedLoader.getLastBuffer(), i17, null, null, 16, null), intent);
        Fragment fragment = this.f100660v;
        boolean z16 = fragment instanceof FinderAllFeedGridFragment;
        FinderAllFeedGridFragment finderAllFeedGridFragment = z16 ? (FinderAllFeedGridFragment) fragment : null;
        if (finderAllFeedGridFragment != null) {
            int i26 = finderAllFeedGridFragment.f121580p;
            if (i26 == 100) {
                i18 = 2;
            } else if (i26 != 102) {
                i18 = 7;
            }
            numValueOf = Integer.valueOf(i18);
        } else {
            numValueOf = null;
        }
        intent.putExtra("TabFlag", numValueOf);
        FinderAllFeedGridFragment finderAllFeedGridFragment2 = z16 ? (FinderAllFeedGridFragment) fragment : null;
        if (finderAllFeedGridFragment2 != null) {
            numValueOf2 = Integer.valueOf(finderAllFeedGridFragment2.f121580p == 10001 ? 3 : 0);
        }
        intent.putExtra("ItemFlag", numValueOf2);
        com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
        fzVar.c(this.f101159d, intent);
        z22.x.e(intent, view, 0L, false, false, z22.u.ya(z22.u.f441242d, getRecyclerView(), baseFinderFeed.getFeedObject().getId(), u().f103191e.getDataListJustForAdapter(), null, 8, null), 14, null);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        j0Var.getClass();
        intent.setClass(activity, FinderAllTimelineUI.class);
        fzVar.c(activity, intent);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent);
        Collections.reverse(arrayList3);
        ie0.a.d(activity, arrayList3.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterAllTimelineUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList3.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterAllTimelineUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.b(fragment).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        long itemId = baseFinderFeed.getItemId();
        RecyclerView recyclerView = this.f101166n.getRecyclerView();
        String string = baseFinderFeed.getUdfKv().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        fk2.f3.vb((fk2.f3) mVarC, al2VarJ3, itemId, recyclerView, 0, string, 0L, null, 104, null);
        fk2.i0.f230361a.b(al2VarJ3, baseFinderFeed, 18);
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void n(ArrayList data) {
        h42.n nVarM3;
        kotlin.jvm.internal.o.g(data, "data");
        super.n(data);
        Fragment fragment = this.f100660v;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.b(fragment).e(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar == null || (nVarM3 = jzVar.M3(-1)) == null) {
            return;
        }
        nVarM3.d(getRecyclerView());
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        return this.f101159d.findViewById(R.id.dg3);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        ((xc0) this.f101170r).getClass();
        return new wc0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f101170r.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
