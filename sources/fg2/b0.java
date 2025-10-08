package fg2;

import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import sf2.f1;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f229047d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(i0 i0Var) {
        super(1);
        this.f229047d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        int iIntValue = ((Number) obj).intValue();
        i0 i0Var = this.f229047d;
        m2.j(i0Var.t(), "invokeOnTouchMoveCallback pos:" + iIntValue, null);
        RecyclerView recyclerView = i0Var.f229073b;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
            View viewFindViewByPosition = ((FinderStaggeredGridLayoutManager) layoutManager).findViewByPosition(iIntValue);
            if (viewFindViewByPosition != null) {
                if (i0Var.f229075d && !i0Var.A) {
                    c75.c cVar = (c75.c) i0Var.f229074c.get(iIntValue - i0Var.s());
                    if (cVar instanceof f1) {
                        jp1 liveInfo = ((f1) cVar).getFeedObject().getFeedObject().getLiveInfo();
                        z16 = !(liveInfo != null && liveInfo.getInteger(2) == 1);
                    } else {
                        z16 = false;
                    }
                    if (!z16) {
                        KeyEvent.Callback callbackFindViewWithTag = viewFindViewByPosition.findViewWithTag("nearby-live-preview-view-tag");
                        dc5.f fVar = callbackFindViewWithTag instanceof dc5.f ? (dc5.f) callbackFindViewWithTag : null;
                        if ((fVar != null ? fVar.getF122970m() : true) && !gp.b.p()) {
                            t0 t0Var = new t0(viewFindViewByPosition, iIntValue, i0Var.A(iIntValue));
                            View view = t0Var.f229170b;
                            if (view != null) {
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(0);
                                Collections.reverse(arrayList);
                                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                                ie0.a.f(view, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                            boolean z17 = t0Var.f229169a;
                            View view2 = t0Var.f229171c;
                            View view3 = t0Var.f229174f;
                            if (z17) {
                                if (view2 != null) {
                                    ArrayList arrayList2 = new ArrayList();
                                    ThreadLocal threadLocal2 = je0.c.f279565a;
                                    arrayList2.add(0);
                                    Collections.reverse(arrayList2);
                                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                }
                                View view4 = t0Var.f229172d;
                                ArrayList arrayList3 = new ArrayList();
                                ThreadLocal threadLocal3 = je0.c.f279565a;
                                arrayList3.add(0);
                                Collections.reverse(arrayList3);
                                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                                ie0.a.f(view4, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                boolean zA = t0Var.a();
                                View view5 = t0Var.f229173e;
                                if (zA) {
                                    if (view5 != null) {
                                        ArrayList arrayList4 = new ArrayList();
                                        arrayList4.add(0);
                                        Collections.reverse(arrayList4);
                                        ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                                        ie0.a.f(view5, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    }
                                } else if (view5 != null) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.add(8);
                                    Collections.reverse(arrayList5);
                                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                                    ie0.a.f(view5, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                }
                                if (view3 != null) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.add(8);
                                    Collections.reverse(arrayList6);
                                    ie0.a.d(view3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    view3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                }
                            } else {
                                if (view3 != null) {
                                    ArrayList arrayList7 = new ArrayList();
                                    ThreadLocal threadLocal4 = je0.c.f279565a;
                                    arrayList7.add(0);
                                    Collections.reverse(arrayList7);
                                    ie0.a.d(view3, arrayList7.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    view3.setVisibility(((Integer) arrayList7.get(0)).intValue());
                                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                }
                                View view6 = t0Var.f229175g;
                                if (view6 != null) {
                                    ArrayList arrayList8 = new ArrayList();
                                    ThreadLocal threadLocal5 = je0.c.f279565a;
                                    arrayList8.add(0);
                                    Collections.reverse(arrayList8);
                                    ie0.a.d(view6, arrayList8.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    view6.setVisibility(((Integer) arrayList8.get(0)).intValue());
                                    ie0.a.f(view6, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                }
                                boolean zA2 = t0Var.a();
                                View view7 = t0Var.f229176h;
                                if (zA2) {
                                    if (view7 != null) {
                                        ArrayList arrayList9 = new ArrayList();
                                        ThreadLocal threadLocal6 = je0.c.f279565a;
                                        arrayList9.add(0);
                                        Collections.reverse(arrayList9);
                                        ie0.a.d(view7, arrayList9.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        view7.setVisibility(((Integer) arrayList9.get(0)).intValue());
                                        ie0.a.f(view7, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    }
                                } else if (view7 != null) {
                                    ArrayList arrayList10 = new ArrayList();
                                    ThreadLocal threadLocal7 = je0.c.f279565a;
                                    arrayList10.add(8);
                                    Collections.reverse(arrayList10);
                                    ie0.a.d(view7, arrayList10.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    view7.setVisibility(((Integer) arrayList10.get(0)).intValue());
                                    ie0.a.f(view7, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                }
                                if (view2 != null) {
                                    ArrayList arrayList11 = new ArrayList();
                                    ThreadLocal threadLocal8 = je0.c.f279565a;
                                    arrayList11.add(8);
                                    Collections.reverse(arrayList11);
                                    ie0.a.d(view2, arrayList11.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    view2.setVisibility(((Integer) arrayList11.get(0)).intValue());
                                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "showAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                }
                            }
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
