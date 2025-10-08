package s42;

import ah0.v;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ActivityToggleAnimEndEvent;
import com.tencent.mm.plugin.finder.feed.alpha.view.FinderFeedEnableAlphaLinearLayout;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import o32.g;
import oh5.n;
import pp2.b6;
import s42.b;
import s42.e;

/* loaded from: classes2.dex */
public final class e extends UIComponent implements b6 {

    /* renamed from: d, reason: collision with root package name */
    public s0 f351774d;

    /* renamed from: e, reason: collision with root package name */
    public q2 f351775e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public final void B3(View view, List list) {
        if (view instanceof f) {
            list.add(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                o.d(childAt);
                B3(childAt, list);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C3(View view, List list) {
        if ((view instanceof f) && ((FinderFeedEnableAlphaLinearLayout) ((f) view)).f100414e) {
            list.add(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                o.d(childAt);
                C3(childAt, list);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D3() {
        View view;
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((g) ((n) a20.Q7).getValue()).p()).booleanValue()) {
            ArrayList<View> arrayList = null;
            m2.j("FinderFeedAlphaManagerUIC", "dismissAlphaStatus", null);
            s0 s0Var = this.f351774d;
            if (s0Var != null && (view = s0Var.itemView) != null) {
                arrayList = new ArrayList();
                B3(view, arrayList);
            }
            if (arrayList != null) {
                for (View view2 : arrayList) {
                    if (view2 instanceof f) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(Float.valueOf(1.0f));
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "dismissAlphaStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "dismissAlphaStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        ((f) view2).setAlphaClickable(true);
                    }
                }
            }
        }
    }

    public final Rect E3(View view) {
        o.g(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        return new Rect(i16, iArr[1], view.getWidth() + i16, iArr[1] + view.getHeight());
    }

    public final void F3(Rect rect, String from) {
        o.g(rect, "<this>");
        o.g(from, "from");
        m2.j("FinderFeedAlphaManagerUIC", "rect: " + from + ", left: " + rect.left + ", right: " + rect.right + ", top: " + rect.top + ", bottom: " + rect.bottom, null);
    }

    public final void G3() {
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((g) ((n) a20.Q7).getValue()).p()).booleanValue()) {
            q2 q2Var = this.f351775e;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.f351775e = d05.e.launchUI$default(this, null, null, new d(this, null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I3(int i16) {
        s0 s0Var = this.f351774d;
        View viewN = s0Var != null ? s0Var.n(R.id.ghd) : null;
        if (viewN == null) {
            return;
        }
        Object parent = viewN.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.f41053ee3);
        int childCount = viewGroup.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = viewGroup.getChildAt(i17);
            if (childAt.getId() != R.id.r8c) {
                if (i16 != 0) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList);
                    ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                } else if (childAt instanceof f) {
                    float f100415f = ((f) childAt).getF100415f();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Float.valueOf(f100415f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(childAt, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList3);
                    ie0.a.d(childAt, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList3.get(0)).floatValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
        }
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R.id.qma);
        int childCount2 = viewGroup2.getChildCount();
        for (int i18 = 0; i18 < childCount2; i18++) {
            View childAt2 = viewGroup2.getChildAt(i18);
            if (childAt2.getId() == R.id.f41407qk3) {
                m2.j("FinderFeedNewSeekBarLayout", "finder_new_seek_bar_layout alpha: " + childAt2.getAlpha() + ", visibility: " + childAt2.getVisibility() + ", parentAlpha: " + viewGroup2.getAlpha(), null);
            } else if (i16 != 0) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList4);
                ie0.a.d(childAt2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                childAt2.setAlpha(((Float) arrayList4.get(0)).floatValue());
                ie0.a.f(childAt2, "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else if (childAt2 instanceof f) {
                float f100415f2 = ((f) childAt2).getF100415f();
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(Float.valueOf(f100415f2));
                Collections.reverse(arrayList5);
                ie0.a.d(childAt2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                childAt2.setAlpha(((Float) arrayList5.get(0)).floatValue());
                ie0.a.f(childAt2, "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList6);
                ie0.a.d(childAt2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                childAt2.setAlpha(((Float) arrayList6.get(0)).floatValue());
                ie0.a.f(childAt2, "com/tencent/mm/plugin/finder/feed/alpha/FinderFeedAlphaManagerUIC", "setAlphaForSeekStatusChange", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        ViewGroup viewGroup3 = (ViewGroup) view.findViewById(R.id.g1y);
        if (i16 == 0) {
            viewGroup3.setAlpha(1.0f);
        } else {
            viewGroup3.setAlpha(0.0f);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        final AppCompatActivity activity = getActivity();
        new IListener<ActivityToggleAnimEndEvent>(activity) { // from class: com.tencent.mm.plugin.finder.feed.alpha.FinderFeedAlphaManagerUIC$onCreateAfter$1
            {
                this.__eventId = 2063121603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ActivityToggleAnimEndEvent event = (ActivityToggleAnimEndEvent) iEvent;
                o.g(event, "event");
                e eVar = this.f100412d;
                if (eVar.getActivity().hashCode() != event.f51313g.f212876a) {
                    return false;
                }
                m2.j("FinderFeedAlphaManagerUIC", "ActivityToggleAnimEndEvent: notify setAlphaForOcrBox", null);
                v.V(new b(eVar));
                return false;
            }
        }.alive();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
    }
}
