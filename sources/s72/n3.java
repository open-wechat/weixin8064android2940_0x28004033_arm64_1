package s72;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.to;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import nt0.kc;
import wq4.qx1;
import wq4.ri1;
import wq4.v61;

/* loaded from: classes2.dex */
public final class n3 extends u42.c implements u42.h {
    public boolean A;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f353150e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f353151f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f353152g;

    /* renamed from: h, reason: collision with root package name */
    public ViewGroup f353153h;

    /* renamed from: i, reason: collision with root package name */
    public FinderLiveOnliveWidget f353154i;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f353155m;

    /* renamed from: n, reason: collision with root package name */
    public long f353156n;

    /* renamed from: o, reason: collision with root package name */
    public long f353157o;

    /* renamed from: p, reason: collision with root package name */
    public long f353158p;

    /* renamed from: q, reason: collision with root package name */
    public long f353159q;

    /* renamed from: r, reason: collision with root package name */
    public long f353160r;

    /* renamed from: s, reason: collision with root package name */
    public String f353161s;

    /* renamed from: t, reason: collision with root package name */
    public kotlinx.coroutines.q2 f353162t;

    /* renamed from: u, reason: collision with root package name */
    public kotlinx.coroutines.q2 f353163u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f353164v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f353165w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f353166x;

    /* renamed from: y, reason: collision with root package name */
    public ri1 f353167y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f353168z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object M3(s72.n3 r18, wq4.an0 r19, wq4.cu2 r20, kotlin.coroutines.Continuation r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.n3.M3(s72.n3, wq4.an0, wq4.cu2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // u42.c
    public void C3() {
        u42.g gVar = this.f369882d;
        c75.s0 s0Var = gVar.f369890i;
        this.f353151f = s0Var != null ? (ViewGroup) s0Var.n(R.id.djq) : null;
        c75.s0 s0Var2 = gVar.f369890i;
        this.f353152g = s0Var2 != null ? (ViewGroup) s0Var2.n(R.id.djt) : null;
        c75.s0 s0Var3 = gVar.f369890i;
        this.f353153h = s0Var3 != null ? (ViewGroup) s0Var3.n(R.id.q4v) : null;
        ViewGroup viewGroup = this.f353152g;
        this.f353150e = viewGroup != null ? (ViewGroup) viewGroup.findViewById(R.id.mad) : null;
    }

    @Override // u42.c
    public void D3() throws Exception {
        FinderItem feedObject;
        this.f353168z = false;
        this.f353160r = kc.c();
        b2 b2Var = (b2) A3(b2.class);
        this.f353164v = b2Var != null ? b2Var.f352807g : false;
        b2 b2Var2 = (b2) A3(b2.class);
        this.f353165w = b2Var2 != null ? b2Var2.f352808h : false;
        b2 b2Var3 = (b2) A3(b2.class);
        boolean z16 = b2Var3 != null ? b2Var3.f352810m : false;
        this.f353166x = z16;
        boolean z17 = this.f353164v;
        if (z17 || this.f353165w || z16) {
            if (z17) {
                ViewGroup viewGroup = this.f353151f;
                MMNeat7extView mMNeat7extView = viewGroup != null ? (MMNeat7extView) viewGroup.findViewById(R.id.djp) : null;
                if (mMNeat7extView != null) {
                    mMNeat7extView.setMaxLines(2);
                }
                com.tencent.mm.plugin.finder.feed.ui.r2 r2Var = com.tencent.mm.plugin.finder.feed.ui.r2.f104677a;
                Context context = mMNeat7extView != null ? mMNeat7extView.getContext() : null;
                u42.g gVar = this.f369882d;
                to toVarB = r2Var.b(context, gVar.f369889h);
                BaseFinderFeed baseFinderFeed = gVar.f369889h;
                SpannableString descriptionSpan = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.getDescriptionSpan();
                if ((descriptionSpan == null || descriptionSpan.length() == 0) && toVarB == null) {
                    if (mMNeat7extView != null) {
                        mMNeat7extView.setVisibility(8);
                    }
                } else if (mMNeat7extView != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "show exp 1", null);
                    Context context2 = mMNeat7extView.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    mMNeat7extView.b(new SpannableString(P3(context2, gVar.f369889h)));
                    mMNeat7extView.setVisibility(0);
                }
                ViewGroup viewGroup2 = this.f353151f;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                ViewGroup viewGroup3 = this.f353151f;
                ViewGroup viewGroup4 = viewGroup3 != null ? (ViewGroup) viewGroup3.findViewById(R.id.l79) : null;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(8);
                }
                ViewGroup viewGroup5 = this.f353151f;
                if (viewGroup5 != null) {
                    viewGroup5.setOnClickListener(new s2(this));
                }
                kotlinx.coroutines.x0 x0Var = gVar.f369888g;
                if (x0Var != null) {
                    kotlinx.coroutines.l.d(x0Var, null, null, new l3(this, null), 3, null);
                }
            } else {
                ViewGroup viewGroup6 = this.f353151f;
                if (viewGroup6 != null) {
                    viewGroup6.setVisibility(8);
                }
            }
            if (this.f353165w) {
                ViewGroup viewGroup7 = this.f353150e;
                if (viewGroup7 != null) {
                    viewGroup7.removeAllViews();
                }
                ViewGroup viewGroup8 = this.f353152g;
                MMNeat7extView mMNeat7extView2 = viewGroup8 != null ? (MMNeat7extView) viewGroup8.findViewById(R.id.djr) : null;
                com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "show exp 2", null);
                O3(mMNeat7extView2);
                ViewGroup viewGroup9 = this.f353152g;
                if (viewGroup9 != null) {
                    viewGroup9.setVisibility(0);
                }
            } else {
                ViewGroup viewGroup10 = this.f353152g;
                if (viewGroup10 != null) {
                    viewGroup10.setVisibility(8);
                }
            }
            if (!this.f353166x) {
                ViewGroup viewGroup11 = this.f353153h;
                if (viewGroup11 == null) {
                    return;
                }
                viewGroup11.setVisibility(8);
                return;
            }
            ViewGroup viewGroup12 = this.f353153h;
            MMNeat7extView mMNeat7extView3 = viewGroup12 != null ? (MMNeat7extView) viewGroup12.findViewById(R.id.q4t) : null;
            com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "show exp 5", null);
            O3(mMNeat7extView3);
            ViewGroup viewGroup13 = this.f353153h;
            View viewFindViewById = viewGroup13 != null ? viewGroup13.findViewById(R.id.q4u) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingPromoteController", "onFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingPromoteController", "onFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ViewGroup viewGroup14 = this.f353153h;
            if (viewGroup14 == null) {
                return;
            }
            viewGroup14.setVisibility(0);
        }
    }

    @Override // u42.c
    public void I3() {
        this.f353168z = false;
        this.f353167y = null;
        ViewGroup viewGroup = this.f353152g;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.f353151f;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.f353153h;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        ViewGroup viewGroup4 = this.f353150e;
        if (viewGroup4 != null) {
            viewGroup4.removeAllViews();
        }
        ViewGroup viewGroup5 = this.f353150e;
        if (viewGroup5 != null) {
            viewGroup5.setVisibility(8);
        }
        ViewGroup viewGroup6 = this.f353155m;
        if (viewGroup6 != null) {
            viewGroup6.setVisibility(8);
        }
        this.f353165w = false;
        this.f353164v = false;
        kotlinx.coroutines.q2 q2Var = this.f353163u;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f353163u = null;
        this.A = false;
    }

    @Override // u42.c
    public void L3() {
        this.f353156n = 0L;
        this.f353158p = 0L;
        this.f353159q = 0L;
        this.f353157o = 0L;
        this.f353161s = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object N3(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof s72.q2
            if (r0 == 0) goto L13
            r0 = r6
            s72.q2 r0 = (s72.q2) r0
            int r1 = r0.f353251g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f353251g = r1
            goto L18
        L13:
            s72.q2 r0 = new s72.q2
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f353249e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f353251g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f353248d
            s72.n3 r0 = (s72.n3) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            wq4.ri1 r6 = r5.f353167y
            if (r6 != 0) goto L52
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            s72.r2 r2 = new s72.r2
            r4 = 0
            r2.<init>(r5, r4)
            r0.f353248d = r5
            r0.f353251g = r3
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r2, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            r0 = r5
        L4e:
            wq4.ri1 r6 = (wq4.ri1) r6
            r0.f353167y = r6
        L52:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.n3.N3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void O3(MMNeat7extView mMNeat7extView) throws Exception {
        CharSequence descriptionSpan;
        FinderItem feedObject;
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (descriptionSpan = feedObject.getDescriptionSpan()) == null) {
            descriptionSpan = "";
        }
        to toVarB = com.tencent.mm.plugin.finder.feed.ui.r2.f104677a.b(mMNeat7extView != null ? mMNeat7extView.getContext() : null, gVar.f369889h);
        if ((descriptionSpan.length() == 0) && toVarB == null) {
            if (mMNeat7extView == null) {
                return;
            }
            mMNeat7extView.setVisibility(8);
        } else if (mMNeat7extView != null) {
            Context context = mMNeat7extView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            mMNeat7extView.b(new SpannableString(P3(context, gVar.f369889h)));
            mMNeat7extView.setVisibility(0);
        }
    }

    public final SpannableStringBuilder P3(Context context, BaseFinderFeed baseFinderFeed) {
        CharSequence descriptionSpan;
        FinderItem feedObject;
        BaseFinderFeed baseFinderFeed2 = this.f369882d.f369889h;
        CharSequence charSequenceSubSequence = "";
        if (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (descriptionSpan = feedObject.getDescriptionSpan()) == null) {
            descriptionSpan = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(descriptionSpan);
        com.tencent.mm.plugin.finder.feed.ui.r2 r2Var = com.tencent.mm.plugin.finder.feed.ui.r2.f104677a;
        to toVarB = r2Var.b(context, baseFinderFeed);
        if (toVarB != null) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "show living tag", null);
            spannableStringBuilder.insert(0, (CharSequence) " ");
            spannableStringBuilder.setSpan(toVarB, 0, 1, 17);
        }
        to toVarA = r2Var.a(context, baseFinderFeed);
        if (toVarA == null) {
            return spannableStringBuilder;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "show ads tag", null);
        int iE = wk5.n0.E(spannableStringBuilder);
        while (true) {
            if (-1 >= iE) {
                break;
            }
            if (!(spannableStringBuilder.charAt(iE) == '\n')) {
                charSequenceSubSequence = spannableStringBuilder.subSequence(0, iE + 1);
                break;
            }
            iE--;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequenceSubSequence);
        spannableStringBuilder2.append((CharSequence) " ");
        spannableStringBuilder2.setSpan(toVarA, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
        return spannableStringBuilder2;
    }

    @Override // u42.h
    public void onLiveStart(v61 v61Var) {
        this.A = (v61Var != null ? (qx1) v61Var.getCustom(40) : null) != null;
        kotlinx.coroutines.x0 x0Var = this.f369882d.f369888g;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new u2(this, null), 3, null);
        }
    }
}
