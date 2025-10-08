package p62;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import qb2.ee;

/* loaded from: classes3.dex */
public final class w8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x8 f325203d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(x8 x8Var) {
        super(1);
        this.f325203d = x8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l lVar;
        int iIntValue = ((Number) obj).intValue();
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveVisitorMusicSingSongPresenter", "showMusic loadMoreData incrementNum:" + iIntValue + '!', null);
        boolean z16 = false;
        x8 x8Var = this.f325203d;
        if (iIntValue <= 0) {
            ib ibVar = x8Var.f325226h;
            if (ibVar != null) {
                e9 e9Var = (e9) ibVar;
                View view = e9Var.f324727m;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                TextView textView = e9Var.f324730p;
                if (textView != null) {
                    textView.setText(e9Var.f324721d.getContext().getResources().getString(R.string.eiv));
                }
                TextView textView2 = e9Var.f324730p;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                FrameLayout frameLayout = e9Var.f324731q;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                WxRecyclerView wxRecyclerView = e9Var.f324733s;
                if (wxRecyclerView != null) {
                    wxRecyclerView.setVisibility(0);
                }
                View view2 = e9Var.f324734t;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ProgressBar progressBar = e9Var.f324732r;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                LiveBottomSheetPanel liveBottomSheetPanel = e9Var.f324728n;
                if (liveBottomSheetPanel != null && !liveBottomSheetPanel.isShowing) {
                    z16 = true;
                }
                if (z16 && liveBottomSheetPanel != null) {
                    liveBottomSheetPanel.post(new b9(e9Var));
                }
            }
            od2.y8 y8Var = x8Var.f325227i;
            if (y8Var != null) {
                y8Var.f318739f.clear();
                y8Var.notifyDataSetChanged();
            }
        } else {
            ib ibVar2 = x8Var.f325226h;
            if (ibVar2 != null) {
                e9 e9Var2 = (e9) ibVar2;
                int size = ((ArrayList) ((zd2.e6) x8Var.f325223e.a(zd2.e6.class)).f443751f.b()).size();
                com.tencent.mm.sdk.platformtools.m2.j(e9Var2.f324724g, "showMusicView size:" + size, null);
                View view3 = e9Var2.f324727m;
                if (view3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                FrameLayout frameLayout2 = e9Var2.f324731q;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                View view4 = e9Var2.f324734t;
                if (view4 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                WxRecyclerView wxRecyclerView2 = e9Var2.f324733s;
                if (wxRecyclerView2 != null) {
                    wxRecyclerView2.setVisibility(0);
                }
                ProgressBar progressBar2 = e9Var2.f324732r;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                }
                TextView textView3 = e9Var2.f324730p;
                if (textView3 != null) {
                    sj.a(textView3);
                }
                TextView textView4 = e9Var2.f324730p;
                if (textView4 != null) {
                    View view5 = e9Var2.f324721d;
                    textView4.setText(size > 0 ? view5.getContext().getResources().getString(R.string.eiu, String.valueOf(size)) : view5.getContext().getResources().getString(R.string.eiv));
                }
                TextView textView5 = e9Var2.f324730p;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                LiveBottomSheetPanel liveBottomSheetPanel2 = e9Var2.f324728n;
                if (((liveBottomSheetPanel2 == null || liveBottomSheetPanel2.isShowing) ? false : true) && liveBottomSheetPanel2 != null) {
                    liveBottomSheetPanel2.post(new d9(e9Var2));
                }
            }
            od2.y8 y8Var2 = x8Var.f325227i;
            if (y8Var2 != null) {
                LinkedList linkedList = y8Var2.f318739f;
                linkedList.clear();
                tb2.e eVar = y8Var2.f318737d;
                linkedList.addAll(((zd2.e6) eVar.a(zd2.e6.class)).f443751f.b());
                CharSequence charSequence = (CharSequence) ((zd2.e6) eVar.a(zd2.e6.class)).f443753h.getValue();
                if (!(charSequence == null || charSequence.length() == 0)) {
                    String str = (String) ((zd2.e6) eVar.a(zd2.e6.class)).f443753h.getValue();
                    if (str == null) {
                        str = "";
                    }
                    int i16 = 0;
                    for (Object obj2 : linkedList) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        if (kotlin.jvm.internal.o.b(((ee) obj2).f334311a, str) && (lVar = y8Var2.f318743m) != null) {
                            lVar.invoke(Integer.valueOf(i16));
                        }
                        i16 = i17;
                    }
                }
                ee eeVar = (ee) ph5.n0.X(linkedList);
                if (eeVar != null && eeVar.f334313c == 4) {
                    ((ee) linkedList.getFirst()).getClass();
                    y8Var2.f318744n = 1;
                } else {
                    y8Var2.f318744n = 0;
                }
                y8Var2.notifyDataSetChanged();
            }
        }
        return oh5.f0.f319900a;
    }
}
