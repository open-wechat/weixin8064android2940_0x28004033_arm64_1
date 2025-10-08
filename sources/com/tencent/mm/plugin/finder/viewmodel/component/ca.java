package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ca extends ha0 implements pp2.m5 {

    /* renamed from: e, reason: collision with root package name */
    public final sf2.c f125961e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f125962f;

    /* renamed from: g, reason: collision with root package name */
    public long f125963g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f125964h;

    /* renamed from: i, reason: collision with root package name */
    public FinderCommentInfo f125965i;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference f125966m;

    /* renamed from: n, reason: collision with root package name */
    public View f125967n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f125968o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f125969p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f125970q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f125971r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125961e = sf2.c.f355280i;
        this.f125962f = oh5.h.a(p9.f127362d);
        this.f125968o = oh5.h.a(q9.f127491d);
        this.f125969p = oh5.h.a(ba.f125851d);
        this.f125970q = true;
        this.f125971r = oh5.h.a(new t9(this, activity));
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public View B3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.W().p()).booleanValue()) {
            return holder.n(R.id.swl);
        }
        View viewN = holder.n(R.id.swl);
        if (viewN != null) {
            return viewN;
        }
        try {
            ViewStub viewStub = (ViewStub) holder.n(R.id.swm);
            return viewStub != null ? viewStub.inflate() : null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.DescCommentContentUIC", e16, "", new Object[0]);
            return viewN;
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public sf2.c C3() {
        return this.f125961e;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void D3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        S3("hide");
        R3("hide");
        F3(holder);
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed != null) {
            P3().add(Long.valueOf(baseFinderFeed.getItemId()));
            O3().e(Long.valueOf(baseFinderFeed.getItemId()));
        }
        this.f125965i = null;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void F3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.F3(holder);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", "hideWithAnimation", null);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void G3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.W().p()).booleanValue() || holder.n(R.id.swl) != null) {
            super.G3(holder);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", "hideWithoutAnimate", null);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public boolean I3(c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean zBooleanValue = ((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.W().p()).booleanValue();
        oh5.g gVar = this.f125969p;
        if (!zBooleanValue) {
            Object obj = holder.f20435i;
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            if (baseFinderFeed == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", "isNeedShow false, feedId is null!", null);
                return false;
            }
            long itemId = baseFinderFeed.getItemId();
            boolean zContains = P3().contains(Long.valueOf(itemId));
            LinkedList linkedList = (LinkedList) O3().b(Long.valueOf(itemId));
            if ((linkedList == null || linkedList.isEmpty()) && !zContains) {
                return false;
            }
            View viewB3 = B3(holder);
            boolean zContains2 = ((LinkedList) ((oh5.n) gVar).getValue()).contains(Long.valueOf(itemId));
            StringBuilder sb6 = new StringBuilder("isNeedShow has contentView=");
            sb6.append(viewB3 != null);
            sb6.append(",commentList size=");
            sb6.append(linkedList != null ? linkedList.size() : 0);
            sb6.append(",videoCompleted=");
            sb6.append(zContains2);
            sb6.append(",haveDisplayed=");
            sb6.append(zContains);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", sb6.toString(), null);
            return viewB3 != null && zContains2;
        }
        Object obj2 = holder.f20435i;
        BaseFinderFeed baseFinderFeed2 = obj2 instanceof BaseFinderFeed ? (BaseFinderFeed) obj2 : null;
        if (baseFinderFeed2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", "isNeedShow false, feedId is null!", null);
            return false;
        }
        long itemId2 = baseFinderFeed2.getItemId();
        boolean zContains3 = P3().contains(Long.valueOf(itemId2));
        LinkedList linkedList2 = (LinkedList) O3().b(Long.valueOf(itemId2));
        if ((linkedList2 == null || linkedList2.isEmpty()) && !zContains3) {
            return false;
        }
        boolean zContains4 = ((LinkedList) ((oh5.n) gVar).getValue()).contains(Long.valueOf(itemId2));
        if (!zContains4) {
            StringBuilder sb7 = new StringBuilder("isNeedShow,commentList size=");
            sb7.append(linkedList2 != null ? linkedList2.size() : 0);
            sb7.append(",videoCompleted=");
            sb7.append(zContains4);
            sb7.append(",haveDisplayed=");
            sb7.append(zContains3);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", sb7.toString(), null);
            return false;
        }
        View viewB32 = B3(holder);
        StringBuilder sb8 = new StringBuilder("isNeedShow has contentView=");
        sb8.append(viewB32 != null);
        sb8.append(",commentList size=");
        sb8.append(linkedList2 != null ? linkedList2.size() : 0);
        sb8.append(",videoCompleted=");
        sb8.append(zContains4);
        sb8.append(",haveDisplayed=");
        sb8.append(zContains3);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", sb8.toString(), null);
        return viewB32 != null;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public boolean K3(sf2.c type) {
        kotlin.jvm.internal.o.g(type, "type");
        return type != sf2.c.f355275d;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void L3(c75.s0 holder) throws Resources.NotFoundException {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(holder, "holder");
        R3("show");
        S3("show");
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return;
        }
        long itemId = baseFinderFeed.getItemId();
        this.f125963g = itemId;
        LinkedList linkedList = (LinkedList) O3().b(Long.valueOf(itemId));
        this.f125964h = linkedList;
        this.f125970q = true;
        if (linkedList != null) {
            FinderCommentInfo finderCommentInfo = (FinderCommentInfo) ph5.n0.X(linkedList);
            this.f125965i = finderCommentInfo;
            View viewB3 = B3(holder);
            if (finderCommentInfo != null && viewB3 != null) {
                this.f125967n = viewB3;
                V3("show", finderCommentInfo, viewB3);
                viewB3.setOnClickListener(new w9(finderCommentInfo, this, viewB3, holder, baseFinderFeed));
                this.f125966m = new WeakReference(holder);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewB3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC", "show", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewB3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC", "show", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList3);
                ie0.a.d(viewB3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC", "show", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewB3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC", "show", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ((rd5.t0) rd5.t0.f344539d).B(new x9(this, holder));
            }
        }
        StringBuilder sb6 = new StringBuilder("show feedId=");
        sb6.append(ah0.v.t(itemId));
        sb6.append(",commentList=");
        LinkedList linkedList2 = this.f125964h;
        if (linkedList2 != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList2, 10));
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                arrayList.add(ah0.v.t(((FinderCommentInfo) it.next()).getCommentId()));
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        sb6.append(",emojiDescCommentMap contain feedId=");
        sb6.append(O3().f181998b.containsKey(Long.valueOf(itemId)));
        sb6.append(",displayFeedIdList=");
        LinkedList linkedListP3 = P3();
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(linkedListP3, 10));
        Iterator it5 = linkedListP3.iterator();
        while (it5.hasNext()) {
            arrayList4.add(ah0.v.t(((Number) it5.next()).longValue()));
        }
        sb6.append(arrayList4);
        com.tencent.mm.sdk.platformtools.m2.s("Finder.DescCommentContentUIC", sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void M3(boolean z16, c75.s0 holder) {
        Boolean bool;
        float f16;
        int i16;
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewB3 = B3(holder);
        if (viewB3 == null) {
            return;
        }
        FinderEmojiView finderEmojiView = (FinderEmojiView) viewB3.findViewById(R.id.det);
        N3(holder);
        float x16 = viewB3.getX();
        float y16 = viewB3.getY();
        viewB3.setScaleX(0.0f);
        viewB3.setScaleY(0.0f);
        viewB3.setPivotX(viewB3.getWidth());
        viewB3.setPivotY(viewB3.getHeight());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC", "showWithAnimation", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewB3.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC", "showWithAnimation", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewB3, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewB3, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewB3, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        Object tag = viewB3.getTag();
        Boolean bool2 = tag instanceof Boolean ? (Boolean) tag : null;
        StringBuilder sb6 = new StringBuilder("showEmojiDescWithAnimation");
        View viewN = holder.n(R.id.h6c);
        View viewN2 = holder.n(R.id.avl);
        if (kotlin.jvm.internal.o.b(bool2, Boolean.TRUE) || !this.f125970q || viewN == null || viewN2 == null) {
            bool = bool2;
            f16 = y16;
            i16 = 0;
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        } else {
            int[] iArr = new int[2];
            viewN2.getLocationInWindow(iArr);
            int height = iArr[1] + viewN2.getHeight();
            viewN.getLocationInWindow(iArr);
            float height2 = iArr[1] + viewN.getHeight();
            ViewGroup.LayoutParams layoutParams = viewB3.getLayoutParams();
            float f17 = ((layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null) != null ? r3.bottomMargin : 0) - (height - height2);
            StringBuilder sb7 = new StringBuilder("comment pos=");
            bool = bool2;
            ArrayList arrayList2 = new ArrayList(2);
            f16 = y16;
            int i17 = 0;
            for (int i18 = 2; i17 < i18; i18 = 2) {
                arrayList2.add(Integer.valueOf(iArr[i17]));
                i17++;
            }
            sb7.append(arrayList2);
            sb7.append(" height=");
            sb7.append(viewN.getHeight());
            sb7.append(" commentIconBottomY=");
            sb7.append(height2);
            sb7.append(" fromTranslationY ");
            sb7.append(f17);
            sb6.append(sb7.toString());
            i16 = 0;
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, ObjectAnimator.ofFloat(viewB3, "translationY", f17, 0.0f));
        }
        StringBuilder sb8 = new StringBuilder(" targetView height=");
        sb8.append(viewB3.getHeight());
        sb8.append(";emojiView height=");
        sb8.append(finderEmojiView.getHeight());
        sb8.append(" posY=");
        sb8.append(finderEmojiView.getY());
        sb8.append(" location=");
        int[] iArr2 = new int[2];
        finderEmojiView.getLocationInWindow(iArr2);
        ArrayList arrayList3 = new ArrayList(2);
        for (int i19 = i16; i19 < 2; i19++) {
            arrayList3.add(Integer.valueOf(iArr2[i19]));
        }
        sb8.append(arrayList3);
        sb8.append("; translate from(");
        sb8.append(viewB3.getX());
        sb8.append(',');
        sb8.append(viewB3.getY());
        sb8.append(") to (");
        sb8.append(x16);
        sb8.append(',');
        sb8.append(f16);
        sb8.append("),isAnimating=");
        sb8.append(bool);
        sb8.append(",needTranslateAnim=");
        sb8.append(this.f125970q);
        sb6.append(sb8.toString());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", sb6.toString(), null);
        animatorSet.setDuration(500L);
        animatorSet.start();
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void N3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        Long lValueOf = baseFinderFeed != null ? Long.valueOf(baseFinderFeed.getItemId()) : null;
        if (lValueOf != null && !P3().contains(lValueOf)) {
            super.N3(holder);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", "showWithoutAnimate", null);
    }

    public final com.tencent.mm.sdk.platformtools.c0 O3() {
        return (com.tencent.mm.sdk.platformtools.c0) ((oh5.n) this.f125962f).getValue();
    }

    public final LinkedList P3() {
        return (LinkedList) ((oh5.n) this.f125968o).getValue();
    }

    public final Runnable Q3() {
        return (Runnable) ((oh5.n) this.f125971r).getValue();
    }

    public final void R3(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" hideView,container=");
        sb6.append(this.f125967n);
        sb6.append(",holder=");
        WeakReference weakReference = this.f125966m;
        sb6.append(weakReference != null ? (c75.s0) weakReference.get() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", sb6.toString(), null);
        View view = this.f125967n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC", "hideView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC", "hideView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(view, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f125967n = null;
    }

    public final void S3(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" removeTask showingCommentInfo=");
        FinderCommentInfo finderCommentInfo = this.f125965i;
        sb6.append(ah0.v.t(finderCommentInfo != null ? finderCommentInfo.getCommentId() : -1L));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", sb6.toString(), null);
        ah0.v.B(Q3());
    }

    public final void T3(String str, String str2, long j16, long j17, Map map) {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        if (al2VarJ3 != null) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            Map mapK = ph5.c1.k(new oh5.l("feed_id", ah0.v.t(j16)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("comment_id", ah0.v.t(j17)));
            mapK.putAll(map);
            ((kq1.a) vVar).gc(str, str2, mapK, 1, false);
        }
    }

    public final void U3(String source, long j16, LinkedList commentList) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(commentList, "commentList");
        StringBuilder sb6 = new StringBuilder("(");
        sb6.append(hashCode());
        sb6.append(')');
        sb6.append(source);
        sb6.append(" set emoji desc comment, feedId=");
        sb6.append(ah0.v.t(j16));
        sb6.append(",commentList=");
        ArrayList arrayList = new ArrayList(ph5.d0.q(commentList, 10));
        Iterator it = commentList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((FinderCommentInfo) it.next()).getCommentId()));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", sb6.toString(), null);
        O3().d(Long.valueOf(j16), commentList);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x07b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V3(java.lang.String r36, com.tencent.mm.protocal.protobuf.FinderCommentInfo r37, android.view.View r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2003
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.ca.V3(java.lang.String, com.tencent.mm.protocal.protobuf.FinderCommentInfo, android.view.View):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        h42.c cVarO0;
        super.onCreateAfter(bundle);
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119027fc).getValue()).p()).booleanValue()) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar == null || (cVarO0 = pp2.k9.O0(jzVar, 0, 1, null)) == null) {
                return;
            }
            cVarO0.a(new v9(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        S3("onDestroy");
        R3("onDestroy");
        this.f125965i = null;
        O3().a();
    }
}
