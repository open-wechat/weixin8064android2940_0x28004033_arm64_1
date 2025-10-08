package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Collections;
import wq4.al2;

/* loaded from: classes2.dex */
public class d6 extends a6 {

    /* renamed from: e */
    public final oh5.g f116682e;

    /* renamed from: f */
    public final boolean f116683f;

    /* renamed from: g */
    public final jz f116684g;

    /* renamed from: h */
    public final al2 f116685h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116682e = oh5.h.a(new c6(this));
        this.f116683f = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        Fragment parentFragment = fragment.getParentFragment();
        jz jzVar = parentFragment != null ? (jz) d05.z.f207384a.b(parentFragment).a(jz.class) : null;
        if (jzVar == null) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(jz.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            jzVar = (jz) c1VarA;
        }
        this.f116684g = jzVar;
        this.f116685h = jzVar.J3();
    }

    public static /* synthetic */ void handleLoadState$default(d6 d6Var, FinderProfileFeedLoader.State state, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleLoadState");
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        d6Var.handleLoadState(state, str);
    }

    public void doRefreshRequest() {
    }

    public al2 getContextObj() {
        return this.f116685h;
    }

    public String getFromUser() {
        return (String) ((oh5.n) this.f116682e).getValue();
    }

    public boolean getHasFinderEntry() {
        return this.f116683f;
    }

    public b32.s1 getProfileContact() {
        return b32.h.f11556a.b(getUsername());
    }

    public String getUsername() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final void handleLoadState(FinderProfileFeedLoader.State state, String str) {
        View viewInflate;
        kotlin.jvm.internal.o.g(state, "state");
        Fragment fragment = getFragment();
        if (fragment == null) {
            return;
        }
        View view = fragment.getView();
        if (view == null || (viewInflate = view.findViewById(R.id.rao)) == null) {
            LayoutInflater layoutInflaterB = com.tencent.mm.ui.ad.b(getContext());
            View view2 = fragment.getView();
            viewInflate = layoutInflaterB.inflate(R.layout.doy, view2 instanceof ViewGroup ? (ViewGroup) view2 : null);
        }
        TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.oao) : null;
        if (str != null && textView != null) {
            textView.setText(str);
        }
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.oav) : null;
        View viewFindViewById2 = viewInflate != null ? viewInflate.findViewById(R.id.oai) : null;
        int i16 = b6.f116619a[state.ordinal()];
        if (i16 == 1) {
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (i16 == 2) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (viewFindViewById != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 == 3) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (viewFindViewById != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 != 4) {
            return;
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (viewFindViewById != null) {
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById, arrayList7.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById2 == null) {
            return;
        }
        ArrayList arrayList8 = new ArrayList();
        ThreadLocal threadLocal8 = je0.c.f279565a;
        arrayList8.add(8);
        Collections.reverse(arrayList8);
        ie0.a.d(viewFindViewById2, arrayList8.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFragmentUIC", "handleLoadState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public boolean isSelf() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public boolean isSelfFlag() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelfFlag();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        int i16 = this.f116684g.f126844u;
        if (i16 == 1 || i16 == 2 || i16 == 14 || i16 == 15) {
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(1278L, 15L, 1L, false);
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            String fromUser = getFromUser();
            if (fromUser == null) {
                fromUser = "";
            }
            String username = getUsername();
            kotlin.jvm.internal.o.d(username);
            f3Var.getClass();
            String str = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ',' + i16 + ",2," + fromUser + ",0," + username;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReportLogic", "18944 " + str, null);
            fVar.kvStat(18944, str);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        doRefreshRequest();
    }
}
