package com.tencent.mm.plugin.finder.search;

import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import pp2.qa;

/* loaded from: classes2.dex */
public final class a2 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118176d;

    public a2(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118176d = finderFeedSearchUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            int i17 = FinderFeedSearchUI.J1;
            FinderFeedSearchUI finderFeedSearchUI = this.f118176d;
            if (!finderFeedSearchUI.Y6()) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                int iW = linearLayoutManager.w();
                int iY = linearLayoutManager.y();
                if (finderFeedSearchUI.E1) {
                    iW = iY;
                }
                if (iW != -1 && itemCount - iW <= 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "startPreloadNextHotWord currentPos:" + iW + " itemCount:" + itemCount, null);
                    int i18 = finderFeedSearchUI.f118107u;
                    finderFeedSearchUI.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "startPreloadNextHotWord  continueFlag\uff1a" + i18, null);
                    if (i18 == 1) {
                        String str = finderFeedSearchUI.f118103s;
                        if (str != null) {
                            finderFeedSearchUI.n7(str, true);
                        }
                    } else if (finderFeedSearchUI.m7(true)) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "start Preload SearchNextHot loading", null);
                    } else if (finderFeedSearchUI.f118109v == 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "start preload SearchList loading", null);
                        if (!finderFeedSearchUI.X6(null, true)) {
                            finderFeedSearchUI.h7();
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "startPreloadNextHotWord nothing", null);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) throws Resources.NotFoundException {
        int i18;
        View view;
        int i19;
        boolean z16;
        boolean z17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int i26 = FinderFeedSearchUI.J1;
        FinderFeedSearchUI finderFeedSearchUI = this.f118176d;
        if (!finderFeedSearchUI.Y6()) {
            finderFeedSearchUI.getClass();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            finderFeedSearchUI.E1 = !((LinearLayoutManager) layoutManager).getF92972n() ? i17 < 0 : i16 < 0;
            finderFeedSearchUI.getClass();
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager2;
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.getItemCount();
            }
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            if (finderFeedSearchUI.E1) {
                i19 = iY - 1;
                i18 = iY + 1;
                androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(iY);
                view = h3VarO0 != null ? h3VarO0.itemView : null;
            } else {
                int i27 = iW + 1;
                i18 = iW - 1;
                androidx.recyclerview.widget.h3 h3VarO02 = recyclerView.o0(iW);
                view = h3VarO02 != null ? h3VarO02.itemView : null;
                i19 = i27;
                iY = iW;
            }
            if (view != null) {
                Iterator it = finderFeedSearchUI.I1.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z16 = false;
                        break;
                    }
                    View viewFindViewById = view.findViewById(((Number) it.next()).intValue());
                    if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
                        z16 = true;
                        break;
                    }
                }
                if (z16) {
                    boolean z18 = finderFeedSearchUI.E1;
                    String strB7 = finderFeedSearchUI.b7(i18);
                    if (z18) {
                        if (strB7 != null) {
                            WeImageView weImageView = (WeImageView) view.findViewById(R.id.me9);
                            if (weImageView != null) {
                                weImageView.setRotation(0.0f);
                            }
                            TextView textView = (TextView) view.findViewById(R.id.me_);
                            if (textView != null) {
                                textView.setText(view.getContext().getResources().getString(R.string.f2x, "\"" + strB7 + '\"'));
                            }
                        }
                    } else if (strB7 != null) {
                        WeImageView weImageView2 = (WeImageView) view.findViewById(R.id.me9);
                        if (weImageView2 != null) {
                            weImageView2.setRotation(180.0f);
                        }
                        TextView textView2 = (TextView) view.findViewById(R.id.me_);
                        if (textView2 != null) {
                            textView2.setText(view.getContext().getResources().getString(R.string.f2y, "\"" + strB7 + '\"'));
                        }
                    }
                } else {
                    boolean z19 = finderFeedSearchUI.E1;
                    Iterator it5 = finderFeedSearchUI.F1.entrySet().iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z17 = false;
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it5.next();
                        int iIntValue = ((Number) entry.getKey()).intValue();
                        if (i19 == iIntValue) {
                            z17 = true;
                            break;
                        }
                    }
                    if (z17) {
                        i19 = z19 ? i19 - 1 : i19 + 1;
                    }
                    String strB72 = finderFeedSearchUI.b7(i19);
                    String strB73 = finderFeedSearchUI.b7(iY);
                    if (!TextUtils.isEmpty(strB72) && !TextUtils.isEmpty(strB73) && !TextUtils.equals(strB72, strB73) && !TextUtils.equals(finderFeedSearchUI.H1, strB73)) {
                        Rect rect = new Rect();
                        view.getGlobalVisibleRect(rect);
                        if (((double) rect.height()) > ((double) view.getHeight()) * 0.5d) {
                            FTSSearchView fTSSearchView = finderFeedSearchUI.f118099q;
                            if (fTSSearchView == null) {
                                kotlin.jvm.internal.o.o("searchView");
                                throw null;
                            }
                            String string = fTSSearchView.getContext().getResources().getString(R.string.f2v, "\"" + strB73 + '\"');
                            kotlin.jvm.internal.o.f(string, "getString(...)");
                            finderFeedSearchUI.j7(string);
                            view.performHapticFeedback(0, 3);
                            t4 t4Var = finderFeedSearchUI.T;
                            if (t4Var == null) {
                                kotlin.jvm.internal.o.o("searchSuggestionManager");
                                throw null;
                            }
                            t4Var.f118440l = strB73 == null ? "" : strB73;
                            FTSSearchView fTSSearchView2 = finderFeedSearchUI.f118099q;
                            if (fTSSearchView2 == null) {
                                kotlin.jvm.internal.o.o("searchView");
                                throw null;
                            }
                            fTSSearchView2.getFtsEditText().p(strB73, null, true);
                            FTSSearchView fTSSearchView3 = finderFeedSearchUI.f118099q;
                            if (fTSSearchView3 == null) {
                                kotlin.jvm.internal.o.o("searchView");
                                throw null;
                            }
                            String string2 = fTSSearchView3.getContext().getResources().getString(R.string.f2v, "\"" + strB73 + '\"');
                            kotlin.jvm.internal.o.f(string2, "getString(...)");
                            finderFeedSearchUI.j7(string2);
                            if (strB73 == null) {
                                strB73 = "";
                            }
                            finderFeedSearchUI.H1 = strB73;
                            finderFeedSearchUI.d7(strB73);
                        }
                    }
                }
            }
        }
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.K3((qa) mVarC, recyclerView, yc2.u1.f434586f, "6", yc2.w.f434642d, 0, 0L, 0, 112, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
