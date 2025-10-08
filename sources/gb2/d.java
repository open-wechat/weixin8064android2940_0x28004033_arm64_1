package gb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n5.g1;
import oh5.f0;
import org.json.JSONException;
import qb2.h4;
import wa2.k0;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public class d extends za2.m {
    public ViewGroup G;
    public Space H;
    public FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f237093J;
    public ViewGroup K;
    public ViewGroup L;
    public TextView M;
    public z N;
    public ImageView P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    private final int getAudioWaveIconSize() {
        return (getCurWidgetMode() == be2.a.f14703g || this.f237093J) ? getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn) : getContext().getResources().getDimensionPixelSize(R.dimen.f36509cq);
    }

    private final int getAvatarSize() {
        return (getCurWidgetMode() == be2.a.f14703g || this.f237093J) ? getContext().getResources().getDimensionPixelSize(R.dimen.f36535df) : getContext().getResources().getDimensionPixelSize(R.dimen.f36543dn);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009e, code lost:
    
        if (r1.size() >= 2) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int getGiftMargin() {
        /*
            r8 = this;
            be2.a r0 = r8.getCurWidgetMode()
            be2.a r1 = be2.a.f14700d
            if (r0 != r1) goto Lb3
            xd2.p r0 = r8.getBindLinkMicUser()
            r1 = 0
            if (r0 == 0) goto L18
            java.lang.Boolean r0 = r0.f422738t
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.o.b(r0, r2)
            goto L19
        L18:
            r0 = r1
        L19:
            r2 = 2
            if (r0 == 0) goto L58
            wa2.m0 r0 = r8.getPluginAbility()
            wa2.k0 r0 = r0.Y()
            java.util.List r0 = r0.j()
            monitor-enter(r0)
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L55
            r3.<init>()     // Catch: java.lang.Throwable -> L55
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L55
        L32:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L55
            if (r5 == 0) goto L4d
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L55
            r6 = r5
            xd2.p r6 = (xd2.p) r6     // Catch: java.lang.Throwable -> L55
            java.lang.Boolean r6 = r6.f422738t     // Catch: java.lang.Throwable -> L55
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L55
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L32
            r3.add(r5)     // Catch: java.lang.Throwable -> L55
            goto L32
        L4d:
            monitor-exit(r0)
            int r0 = r3.size()
            if (r0 >= r2) goto La0
            goto L58
        L55:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L58:
            xd2.p r0 = r8.getBindLinkMicUser()
            if (r0 == 0) goto L66
            java.lang.Boolean r0 = r0.f422738t
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.jvm.internal.o.b(r0, r1)
        L66:
            if (r1 == 0) goto Lb3
            wa2.m0 r0 = r8.getPluginAbility()
            wa2.k0 r0 = r0.Y()
            java.util.List r0 = r0.j()
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb0
            r1.<init>()     // Catch: java.lang.Throwable -> Lb0
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> Lb0
        L7e:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> Lb0
            if (r4 == 0) goto L99
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> Lb0
            r5 = r4
            xd2.p r5 = (xd2.p) r5     // Catch: java.lang.Throwable -> Lb0
            java.lang.Boolean r5 = r5.f422738t     // Catch: java.lang.Throwable -> Lb0
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Lb0
            boolean r5 = kotlin.jvm.internal.o.b(r5, r6)     // Catch: java.lang.Throwable -> Lb0
            if (r5 == 0) goto L7e
            r1.add(r4)     // Catch: java.lang.Throwable -> Lb0
            goto L7e
        L99:
            monitor-exit(r0)
            int r0 = r1.size()
            if (r0 < r2) goto Lb3
        La0:
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131165385(0x7f0700c9, float:1.7944986E38)
            int r0 = r0.getDimensionPixelSize(r1)
            return r0
        Lb0:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        Lb3:
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131165506(0x7f070142, float:1.7945231E38)
            int r0 = r0.getDimensionPixelSize(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.d.getGiftMargin():int");
    }

    private final int getMuteIconCircleSize() {
        return (getCurWidgetMode() == be2.a.f14703g || this.f237093J) ? getContext().getResources().getDimensionPixelSize(R.dimen.f36490c9) : getContext().getResources().getDimensionPixelSize(R.dimen.f36491ca);
    }

    private final int getMuteIconSize() {
        return (getCurWidgetMode() == be2.a.f14703g || this.f237093J) ? getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn) : getContext().getResources().getDimensionPixelSize(R.dimen.f36511cs);
    }

    private final float getTextSize() {
        return 14.0f;
    }

    @Override // za2.m, gb2.m
    public void L() throws Throwable {
        super.L();
        Space space = this.H;
        if (space != null) {
            space.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("anchorCriticalLayoutSpace");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x014f A[PHI: r11
  0x014f: PHI (r11v2 int) = (r11v1 int), (r11v3 int), (r11v4 int) binds: [B:25:0x009e, B:27:0x00a9, B:29:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0155 A[PHI: r5
  0x0155: PHI (r5v4 int) = (r5v3 int), (r5v5 int), (r5v6 int), (r5v7 int) binds: [B:13:0x0056, B:15:0x0061, B:17:0x006c, B:19:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // za2.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void S() {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.d.S():void");
    }

    @Override // za2.m, wa2.l0
    public void e() throws Throwable {
        f0 f0Var;
        Throwable th6;
        String str;
        h4 h4VarG = getPluginAbility().Y().G();
        f0 f0Var2 = f0.f319900a;
        if (h4VarG != null) {
            ViewGroup viewGroup = this.L;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("teamHeartLayout");
                throw null;
            }
            viewGroup.setOnClickListener(this);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ViewGroup viewGroup2 = this.L;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("teamHeartLayout");
                throw null;
            }
            viewGroup2.setOnClickListener(null);
        }
        boolean zV = getPluginAbility().Y().v();
        h4 h4VarG2 = getPluginAbility().Y().G();
        if (h4VarG2 == null) {
            th6 = null;
            f0Var2 = null;
        } else if (h4VarG2.h() || h4VarG2.i()) {
            ViewGroup viewGroup3 = this.K;
            if (viewGroup3 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewGroup3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverAudioWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewGroup3, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverAudioWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView finderLiveMicHeartText = getFinderLiveMicHeartText();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(finderLiveMicHeartText, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverAudioWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderLiveMicHeartText.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(finderLiveMicHeartText, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverAudioWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            List listG = getPluginAbility().Y().g();
            if (zV && listG.size() == 1 && (!getPluginAbility().Y().j().isEmpty())) {
                androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                ViewGroup root = getRoot();
                kotlin.jvm.internal.o.e(root, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                cVar.c((ConstraintLayout) root);
                if (m()) {
                    ViewGroup viewGroup4 = this.K;
                    if (viewGroup4 == null) {
                        kotlin.jvm.internal.o.o("pkHearLayout");
                        throw null;
                    }
                    cVar.b(viewGroup4.getId(), 1);
                    ViewGroup viewGroup5 = this.K;
                    if (viewGroup5 == null) {
                        kotlin.jvm.internal.o.o("pkHearLayout");
                        throw null;
                    }
                    cVar.b(viewGroup5.getId(), 2);
                    ViewGroup viewGroup6 = this.K;
                    if (viewGroup6 == null) {
                        kotlin.jvm.internal.o.o("pkHearLayout");
                        throw null;
                    }
                    cVar.e(viewGroup6.getId(), 1, 0, 1, is4.a.b(getRoot().getContext(), 8));
                } else {
                    ViewGroup viewGroup7 = this.K;
                    if (viewGroup7 == null) {
                        kotlin.jvm.internal.o.o("pkHearLayout");
                        throw null;
                    }
                    cVar.b(viewGroup7.getId(), 1);
                    ViewGroup viewGroup8 = this.K;
                    if (viewGroup8 == null) {
                        kotlin.jvm.internal.o.o("pkHearLayout");
                        throw null;
                    }
                    cVar.b(viewGroup8.getId(), 2);
                    ViewGroup viewGroup9 = this.K;
                    if (viewGroup9 == null) {
                        kotlin.jvm.internal.o.o("pkHearLayout");
                        throw null;
                    }
                    cVar.e(viewGroup9.getId(), 2, 0, 2, is4.a.b(getRoot().getContext(), 8));
                }
                ViewGroup root2 = getRoot();
                kotlin.jvm.internal.o.e(root2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                ConstraintLayout constraintLayout = (ConstraintLayout) root2;
                cVar.a(constraintLayout);
                constraintLayout.setConstraintSet(null);
                ViewGroup viewGroup10 = this.L;
                if (viewGroup10 == null) {
                    kotlin.jvm.internal.o.o("teamHeartLayout");
                    throw null;
                }
                viewGroup10.setVisibility(0);
                ImageView imageView = this.P;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("teamGiftIcon");
                    throw null;
                }
                imageView.setVisibility(8);
                TextView textView = this.M;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("teamHeartText");
                    throw null;
                }
                textView.setTypeface(Typeface.defaultFromStyle(0));
                TextView textView2 = this.M;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("teamHeartText");
                    throw null;
                }
                textView2.setVisibility(8);
                if (h4VarG2.f334441h == 1) {
                    TextView textView3 = this.M;
                    if (textView3 == null) {
                        kotlin.jvm.internal.o.o("teamHeartText");
                        throw null;
                    }
                    ImageView imageView2 = this.P;
                    if (imageView2 == null) {
                        kotlin.jvm.internal.o.o("teamGiftIcon");
                        throw null;
                    }
                    P(textView3, imageView2);
                } else {
                    TextView textView4 = this.M;
                    if (textView4 == null) {
                        kotlin.jvm.internal.o.o("teamHeartText");
                        throw null;
                    }
                    Q(textView4);
                }
                k0 k0VarY = getPluginAbility().Y();
                xd2.p bindLinkMicUser = getBindLinkMicUser();
                if (bindLinkMicUser == null || (str = bindLinkMicUser.f422719a) == null) {
                    str = "";
                }
                qa2.k kVarK = k0VarY.k(str);
                if ((kVarK == null ? -1 : c.f237092b[kVarK.ordinal()]) == 1) {
                    ViewGroup viewGroup11 = this.L;
                    if (viewGroup11 == null) {
                        kotlin.jvm.internal.o.o("teamHeartLayout");
                        throw null;
                    }
                    viewGroup11.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.f38578a93));
                } else {
                    ViewGroup viewGroup12 = this.L;
                    if (viewGroup12 == null) {
                        kotlin.jvm.internal.o.o("teamHeartLayout");
                        throw null;
                    }
                    viewGroup12.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.f38577a92));
                }
            }
            th6 = null;
        } else {
            super.e();
            ViewGroup viewGroup13 = this.K;
            if (viewGroup13 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            viewGroup13.setVisibility(8);
            th6 = null;
        }
        if (f0Var2 == null) {
            super.e();
            ViewGroup viewGroup14 = this.K;
            if (viewGroup14 != null) {
                viewGroup14.setVisibility(8);
            } else {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw th6;
            }
        }
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public FrameLayout getCriticalGiftLayout() {
        FrameLayout frameLayout = this.I;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("anchorCriticalGiftLayout");
        throw null;
    }

    @Override // za2.m, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        m2.j(getTAG(), "getLuckyMoneyRootView", null);
        if (c.f237091a[getCurWidgetMode().ordinal()] != 1) {
            return getFinderLiveLuckyMoneyBubbleUiRoot();
        }
        ViewGroup viewGroup = this.G;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveLuckyMoneyBubbleSmallUiRoot");
        throw null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "CoverAudioWidget";
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // za2.m, cb2.m
    public void h() {
        super.h();
        FrameLayout criticalGiftLayout = getCriticalGiftLayout();
        if (criticalGiftLayout == null) {
            return;
        }
        criticalGiftLayout.setVisibility(8);
    }

    @Override // wa2.l0
    public void j(boolean z16) {
        int i16 = z16 ? 0 : 8;
        Space space = this.H;
        if (space == null) {
            kotlin.jvm.internal.o.o("anchorCriticalLayoutSpace");
            throw null;
        }
        if (i16 != space.getVisibility()) {
            g1.a(getRoot(), null);
            Space space2 = this.H;
            if (space2 == null) {
                kotlin.jvm.internal.o.o("anchorCriticalLayoutSpace");
                throw null;
            }
            space2.setVisibility(i16);
            getRoot().requestLayout();
            m2.j(getTAG(), "onNotifyCriticalLayoutShowChange: " + i16, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    @Override // gb2.m, wa2.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(be2.a r9, l92.a r10) {
        /*
            r8 = this;
            java.lang.String r0 = "widgetMode"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.o.g(r10, r0)
            wa2.m0 r0 = r8.getPluginAbility()
            wa2.k0 r0 = r0.Y()
            java.util.List r1 = r0.g()
            int r1 = r1.size()
            r2 = 1
            if (r1 != r2) goto L86
            java.util.List r1 = r0.j()
            monitor-enter(r1)
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L83
            r3.<init>()     // Catch: java.lang.Throwable -> L83
            java.util.Iterator r4 = r1.iterator()     // Catch: java.lang.Throwable -> L83
        L2b:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L47
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L83
            r6 = r5
            xd2.p r6 = (xd2.p) r6     // Catch: java.lang.Throwable -> L83
            java.lang.Boolean r6 = r6.f422738t     // Catch: java.lang.Throwable -> L83
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L83
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)     // Catch: java.lang.Throwable -> L83
            r6 = r6 ^ r2
            if (r6 == 0) goto L2b
            r3.add(r5)     // Catch: java.lang.Throwable -> L83
            goto L2b
        L47:
            monitor-exit(r1)
            int r1 = r3.size()
            r3 = 2
            if (r1 >= r3) goto L87
            java.util.List r0 = r0.j()
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L80
            r1.<init>()     // Catch: java.lang.Throwable -> L80
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L80
        L5d:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L80
            if (r5 == 0) goto L78
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L80
            r6 = r5
            xd2.p r6 = (xd2.p) r6     // Catch: java.lang.Throwable -> L80
            java.lang.Boolean r6 = r6.f422738t     // Catch: java.lang.Throwable -> L80
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L80
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)     // Catch: java.lang.Throwable -> L80
            if (r6 == 0) goto L5d
            r1.add(r5)     // Catch: java.lang.Throwable -> L80
            goto L5d
        L78:
            monitor-exit(r0)
            int r0 = r1.size()
            if (r0 < r3) goto L86
            goto L87
        L80:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        L83:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
        L86:
            r2 = 0
        L87:
            r8.f237093J = r2
            super.l(r9, r10)
            gb2.z r9 = r8.N
            if (r9 == 0) goto L9c
            wa2.y r0 = new wa2.y
            android.view.View r1 = r9.f237134a
            wa2.z r2 = wa2.z.f390198d
            r0.<init>(r1, r2)
            r9.b(r10, r0)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.d.l(be2.a, l92.a):void");
    }

    @Override // za2.m, android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverAudioWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        super.onClick(view);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ViewGroup viewGroup = this.L;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("teamHeartLayout");
            throw null;
        }
        int id6 = viewGroup.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            F();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverAudioWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // za2.m, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z zVar = this.N;
        if (zVar != null) {
            zVar.c();
        }
    }

    @Override // gb2.m
    public void x() {
        getFinderLiveMicStateAudioName().setTextSize(1, getTextSize());
        ViewGroup.LayoutParams layoutParams = getFinderLiveMicNewNormalMicGiftItemLayout().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = getGiftMargin();
            marginLayoutParams.rightMargin = getGiftMargin();
            marginLayoutParams.bottomMargin = getGiftMargin();
        }
        ViewGroup.LayoutParams layoutParams2 = getFinderLiveMicStateAudioAvatar().getLayoutParams();
        if (layoutParams2 != null) {
            int avatarSize = getAvatarSize();
            layoutParams2.width = avatarSize;
            layoutParams2.height = avatarSize;
        }
        ViewGroup.LayoutParams layoutParams3 = getFinderLiveMicStateAudioWaveIcon().getLayoutParams();
        if (layoutParams3 != null) {
            int audioWaveIconSize = getAudioWaveIconSize();
            layoutParams3.width = audioWaveIconSize;
            layoutParams3.height = audioWaveIconSize;
        }
        ViewGroup.LayoutParams layoutParams4 = getFinderLiveMicMuteIcon().getLayoutParams();
        if (layoutParams4 != null) {
            int muteIconSize = getMuteIconSize();
            layoutParams4.width = muteIconSize;
            layoutParams4.height = muteIconSize;
        }
        ViewGroup.LayoutParams layoutParams5 = getFinderLiveMicMuteIconWe().getLayoutParams();
        if (layoutParams5 != null) {
            int muteIconCircleSize = getMuteIconCircleSize();
            layoutParams5.width = muteIconCircleSize;
            layoutParams5.height = muteIconCircleSize;
        }
    }
}
