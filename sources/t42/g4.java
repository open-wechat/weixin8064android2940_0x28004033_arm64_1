package t42;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.tencent.mm.autogen.events.FinderJumperDescTopLeftStateEvent;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dl.mb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.da;
import wq4.w26;

/* loaded from: classes2.dex */
public class g4 extends b52.h {
    public static final HashMap C = new HashMap();
    public AnimatorSet A;
    public int B;

    /* renamed from: v, reason: collision with root package name */
    public final String f360934v = "Finder.FeedJumperLabelObserver";

    /* renamed from: w, reason: collision with root package name */
    public b52.h f360935w;

    /* renamed from: x, reason: collision with root package name */
    public View f360936x;

    /* renamed from: y, reason: collision with root package name */
    public View f360937y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f360938z;

    public static /* synthetic */ void H(g4 g4Var, int i16, String str, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCurShowStyle");
        }
        if ((i17 & 2) != 0) {
            str = null;
        }
        g4Var.G(i16, str);
    }

    @Override // b52.h
    public void B(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.B(holder);
        AnimatorSet animatorSet = this.A;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.A = null;
        View view = this.f360937y;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "onViewRecycled", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "onViewRecycled", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "onViewRecycled", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "onViewRecycled", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view2 = this.f360936x;
        if (view2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "onViewRecycled", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "onViewRecycled", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "onViewRecycled", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "onViewRecycled", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
        }
        this.f360937y = null;
        this.f360936x = null;
        this.f360935w = null;
        this.f360938z = false;
        this.B = 0;
    }

    public final int F() {
        Integer num = (Integer) C.get(y42.i0.f429557v.a(this.f12657f, this.B));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final void G(int i16, String str) {
        Integer numValueOf = Integer.valueOf(i16);
        HashMap map = C;
        if (str == null) {
            str = y42.i0.f429557v.a(this.f12657f, this.B);
        }
        map.put(str, numValueOf);
        if (this.f12661m == 39) {
            sf2.m2.f355463f.a().g(this.f12657f, this.B, i16 == 19 ? sf2.f2.f355345g : sf2.f2.f355344f);
        }
    }

    @Override // b52.h
    public String j() {
        return this.f360934v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        Object next;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        LinkedList<w26> style = finderJumpInfo.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 19) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        da daVar = w26Var != null ? (da) w26Var.getCustom(27) : null;
        String string = daVar != null ? daVar.getString(0) : null;
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strK = k(string, t2Var.p(context, finderJumpInfo));
        return !(strK == null || strK.length() == 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02a9  */
    @Override // b52.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(com.tencent.mm.plugin.finder.model.BaseFinderFeed r34, c75.s0 r35, android.view.View r36, y42.l0 r37, java.lang.String r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.g4.p(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String):void");
    }

    @Override // b52.h
    public void q(c75.s0 holder, View jumpView, y42.l0 infoEx) {
        b52.h hVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        int iF = F();
        com.tencent.mm.sdk.platformtools.m2.j(this.f360934v, "[onClick], hashCode:" + hashCode() + " curShowStyle:" + iF, null);
        if (iF == 19) {
            super.q(holder, jumpView, infoEx);
        } else {
            if (iF < 0 || (hVar = this.f360935w) == null) {
                return;
            }
            hVar.q(holder, jumpView, infoEx);
        }
    }

    @Override // b52.h
    public void s() {
        int i16;
        float f16;
        boolean z16 = this.f360938z;
        String str = this.f360934v;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[transformView] hashCode:" + hashCode() + " transforming", null);
            return;
        }
        if (F() == 19) {
            y42.o0[] o0VarArr = y42.o0.f429658d;
            FinderJumperDescTopLeftStateEvent finderJumperDescTopLeftStateEvent = new FinderJumperDescTopLeftStateEvent();
            long j16 = this.f12657f;
            mb mbVar = finderJumperDescTopLeftStateEvent.f51628g;
            mbVar.f213582a = j16;
            mbVar.f213583b = 1;
            finderJumperDescTopLeftStateEvent.e();
            com.tencent.mm.sdk.platformtools.m2.j(str, "[transformView] hashCode:" + hashCode() + " current style is label", null);
            return;
        }
        View view = this.f360936x;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "transformView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "transformView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setPivotX(view.getMeasuredWidth());
            view.setPivotY(view.getMeasuredHeight());
            ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(250L);
            kotlin.jvm.internal.o.f(duration, "setDuration(...)");
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f).setDuration(450L);
            kotlin.jvm.internal.o.f(duration2, "setDuration(...)");
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f).setDuration(450L);
            i16 = 0;
            f16 = 1.0f;
            duration3.addListener(new f4(view, this, this.f12657f, this.B));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(duration, duration2, duration3);
            this.A = animatorSet;
            animatorSet.start();
        } else {
            i16 = 0;
            f16 = 1.0f;
        }
        View view2 = this.f360937y;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "transformView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(i16)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "transformView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(i16));
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "transformView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(i16)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/component/FeedJumperLabelObserver", "transformView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.animate().alpha(f16).setDuration(300L).setStartDelay(150L).start();
        }
        this.f360938z = true;
    }

    @Override // b52.h
    public void t(boolean z16, c75.s0 holder, View jumpView, y42.l0 infoEx) {
        b52.h hVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        int iF = F();
        com.tencent.mm.sdk.platformtools.m2.j(this.f360934v, "[onExposed], hashCode:" + hashCode() + " curShowStyle:" + iF, null);
        if (iF == 19) {
            super.t(z16, holder, jumpView, infoEx);
        } else {
            if (iF < 0 || (hVar = this.f360935w) == null) {
                return;
            }
            hVar.t(z16, holder, jumpView, infoEx);
        }
    }
}
