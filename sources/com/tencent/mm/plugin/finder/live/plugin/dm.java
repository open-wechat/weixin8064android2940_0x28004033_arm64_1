package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.gift.widget.FinderRandomAnimTextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class dm {
    public final ObjectAnimator A;
    public volatile boolean B;
    public volatile boolean C;
    public final /* synthetic */ kn D;

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f106399a;

    /* renamed from: b, reason: collision with root package name */
    public final int f106400b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f106401c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f106402d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f106403e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f106404f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f106405g;

    /* renamed from: h, reason: collision with root package name */
    public volatile String f106406h;

    /* renamed from: i, reason: collision with root package name */
    public volatile int f106407i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f106408j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f106409k;

    /* renamed from: l, reason: collision with root package name */
    public final ConcurrentLinkedDeque f106410l;

    /* renamed from: m, reason: collision with root package name */
    public volatile int f106411m;

    /* renamed from: n, reason: collision with root package name */
    public final em f106412n;

    /* renamed from: o, reason: collision with root package name */
    public final gm f106413o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f106414p;

    /* renamed from: q, reason: collision with root package name */
    public volatile long f106415q;

    /* renamed from: r, reason: collision with root package name */
    public volatile long f106416r;

    /* renamed from: s, reason: collision with root package name */
    public volatile String f106417s;

    /* renamed from: t, reason: collision with root package name */
    public xa1 f106418t;

    /* renamed from: u, reason: collision with root package name */
    public volatile String f106419u;

    /* renamed from: v, reason: collision with root package name */
    public final AtomicBoolean f106420v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f106421w;

    /* renamed from: x, reason: collision with root package name */
    public final AnimatorSet f106422x;

    /* renamed from: y, reason: collision with root package name */
    public final ObjectAnimator f106423y;

    /* renamed from: z, reason: collision with root package name */
    public final ObjectAnimator f106424z;

    public dm(kn knVar, ViewGroup container, int i16, boolean z16, boolean z17, boolean z18, boolean z19, int i17, int i18, kotlin.jvm.internal.i iVar) {
        boolean z26 = (i18 & 8) != 0 ? false : z17;
        boolean z27 = (i18 & 16) != 0 ? false : z18;
        boolean z28 = (i18 & 32) != 0 ? false : z19;
        int i19 = (i18 & 64) != 0 ? 0 : i17;
        kotlin.jvm.internal.o.g(container, "container");
        this.D = knVar;
        this.f106399a = container;
        this.f106400b = i16;
        this.f106401c = z27;
        this.f106402d = new AtomicBoolean(false);
        this.f106404f = new AtomicBoolean(false);
        this.f106406h = "";
        this.f106410l = new ConcurrentLinkedDeque();
        em emVar = new em(container, z16, z27, z28, i19);
        this.f106412n = emVar;
        this.f106413o = new gm(container);
        this.f106414p = z26;
        this.f106417s = "";
        this.f106419u = ((zd2.v0) knVar.P0(zd2.v0.class)).f444185n;
        this.f106420v = new AtomicBoolean(true);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f106422x = animatorSet;
        ObjectAnimator duration = ObjectAnimator.ofFloat(emVar.f106545g, "scaleX", 0.0f, 1.1f).setDuration(63L);
        kotlin.jvm.internal.o.f(duration, "setDuration(...)");
        this.f106423y = duration;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(emVar.f106545g, "scaleY", 0.0f, 1.1f).setDuration(63L);
        kotlin.jvm.internal.o.f(duration2, "setDuration(...)");
        this.f106424z = duration2;
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(emVar.f106545g, "alpha", 0.0f, 1.0f).setDuration(104L);
        kotlin.jvm.internal.o.f(duration3, "setDuration(...)");
        this.A = duration3;
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(emVar.f106545g, "scaleX", 1.1f, 1.0f).setDuration(42L);
        kotlin.jvm.internal.o.f(duration4, "setDuration(...)");
        duration4.setStartDelay(63L);
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(emVar.f106545g, "scaleY", 1.1f, 1.0f).setDuration(42L);
        kotlin.jvm.internal.o.f(duration5, "setDuration(...)");
        duration5.setStartDelay(63L);
        FinderLiveGiftTextView finderLiveGiftTextView = emVar.f106545g;
        if (finderLiveGiftTextView != null) {
            finderLiveGiftTextView.setPivotX(0.0f);
        }
        FinderLiveGiftTextView finderLiveGiftTextView2 = emVar.f106545g;
        if (finderLiveGiftTextView2 != null) {
            finderLiveGiftTextView2.setPivotY(finderLiveGiftTextView2.getMeasuredHeight());
        }
        animatorSet.playTogether(duration, duration2, duration4, duration5, duration3);
    }

    public final void a() {
        Map map = this.D.D;
        String str = this.f106406h;
        fm fmVar = new fm();
        fmVar.f106655a.getAndSet(this.f106404f.get());
        fmVar.f106656b = this.f106407i;
        fmVar.f106657c = nt0.kc.c();
        kotlin.jvm.internal.o.g(this.f106417s, "<set-?>");
        map.put(str, fmVar);
        ah0.v.N("giftQueueMapClear", new yl(this.D, this));
        Integer num = (Integer) this.f106410l.peekLast();
        if (num != null) {
            ah0.v.V(new zl(this, num));
        }
        this.f106402d.getAndSet(false);
        this.f106403e = false;
        this.f106404f.getAndSet(false);
        this.f106405g = false;
        this.f106406h = "";
        this.f106407i = 0;
        this.f106411m = 0;
        this.f106410l.clear();
        this.f106415q = 0L;
        this.f106416r = 0L;
        this.f106417s = "";
        this.f106418t = null;
        ah0.v.V(new am(this));
        f(false);
        ah0.v.V(new bm(this));
        FinderLiveGiftTextView finderLiveGiftTextView = this.f106412n.f106545g;
        if (finderLiveGiftTextView == null) {
            return;
        }
        finderLiveGiftTextView.setTag(null);
    }

    public final void b() {
        em emVar = this.f106412n;
        ViewGroup viewGroup = emVar.f106548j;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        View view = emVar.f106547i;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2GiftBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2GiftBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = emVar.f106550l;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2GiftBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2GiftBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = emVar.f106550l;
        if (view3 != null) {
            view3.setOnClickListener(null);
        }
        gm gmVar = this.f106413o;
        View view4 = gmVar.f106778a;
        if (view4 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2GiftBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2GiftBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view5 = gmVar.f106781d;
        if (view5 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2GiftBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2GiftBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view6 = gmVar.f106778a;
        if (view6 != null) {
            view6.setOnClickListener(null);
        }
    }

    public final void c() {
        em emVar = this.f106412n;
        ViewGroup viewGroup = emVar.f106548j;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view = emVar.f106547i;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2NotifyBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2NotifyBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = emVar.f106550l;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2NotifyBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2NotifyBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = emVar.f106550l;
        if (view3 != null) {
            view3.setOnClickListener(null);
        }
        gm gmVar = this.f106413o;
        View view4 = gmVar.f106778a;
        if (view4 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2NotifyBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2NotifyBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view5 = gmVar.f106781d;
        if (view5 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2NotifyBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo", "reset2NotifyBullet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view6 = gmVar.f106778a;
        if (view6 != null) {
            view6.setOnClickListener(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(boolean r4) {
        /*
            r3 = this;
            boolean r0 = r3.C
            if (r4 == r0) goto L26
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "bulletFlying origin value:"
            r0.<init>(r1)
            boolean r1 = r3.C
            r0.append(r1)
            java.lang.String r1 = ",value:"
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "Finder.FinderLiveGiftQueuePlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            if (r4 != 0) goto L26
            r0 = 1
            goto L27
        L26:
            r0 = 0
        L27:
            r3.C = r4
            if (r0 == 0) goto L30
            java.lang.String r4 = "bulletFlying Stop"
            r3.g(r4)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.dm.d(boolean):void");
    }

    public final void e(int i16, boolean z16, ld2.g1 giftShowInfo) {
        kotlin.jvm.internal.o.g(giftShowInfo, "giftShowInfo");
        boolean z17 = false;
        if (giftShowInfo.f297642t) {
            em emVar = this.f106412n;
            int i17 = this.f106407i;
            emVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "showBatchCntText: " + i17, null);
            FinderLiveGiftTextView finderLiveGiftTextView = emVar.f106545g;
            if (finderLiveGiftTextView != null) {
                finderLiveGiftTextView.setVisibility(8);
            }
            FinderRandomAnimTextView finderRandomAnimTextView = emVar.f106546h;
            if (finderRandomAnimTextView != null) {
                finderRandomAnimTextView.setVisibility(0);
            }
            if (finderRandomAnimTextView != null) {
                finderRandomAnimTextView.g1(i17);
                return;
            }
            return;
        }
        em emVar2 = this.f106412n;
        FinderLiveGiftTextView finderLiveGiftTextView2 = emVar2.f106545g;
        if (finderLiveGiftTextView2 != null) {
            finderLiveGiftTextView2.setVisibility(0);
        }
        FinderRandomAnimTextView finderRandomAnimTextView2 = emVar2.f106546h;
        if (finderRandomAnimTextView2 != null) {
            finderRandomAnimTextView2.setVisibility(8);
        }
        FinderLiveGiftTextView finderLiveGiftTextView3 = this.f106412n.f106545g;
        Object tag = finderLiveGiftTextView3 != null ? finderLiveGiftTextView3.getTag() : null;
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : this.f106411m;
        if (iIntValue < 1) {
            iIntValue = 1;
            z17 = true;
        }
        this.f106410l.clear();
        if (i16 <= iIntValue) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "setCntQueue: destinationCnt:" + i16 + " <= startCnt:" + iIntValue, null);
            FinderLiveGiftTextView finderLiveGiftTextView4 = this.f106412n.f106545g;
            if (finderLiveGiftTextView4 != null) {
                finderLiveGiftTextView4.setText("x" + i16);
            }
            FinderLiveGiftTextView finderLiveGiftTextView5 = this.f106412n.f106545g;
            if (finderLiveGiftTextView5 != null) {
                finderLiveGiftTextView5.setTag(Integer.valueOf(i16));
            }
            if (this.f106409k) {
                ah0.v.T(500L, new cm(this, this.D));
                return;
            }
            return;
        }
        StringBuilder sb6 = new StringBuilder("localSend:" + z16 + ",startCnt:" + iIntValue + ",lastCountOnBackToLive:" + this.f106411m + ",firstGift:" + z17 + ';');
        if (!z16) {
            int iCeil = (int) Math.ceil((i16 - iIntValue) / 5);
            int i18 = 1 < iCeil ? iCeil : 1;
            if (!z17) {
                iIntValue += i18;
            }
            while (iIntValue < i16) {
                this.f106410l.offer(Integer.valueOf(iIntValue));
                StringBuilder sb7 = new StringBuilder();
                sb7.append(iIntValue);
                sb7.append(',');
                sb6.append(sb7.toString());
                iIntValue += i18;
            }
        }
        this.f106410l.offer(Integer.valueOf(i16));
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "setCntQueue " + ((Object) sb6), null);
        g("setCntQueue");
    }

    public final void f(boolean z16) throws Resources.NotFoundException {
        if (z16 != this.B) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "cntTransferAniming origin value:" + this.B + ",value:" + z16, null);
        }
        this.B = z16;
        if (this.B) {
            return;
        }
        g("cntTransferAnim end");
    }

    public final void g(String prefix) throws Resources.NotFoundException {
        MMPAGView mMPAGView;
        y62.dm dmVar;
        androidx.lifecycle.j0 j0Var;
        Object next;
        TextView textView;
        kotlin.jvm.internal.o.g(prefix, "prefix");
        boolean zIsEmpty = this.f106410l.isEmpty();
        if (zIsEmpty || this.B || this.C) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "startTransferCnt(" + prefix + ") cntQueueEmpty:" + zIsEmpty + ",cntTransferAniming:" + this.B + ",bulletFlying:" + this.C, null);
            return;
        }
        Integer num = (Integer) this.f106410l.pollFirst();
        int iIntValue = num == null ? this.f106407i : num.intValue();
        FinderLiveGiftTextView finderLiveGiftTextView = this.f106412n.f106545g;
        boolean zB = kotlin.jvm.internal.o.b(finderLiveGiftTextView != null ? finderLiveGiftTextView.getText() : null, "x" + iIntValue);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "startTransferCnt(" + prefix + ") number:" + iIntValue + ", sameValue:" + zB + ", cntQueueEmpty:" + zIsEmpty + ",cntTransferAniming:" + this.B + ",bulletFlying:" + this.C, null);
        FinderLiveGiftTextView finderLiveGiftTextView2 = this.f106412n.f106545g;
        if (finderLiveGiftTextView2 != null) {
            finderLiveGiftTextView2.setText("x" + iIntValue);
        }
        FinderLiveGiftTextView finderLiveGiftTextView3 = this.f106412n.f106545g;
        if (finderLiveGiftTextView3 != null) {
            finderLiveGiftTextView3.setTag(Integer.valueOf(iIntValue));
        }
        FinderLiveGiftTextView finderLiveGiftTextView4 = this.f106412n.f106545g;
        if (finderLiveGiftTextView4 != null) {
            finderLiveGiftTextView4.setPivotX(0.0f);
        }
        FinderLiveGiftTextView finderLiveGiftTextView5 = this.f106412n.f106545g;
        if (finderLiveGiftTextView5 != null) {
            finderLiveGiftTextView5.setPivotY(finderLiveGiftTextView5 != null ? finderLiveGiftTextView5.getMeasuredHeight() : 0.0f);
        }
        this.f106422x.start();
        kn knVar = this.D;
        knVar.getClass();
        if (!zB && this.f106412n.f106539a) {
            List list = ((zd2.d4) knVar.P0(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (TextUtils.equals(((xd2.p) next).f422721c, this.f106419u)) {
                            break;
                        }
                    }
                }
            }
            xd2.p pVar = (xd2.p) next;
            if (!(pVar != null ? kotlin.jvm.internal.o.b(pVar.f422738t, Boolean.TRUE) : false)) {
                TextView textView2 = this.f106412n.f106543e;
                CharSequence text = textView2 != null ? textView2.getText() : null;
                boolean z16 = true;
                if (!(text == null || text.length() == 0)) {
                    em emVar = this.f106412n;
                    if (emVar.f106543e != null) {
                        TextView textView3 = emVar.f106542d;
                        int measuredWidth = textView3 != null ? textView3.getMeasuredWidth() : 0;
                        FinderLiveGiftTextView finderLiveGiftTextView6 = this.f106412n.f106545g;
                        int measuredWidth2 = finderLiveGiftTextView6 != null ? finderLiveGiftTextView6.getMeasuredWidth() : 0;
                        float f16 = measuredWidth + kn.R;
                        float f17 = kn.P;
                        int i16 = (int) (f16 + f17 + measuredWidth2 + f17);
                        md2.k4.f304092a.M2("Finder.FinderLiveGiftQueuePlugin", "enoughSpaceForRelaunch comboSumCount:" + this.f106407i + ",fromUserNameWidth:" + measuredWidth + ", countWidth:" + measuredWidth2 + ",takePlaceWidth:" + i16 + ",outSpaceWidth:" + this.f106412n.f106541c);
                        em emVar2 = this.f106412n;
                        int i17 = emVar2.f106541c;
                        TextView textView4 = emVar2.f106543e;
                        String string = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.dha, "");
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        int paddingLeft = ((i17 - i16) - textView4.getPaddingLeft()) - textView4.getPaddingRight();
                        ViewParent parent = textView4.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        int paddingLeft2 = paddingLeft - (viewGroup != null ? viewGroup.getPaddingLeft() : 0);
                        ViewParent parent2 = textView4.getParent();
                        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                        int paddingRight = (paddingLeft2 - (viewGroup2 != null ? viewGroup2.getPaddingRight() : 0)) - 6;
                        z16 = (paddingRight > 0 ? new StaticLayout(string, textView4.getPaint(), paddingRight, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true).getLineCount() : Integer.MAX_VALUE) <= 1;
                    }
                }
                if (!z16 && (textView = this.f106412n.f106543e) != null) {
                    textView.setText("");
                }
            }
        }
        if (!this.f106409k || (mMPAGView = this.f106412n.f106544f) == null || (dmVar = (y62.dm) this.D.T0(y62.dm.class)) == null || (j0Var = dmVar.f430472n) == null) {
            return;
        }
        j0Var.postValue(new oh5.l(this.f106417s, ah0.v.s(mMPAGView)));
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("index = " + this.f106400b);
        sb6.append(", ");
        sb6.append("giftId = " + this.f106417s);
        sb6.append(", ");
        sb6.append("isShowing = " + this.f106402d);
        sb6.append(", ");
        sb6.append("isPreciousGift = " + this.f106404f);
        sb6.append(", ");
        sb6.append("isAnimationEnd = " + this.f106403e);
        sb6.append(", ");
        sb6.append("comboId = " + this.f106406h);
        sb6.append(", ");
        sb6.append("comboSumCount = " + this.f106407i);
        sb6.append(", ");
        sb6.append("lastCountOnBackToLive = " + this.f106411m);
        sb6.append(", ");
        sb6.append("totalShowingTime = " + this.f106415q);
        sb6.append(", ");
        sb6.append("cntTransferAniming = " + this.B);
        sb6.append(", ");
        sb6.append("bulletFlying = " + this.C);
        sb6.append(", ");
        sb6.append("targetUserName = " + this.f106419u);
        sb6.append(", ");
        sb6.append("enabled = " + this.f106420v);
        sb6.append("isFromBatchSend = " + this.f106408j);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
