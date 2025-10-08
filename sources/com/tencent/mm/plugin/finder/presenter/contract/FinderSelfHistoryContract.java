package com.tencent.mm.plugin.finder.presenter.contract;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.format.DateFormat;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.t2;
import bv4.m;
import c75.n0;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.t0;
import com.tencent.mm.plugin.finder.feed.ua;
import com.tencent.mm.plugin.finder.feed.ui.FinderSelfHistoryTimeLineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.wa;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import d05.z;
import fk2.f3;
import fk2.i0;
import h42.n;
import ie0.a;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.LinkedList;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import lq1.v;
import o55.r;
import oh5.f0;
import oh5.l;
import org.json.JSONException;
import ph5.c1;
import pp2.f5;
import pp2.xa;
import s65.q3;
import sf2.c0;
import sf2.j5;
import sf2.r1;
import tw4.g4;
import tw4.n4;
import tw4.o4;
import tw4.t4;
import wq4.al2;
import wq4.ss0;
import wq4.us0;
import z22.u;
import z22.x;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract;", "", "<init>", "()V", "PlayHistoryPresenter", "PlayHistoryViewCallback", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderSelfHistoryContract {

    /* renamed from: a */
    public static final FinderSelfHistoryContract f116329a = new FinderSelfHistoryContract();

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryPresenter;", "Lcom/tencent/mm/plugin/finder/feed/t0;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static class PlayHistoryPresenter extends t0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PlayHistoryPresenter(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader) {
            super(context, i16, i17, loader);
            o.g(context, "context");
            o.g(loader, "loader");
        }

        @Override // com.tencent.mm.plugin.finder.feed.t0
        public s c() {
            j1 j1Var = this.f103192f;
            jd0 jd0VarL = j1Var != null ? j1Var.l() : null;
            o.d(jd0VarL);
            return jd0VarL.a();
        }

        @Override // com.tencent.mm.plugin.finder.feed.t0
        public void f() {
            j1 j1Var = this.f103192f;
            if (j1Var != null) {
                j1Var.n(this.f103191e.getDataListJustForAdapter());
            }
        }

        @Override // com.tencent.mm.plugin.finder.feed.t0
        public void i() {
            this.f103191e.requestInit(true);
        }

        @Override // com.tencent.mm.plugin.finder.feed.t0
        public void k() {
            BaseFeedLoader.requestLoadMore$default(this.f103191e, false, 1, null);
        }

        @Override // com.tencent.mm.plugin.finder.feed.t0
        public void t() {
            this.f103191e.requestRefresh();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryViewCallback;", "Lcom/tencent/mm/plugin/finder/feed/j1;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static class PlayHistoryViewCallback extends j1 {
        public final FinderSelfHistoryContract$PlayHistoryViewCallback$mHellScrollListener$1 A;

        /* renamed from: v */
        public final int f116330v;

        /* renamed from: w */
        public final Fragment f116331w;

        /* renamed from: x */
        public final String f116332x;

        /* renamed from: y */
        public FrameLayout f116333y;

        /* renamed from: z */
        public TextView f116334z;

        /* JADX WARN: Illegal instructions before constructor call */
        public PlayHistoryViewCallback(int i16, MMActivity context, Fragment fragment, int i17, int i18, boolean z16, int i19, i iVar) {
            boolean z17 = (i19 & 32) != 0 ? false : z16;
            o.g(context, "context");
            o.g(fragment, "fragment");
            super(context, i17, i18, z17, 0, false, 48, null);
            this.f116330v = i16;
            this.f116331w = fragment;
            this.f116332x = "Finder.PlayHistoryViewCallback";
            this.A = new t2() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract$PlayHistoryViewCallback$mHellScrollListener$1
                public FinderSelfHistoryContract$PlayHistoryViewCallback$mHellScrollListener$1() {
                }

                @Override // androidx.recyclerview.widget.t2
                public void onScrollStateChanged(RecyclerView recyclerView, int i26) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(recyclerView);
                    arrayList.add(Integer.valueOf(i26));
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryViewCallback$mHellScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
                    a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryViewCallback$mHellScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                }

                /* JADX WARN: Removed duplicated region for block: B:51:0x0054  */
                @Override // androidx.recyclerview.widget.t2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void onScrolled(androidx.recyclerview.widget.RecyclerView r7, int r8, int r9) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "com/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryViewCallback$mHellScrollListener$1"
                        java.lang.String r1 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
                        java.lang.String r2 = "onScrolled"
                        java.lang.String r3 = "(Landroidx/recyclerview/widget/RecyclerView;II)V"
                        java.util.ArrayList r4 = new java.util.ArrayList
                        r4.<init>()
                        r4.add(r7)
                        java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                        r4.add(r8)
                        java.lang.Integer r8 = java.lang.Integer.valueOf(r9)
                        r4.add(r8)
                        java.lang.Object[] r5 = r4.toArray()
                        r4.clear()
                        r4 = r6
                        ie0.a.b(r0, r1, r2, r3, r4, r5)
                        java.lang.String r8 = "recyclerView"
                        kotlin.jvm.internal.o.g(r7, r8)
                        androidx.recyclerview.widget.RecyclerView$LayoutManager r7 = r7.getLayoutManager()
                        boolean r8 = r7 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
                        r9 = 0
                        r0 = 0
                        if (r8 == 0) goto L49
                        androidx.recyclerview.widget.StaggeredGridLayoutManager r7 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r7
                        int[] r7 = r7.u(r9)
                        java.lang.Integer r7 = ph5.z.e0(r7)
                        if (r7 == 0) goto L54
                        int r7 = r7.intValue()
                        goto L55
                    L49:
                        boolean r8 = r7 instanceof androidx.recyclerview.widget.LinearLayoutManager
                        if (r8 == 0) goto L54
                        androidx.recyclerview.widget.LinearLayoutManager r7 = (androidx.recyclerview.widget.LinearLayoutManager) r7
                        int r7 = r7.w()
                        goto L55
                    L54:
                        r7 = r0
                    L55:
                        com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract$PlayHistoryViewCallback r8 = r6.f116341d
                        com.tencent.mm.plugin.finder.feed.t0 r1 = r8.u()
                        com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader r1 = r1.f103191e
                        com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r1 = r1.getDataListJustForAdapter()
                        java.lang.Object r7 = ph5.n0.Y(r1, r7)
                        sf2.j5 r7 = (sf2.j5) r7
                        boolean r1 = r7 instanceof sf2.r1
                        if (r1 == 0) goto Lb7
                        com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract r1 = com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract.f116329a
                        sf2.r1 r7 = (sf2.r1) r7
                        com.tencent.mm.plugin.finder.storage.FinderItem r7 = r7.getFeedObject()
                        long r2 = r7.getLastPlayTime()
                        java.lang.String r7 = r1.a(r2)
                        android.widget.TextView r1 = r8.f116334z
                        if (r1 == 0) goto L8a
                        java.lang.CharSequence r1 = r1.getText()
                        if (r1 == 0) goto L8a
                        java.lang.String r1 = r1.toString()
                        goto L8b
                    L8a:
                        r1 = r9
                    L8b:
                        boolean r1 = kotlin.jvm.internal.o.b(r1, r7)
                        if (r1 != 0) goto L99
                        android.widget.TextView r1 = r8.f116334z
                        if (r1 != 0) goto L96
                        goto L99
                    L96:
                        r1.setText(r7)
                    L99:
                        android.widget.TextView r7 = r8.f116334z
                        if (r7 == 0) goto La1
                        java.lang.CharSequence r9 = r7.getText()
                    La1:
                        if (r9 == 0) goto Lac
                        int r7 = r9.length()
                        if (r7 != 0) goto Laa
                        goto Lac
                    Laa:
                        r7 = r0
                        goto Lad
                    Lac:
                        r7 = 1
                    Lad:
                        if (r7 != 0) goto Lb7
                        android.widget.FrameLayout r7 = r8.f116333y
                        if (r7 != 0) goto Lb4
                        goto Lb7
                    Lb4:
                        r7.setVisibility(r0)
                    Lb7:
                        java.lang.String r7 = "onScrolled"
                        java.lang.String r8 = "(Landroidx/recyclerview/widget/RecyclerView;II)V"
                        java.lang.String r9 = "com/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryViewCallback$mHellScrollListener$1"
                        java.lang.String r0 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
                        ie0.a.h(r6, r9, r0, r7, r8)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract$PlayHistoryViewCallback$mHellScrollListener$1.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
                }
            };
        }

        @Override // com.tencent.mm.plugin.finder.feed.j1
        public void D(c2 adapter, View view, int i16) throws JSONException {
            String string;
            us0 us0Var;
            o.g(adapter, "adapter");
            o.g(view, "view");
            int iX = i16 - ((n0) adapter).X();
            if (iX < 0 || iX >= u().f103191e.getSize()) {
                return;
            }
            j5 j5Var = (j5) u().f103191e.getDataListJustForAdapter().get(iX);
            boolean z16 = j5Var instanceof BaseFinderFeed;
            MMActivity mMActivity = this.f101159d;
            fz fzVar = jz.f126821y1;
            if (!z16) {
                if (j5Var instanceof c0) {
                    ss0 ss0Var = (ss0) ((c0) j5Var).f355283d.getCustom(2);
                    Intent intent = new Intent();
                    intent.putExtra("KEY_OPEN_PLAYLIST_DRAWER", true);
                    intent.putExtra("key_ref_object_id", (ss0Var == null || (us0Var = (us0) ss0Var.getCustom(23)) == null) ? null : Long.valueOf(us0Var.getLong(1)));
                    intent.putExtra("key_topic_type", ss0Var != null ? Integer.valueOf(ss0Var.getInteger(21)) : null);
                    if (ss0Var == null || (string = ss0Var.getString(1)) == null) {
                        string = "";
                    }
                    intent.putExtra("key_topic_title", string);
                    intent.putExtra("KEY_TOPIC_ID", ss0Var != null ? ss0Var.getLong(0) : 0L);
                    intent.putExtra("KEY_COLLECTION_INFO", ss0Var != null ? ss0Var.toByteArray() : null);
                    fz.e(fzVar, this.f101159d, intent, 0L, null, 0, 0, false, 0, 252, null);
                    ((j0) bv4.n0.c(j0.class)).kh(mMActivity, intent);
                    return;
                }
                return;
            }
            StringBuilder sb6 = new StringBuilder("onClick ");
            sb6.append(iX);
            sb6.append(" id:");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            sb6.append(baseFinderFeed.getFeedObject().getId());
            sb6.append(", pos:");
            sb6.append(iX);
            m2.j(this.f116332x, sb6.toString(), null);
            Intent intent2 = new Intent();
            intent2.putExtra("history_tab_type", this.f116330v);
            BaseFeedLoader.saveCache$default(u().f103191e, intent2, iX, null, 4, null);
            fzVar.c(mMActivity, intent2);
            x.e(intent2, view, 0L, false, false, u.ya(u.f441242d, getRecyclerView(), baseFinderFeed.getFeedObject().getId(), u().f103191e.getDataListJustForAdapter(), null, 8, null), 14, null);
            j0 j0Var = (j0) bv4.n0.c(j0.class);
            Context context = view.getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            j0Var.getClass();
            intent2.setClass(activity, FinderSelfHistoryTimeLineUI.class);
            fzVar.c(activity, intent2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPlayHistoryTimelineUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            a.f(activity, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPlayHistoryTimelineUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            Fragment fragment = this.f116331w;
            o.g(fragment, "fragment");
            al2 al2VarJ3 = ((jz) z.f207384a.b(fragment).a(jz.class)).J3();
            m mVarC = bv4.n0.c(f3.class);
            o.f(mVarC, "getService(...)");
            long itemId = j5Var.getItemId();
            RecyclerView recyclerView = this.f101166n.getRecyclerView();
            String string2 = ((BaseFinderFeed) j5Var).getUdfKv().toString();
            o.f(string2, "toString(...)");
            f3.vb((f3) mVarC, al2VarJ3, itemId, recyclerView, 0, string2, 0L, null, 104, null);
            i0.f230361a.b(al2VarJ3, j5Var, 18);
        }

        @Override // com.tencent.mm.plugin.finder.feed.j1
        public void E(c2 adapter, final View view, int i16) throws Resources.NotFoundException {
            o.g(adapter, "adapter");
            o.g(view, "view");
            int iX = i16 - ((n0) adapter).X();
            if (iX < 0 || iX >= u().f103191e.getSize()) {
                return;
            }
            final j5 j5Var = (j5) u().f103191e.getDataListJustForAdapter().get(iX);
            if ((j5Var instanceof r1) || (j5Var instanceof c0)) {
                r rVar = new r(view.getContext(), view);
                rVar.C = true;
                rVar.f316751y = new n4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract$PlayHistoryViewCallback$onGridItemLongClick$1
                    @Override // tw4.n4
                    public final void a(g4 g4Var, View view2, ContextMenu.ContextMenuInfo contextMenuInfo) {
                        g4Var.c(0, 6, 0, view.getContext().getResources().getString(R.string.map), R.raw.icons_filled_delete);
                    }
                };
                rVar.f316750x = new t4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract$PlayHistoryViewCallback$onGridItemLongClick$2
                    @Override // tw4.t4
                    public final void onMMMenuItemSelected(MenuItem menuItem, int i17) {
                        f0 f0Var;
                        final FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback = this.f116343d;
                        if (menuItem != null) {
                            if (menuItem.getItemId() == 6) {
                                playHistoryViewCallback.getClass();
                                MMActivity mMActivity = playHistoryViewCallback.f101159d;
                                i1 i1Var = new i1((Context) mMActivity, 1, true);
                                i1Var.q(mMActivity.getResources().getString(R.string.maq), 17, 0);
                                i1Var.f198461i = new o4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract$PlayHistoryViewCallback$handleDelete$1
                                    @Override // tw4.o4
                                    public final void onCreateMMMenu(g4 g4Var) {
                                        if (g4Var.z()) {
                                            g4Var.d(4, Color.parseColor("#FA5151"), playHistoryViewCallback.f101159d.getResources().getString(R.string.map));
                                        }
                                    }
                                };
                                final j5 j5Var2 = j5Var;
                                i1Var.f198469q = new t4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract$PlayHistoryViewCallback$handleDelete$2
                                    @Override // tw4.t4
                                    public final void onMMMenuItemSelected(MenuItem menuItem2, int i18) {
                                        if (menuItem2.getItemId() == 4) {
                                            ((f5) bv4.n0.c(f5.class)).getClass();
                                            b32.r rVar2 = b32.r.f11603a;
                                            LinkedList linkedList = new LinkedList();
                                            final j5 j5Var3 = j5Var2;
                                            if (j5Var3 instanceof r1) {
                                                linkedList.add(Long.valueOf(j5Var3.getItemId()));
                                            }
                                            LinkedList linkedList2 = new LinkedList();
                                            if (j5Var3 instanceof c0) {
                                                linkedList2.add(Long.valueOf(j5Var3.getItemId()));
                                            }
                                            final FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback2 = playHistoryViewCallback;
                                            rVar2.d(3, linkedList, linkedList2, new xa() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract$PlayHistoryViewCallback$handleDelete$2.3
                                                /* JADX WARN: Multi-variable type inference failed */
                                                /* JADX WARN: Removed duplicated region for block: B:31:0x00cf  */
                                                @Override // pp2.xa
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                                                */
                                                public void i5(java.lang.Object r14, wq4.ns0 r15) {
                                                    /*
                                                        Method dump skipped, instructions count: 382
                                                        To view this dump change 'Code comments level' option to 'DEBUG'
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract$PlayHistoryViewCallback$handleDelete$2.AnonymousClass3.i5(java.lang.Object, wq4.ns0):void");
                                                }
                                            });
                                        }
                                    }
                                };
                                i1Var.u();
                            }
                            f0Var = f0.f319900a;
                        } else {
                            f0Var = null;
                        }
                        if (f0Var == null) {
                            m2.e(playHistoryViewCallback.f116332x, "[OnMMMenuItemSelectedListener] item = null!!", null);
                        }
                    }
                };
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                rVar.n(iArr[0] + (view.getWidth() / 2), iArr[1]);
                MMActivity context = this.f101159d;
                o.g(context, "context");
                jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                v vVar = (v) bv4.n0.c(v.class);
                l[] lVarArr = new l[5];
                lVarArr[0] = new l("expose_type", 0);
                lVarArr[1] = new l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
                lVarArr[2] = new l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
                lVarArr[3] = new l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
                lVarArr[4] = new l("feed_id", ah0.v.t(j5Var.getItemId()));
                ((kq1.a) vVar).gc("recently_browse_feed_delete", "view_exp", c1.j(lVarArr), 1, false);
            }
        }

        @Override // com.tencent.mm.plugin.finder.feed.j1
        public void F() {
        }

        @Override // com.tencent.mm.plugin.finder.feed.j1
        public boolean L() {
            return !(this instanceof ua);
        }

        public final void Q() {
            boolean zIsEmpty = u().f103191e.getDataListJustForAdapter().isEmpty();
            View view = null;
            MMActivity mMActivity = this.f101159d;
            if (!zIsEmpty) {
                wa waVarF = mMActivity.getController().F(0);
                if (waVarF != null) {
                    View view2 = waVarF.f197818k;
                    if (view2 != null) {
                        view = view2;
                    } else {
                        View view3 = waVarF.f197817j;
                        if (view3 != null) {
                            view = view3;
                        }
                    }
                }
                if (view == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view4 = view;
                a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryViewCallback", "refreshTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view4, "com/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryViewCallback", "refreshTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            j1 j1Var = u().f103192f;
            if (j1Var != null) {
                j1Var.O();
            }
            FrameLayout frameLayout = this.f116333y;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            getRecyclerView().U0(this.A);
            wa waVarF2 = mMActivity.getController().F(0);
            if (waVarF2 != null) {
                View view5 = waVarF2.f197818k;
                if (view5 != null) {
                    view = view5;
                } else {
                    View view6 = waVarF2.f197817j;
                    if (view6 != null) {
                        view = view6;
                    }
                }
            }
            if (view == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            View view7 = view;
            a.d(view7, arrayList2.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryViewCallback", "refreshTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view7, "com/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryViewCallback", "refreshTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f101159d;
        }

        @Override // com.tencent.mm.plugin.finder.feed.j1
        public void n(ArrayList data) {
            n nVarM3;
            n nVarM32;
            o.g(data, "data");
            super.n(data);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f101166n;
            MMActivity context = this.f101159d;
            View viewInflate = ad.b(context).inflate(R.layout.dp9, (ViewGroup) null);
            o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayout.setLoadMoreFooter(viewInflate);
            o.g(context, "activity");
            jz jzVar = (jz) z.f207384a.a(context).e(jz.class);
            if (jzVar != null && (nVarM32 = jzVar.M3(-1)) != null) {
                nVarM32.d(getRecyclerView());
            }
            o.g(context, "context");
            jz jzVar2 = (jz) z.f207384a.a(context).a(jz.class);
            al2 al2VarJ3 = jzVar2 != null ? jzVar2.J3() : null;
            v vVar = (v) bv4.n0.c(v.class);
            l[] lVarArr = new l[3];
            lVarArr[0] = new l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
            lVarArr[1] = new l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
            lVarArr[2] = new l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            ((kq1.a) vVar).gc("recently_browse_search", "view_exp", c1.j(lVarArr), 1, false);
            new r(context);
            View viewV = v();
            this.f116333y = viewV != null ? (FrameLayout) viewV.findViewById(R.id.q0n) : null;
            View viewV2 = v();
            this.f116334z = viewV2 != null ? (TextView) viewV2.findViewById(R.id.q0s) : null;
            Fragment fragment = this.f116331w;
            o.g(fragment, "fragment");
            jz jzVar3 = (jz) z.f207384a.b(fragment).e(jz.class);
            if (jzVar3 == null || (nVarM3 = jzVar3.M3(-1)) == null) {
                return;
            }
            nVarM3.d(getRecyclerView());
        }

        @Override // com.tencent.mm.plugin.finder.feed.j1
        public String o(q3 reason) {
            o.g(reason, "reason");
            return null;
        }

        @Override // com.tencent.mm.plugin.finder.feed.j1
        public View p() {
            View viewV = v();
            if (viewV != null) {
                return viewV.findViewById(R.id.dg3);
            }
            return null;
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
            o.g(context, "context");
            return this.f101170r.d(context);
        }

        @Override // com.tencent.mm.plugin.finder.feed.j1
        public View v() {
            return this.f101159d.findViewById(R.id.tui);
        }

        @Override // com.tencent.mm.plugin.finder.feed.j1
        public CharSequence w(q3 reason) {
            o.g(reason, "reason");
            return null;
        }
    }

    private FinderSelfHistoryContract() {
    }

    public final String a(long j16) {
        int iB = new GregorianCalendar().get(6) - b(j16);
        if (iB == 0) {
            String string = a3.f181960a.getString(R.string.fd_);
            o.d(string);
            return string;
        }
        if (iB == 1) {
            String string2 = a3.f181960a.getString(R.string.fdi);
            o.d(string2);
            return string2;
        }
        if (iB != 2) {
            return DateFormat.format(a3.j(R.string.fc2), j16).toString();
        }
        String string3 = a3.f181960a.getString(R.string.fd2);
        o.d(string3);
        return string3;
    }

    public final int b(long j16) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j16));
        return calendar.get(6);
    }
}
