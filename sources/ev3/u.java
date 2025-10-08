package ev3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.OverScrollDoubleSideRecyclerView;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import pw3.l0;
import pw3.x0;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class u extends com.tencent.mm.plugin.sns.ui.widget.l {
    public v A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public Context F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Handler f224260J;
    public final oh5.g K;
    public final oh5.g L;
    public final p M;
    public final o N;

    /* renamed from: o, reason: collision with root package name */
    public final View f224261o;

    /* renamed from: p, reason: collision with root package name */
    public final int f224262p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f224263q;

    /* renamed from: r, reason: collision with root package name */
    public final au3.n f224264r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f224265s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f224266t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f224267u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f224268v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f224269w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f224270x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f224271y;

    /* renamed from: z, reason: collision with root package name */
    public SnsInfo f224272z;

    public u(String str, androidx.lifecycle.y yVar, View view, int i16, boolean z16, au3.n nVar) {
        super(str, yVar, view);
        this.f224261o = view;
        this.f224262p = i16;
        this.f224263q = z16;
        this.f224264r = nVar;
        this.f224265s = oh5.h.a(new t(this));
        this.f224267u = oh5.h.a(new l(this));
        this.f224268v = oh5.h.a(new k(this));
        this.f224269w = oh5.h.a(new q(this));
        this.f224270x = oh5.h.a(new n(this));
        this.f224271y = oh5.h.a(new s(this));
        this.f224260J = new Handler(Looper.getMainLooper());
        this.K = oh5.h.a(new m(this));
        this.L = oh5.h.a(new r(this));
        this.M = new p(this);
        this.N = new o(this);
    }

    public static final /* synthetic */ View x(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMLeftMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        View viewB = uVar.B();
        SnsMethodCalculate.markEndTimeMs("access$getMLeftMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        return viewB;
    }

    public static final /* synthetic */ FrameLayout y(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMSnsAdBrandTopicView$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        FrameLayout frameLayout = uVar.f224266t;
        SnsMethodCalculate.markEndTimeMs("access$getMSnsAdBrandTopicView$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        return frameLayout;
    }

    public final RoundCornerFrameLayout A() {
        SnsMethodCalculate.markStartTimeMs("getMBrandPreludeLayout", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        RoundCornerFrameLayout roundCornerFrameLayout = (RoundCornerFrameLayout) ((oh5.n) this.f224267u).getValue();
        SnsMethodCalculate.markEndTimeMs("getMBrandPreludeLayout", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        return roundCornerFrameLayout;
    }

    public final View B() {
        SnsMethodCalculate.markStartTimeMs("getMLeftMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        View view = (View) ((oh5.n) this.f224270x).getValue();
        SnsMethodCalculate.markEndTimeMs("getMLeftMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        return view;
    }

    public final OverScrollDoubleSideRecyclerView C() {
        SnsMethodCalculate.markStartTimeMs("getMRecyclerView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        OverScrollDoubleSideRecyclerView overScrollDoubleSideRecyclerView = (OverScrollDoubleSideRecyclerView) ((oh5.n) this.f224269w).getValue();
        SnsMethodCalculate.markEndTimeMs("getMRecyclerView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        return overScrollDoubleSideRecyclerView;
    }

    public final View D() {
        SnsMethodCalculate.markStartTimeMs("getMRightMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        View view = (View) ((oh5.n) this.f224271y).getValue();
        SnsMethodCalculate.markEndTimeMs("getMRightMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        return view;
    }

    public final GradientDrawable E(GradientDrawable.Orientation orientation) {
        Resources resources;
        SnsMethodCalculate.markStartTimeMs("getMaskBackground", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        Context context = this.F;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{0, (context == null || (resources = context.getResources()) == null) ? 0 : resources.getColor(R.color.f35332c)});
        gradientDrawable.setGradientType(0);
        SnsMethodCalculate.markEndTimeMs("getMaskBackground", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        return gradientDrawable;
    }

    public final void F(Context context, SnsInfo snsInfo, v vVar) {
        SnsMethodCalculate.markStartTimeMs("initRecycleView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("initRecycleView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            return;
        }
        if (vVar == null) {
            SnsMethodCalculate.markEndTimeMs("initRecycleView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            return;
        }
        if (!this.C) {
            this.C = true;
            OverScrollDoubleSideRecyclerView overScrollDoubleSideRecyclerViewC = C();
            if (overScrollDoubleSideRecyclerViewC != null) {
                overScrollDoubleSideRecyclerViewC.setOverScrollMode(2);
                overScrollDoubleSideRecyclerViewC.setLayoutManager(new LinearLayoutManager(context, 0, false));
                overScrollDoubleSideRecyclerViewC.N(new j(this));
                overScrollDoubleSideRecyclerViewC.f(this.M);
                overScrollDoubleSideRecyclerViewC.setHasFixedSize(true);
                overScrollDoubleSideRecyclerViewC.setItemViewCacheSize(6);
            }
        }
        d dVar = new d(context, snsInfo, vVar, C(), this.D);
        SnsMethodCalculate.markStartTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        dVar.f224237h = this.N;
        SnsMethodCalculate.markEndTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        dVar.setHasStableIds(true);
        OverScrollDoubleSideRecyclerView overScrollDoubleSideRecyclerViewC2 = C();
        if (overScrollDoubleSideRecyclerViewC2 != null) {
            overScrollDoubleSideRecyclerViewC2.setAdapter(dVar);
        }
        SnsMethodCalculate.markEndTimeMs("initRecycleView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        View view;
        Context context;
        y yVarA;
        q84 q84Var;
        q84 q84Var2;
        c2 adapter;
        y yVarA2;
        int i16;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        kotlin.jvm.internal.o.g(model, "model");
        String strJ = j();
        try {
            view = this.f224261o;
        } catch (Throwable th6) {
            pw3.p.c(strJ, th6);
        }
        if (view == null || (context = view.getContext()) == null) {
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        } else {
            this.F = context;
            if (!this.B) {
                SnsMethodCalculate.markStartTimeMs("getMSnsAdBrandTopicStub", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                ViewStub viewStub = (ViewStub) ((oh5.n) this.f224265s).getValue();
                SnsMethodCalculate.markEndTimeMs("getMSnsAdBrandTopicStub", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                this.f224266t = viewInflate instanceof FrameLayout ? (FrameLayout) viewInflate : null;
                this.B = true;
            }
            m2.j(j(), "bindComponentModel, snsId is " + x0.t0(model.field_snsId) + ", isSame is " + z16, null);
            this.f224272z = model;
            v vVar = model.getAdXml().adBrandTopicInfo;
            if (vVar == null) {
                SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            } else {
                this.A = vVar;
                int iU = l0.u(j(), this.F, this.f224262p, this.f224263q);
                this.D = iU;
                SnsMethodCalculate.markStartTimeMs("getMRecyclerViewSpace", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                int iIntValue = ((Number) ((oh5.n) this.L).getValue()).intValue();
                SnsMethodCalculate.markEndTimeMs("getMRecyclerViewSpace", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                this.E = iU + iIntValue;
                RoundCornerFrameLayout roundCornerFrameLayoutA = A();
                if (roundCornerFrameLayoutA != null) {
                    roundCornerFrameLayoutA.setTranslationX(0.0f);
                }
                RoundCornerFrameLayout roundCornerFrameLayoutA2 = A();
                if (roundCornerFrameLayoutA2 != null) {
                    roundCornerFrameLayoutA2.setAlpha(1.0f);
                }
                OverScrollDoubleSideRecyclerView overScrollDoubleSideRecyclerViewC = C();
                if (overScrollDoubleSideRecyclerViewC != null) {
                    overScrollDoubleSideRecyclerViewC.setTranslationX(-this.E);
                }
                OverScrollDoubleSideRecyclerView overScrollDoubleSideRecyclerViewC2 = C();
                if (overScrollDoubleSideRecyclerViewC2 != null) {
                    overScrollDoubleSideRecyclerViewC2.setAlpha(0.0f);
                }
                RoundCornerFrameLayout roundCornerFrameLayoutA3 = A();
                if (roundCornerFrameLayoutA3 != null) {
                    Context context2 = this.F;
                    v vVar2 = this.A;
                    if (vVar2 != null) {
                        SnsMethodCalculate.markStartTimeMs("getContainerCornerRadius", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
                        i16 = vVar2.f224275c;
                        SnsMethodCalculate.markEndTimeMs("getContainerCornerRadius", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
                    } else {
                        i16 = 0;
                    }
                    roundCornerFrameLayoutA3.setRadius(is4.a.b(context2, i16));
                }
                if (oj.C()) {
                    v vVar3 = this.A;
                    if (vVar3 != null && (yVarA2 = vVar3.a()) != null) {
                        SnsMethodCalculate.markStartTimeMs("getBrandPreludeDarkMedia", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.BrandPreludeInfo");
                        q84Var = yVarA2.f224282d;
                        SnsMethodCalculate.markEndTimeMs("getBrandPreludeDarkMedia", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.BrandPreludeInfo");
                        q84Var2 = q84Var;
                    }
                    q84Var2 = null;
                } else {
                    v vVar4 = this.A;
                    if (vVar4 != null && (yVarA = vVar4.a()) != null) {
                        SnsMethodCalculate.markStartTimeMs("getBrandPreludeMedia", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.BrandPreludeInfo");
                        q84Var = yVarA.f224281c;
                        SnsMethodCalculate.markEndTimeMs("getBrandPreludeMedia", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.BrandPreludeInfo");
                        q84Var2 = q84Var;
                    }
                    q84Var2 = null;
                }
                i1 i1VarNa = l4.Na();
                SnsMethodCalculate.markStartTimeMs("getMBrandPreludeIcon", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                ImageView imageView = (ImageView) ((oh5.n) this.f224268v).getValue();
                SnsMethodCalculate.markEndTimeMs("getMBrandPreludeIcon", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                Context context3 = this.F;
                int iHashCode = context3 != null ? context3.hashCode() : 0;
                w6 w6Var = w6.f183866l;
                w6Var.f183871b = model.getTimeLine().CreateTime;
                i1VarNa.Y(q84Var2, imageView, -1, iHashCode, w6Var);
                z();
                View viewB = B();
                if (viewB != null) {
                    viewB.setBackground(E(GradientDrawable.Orientation.RIGHT_LEFT));
                }
                View viewD = D();
                if (viewD != null) {
                    viewD.setBackground(E(GradientDrawable.Orientation.LEFT_RIGHT));
                }
                View viewB2 = B();
                if (viewB2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewB2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewB2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewB2, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewD2 = D();
                if (viewD2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewD2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewD2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewD2, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewB3 = B();
                if (viewB3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewB3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewB3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                    ie0.a.f(viewB3, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
                if (z16) {
                    OverScrollDoubleSideRecyclerView overScrollDoubleSideRecyclerViewC3 = C();
                    if (overScrollDoubleSideRecyclerViewC3 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList4.add(0);
                        Collections.reverse(arrayList4);
                        ie0.a.d(overScrollDoubleSideRecyclerViewC3, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "Undefined", "scrollToPosition", "(I)V");
                        overScrollDoubleSideRecyclerViewC3.Z0(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(overScrollDoubleSideRecyclerViewC3, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "Undefined", "scrollToPosition", "(I)V");
                    }
                    OverScrollDoubleSideRecyclerView overScrollDoubleSideRecyclerViewC4 = C();
                    if (overScrollDoubleSideRecyclerViewC4 != null && (adapter = overScrollDoubleSideRecyclerViewC4.getAdapter()) != null) {
                        adapter.notifyDataSetChanged();
                    }
                } else {
                    F(this.F, model, this.A);
                }
                SnsMethodCalculate.markStartTimeMs("handleInteractType", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                kotlinx.coroutines.x0 x0VarH = h();
                if (x0VarH != null) {
                    o0 o0Var = p1.f293214a;
                    kotlinx.coroutines.l.d(x0VarH, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new i(model, this, null), 2, null);
                }
                SnsMethodCalculate.markEndTimeMs("handleInteractType", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            }
        }
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        super.u((SnsInfo) obj);
        FrameLayout frameLayout = this.f224266t;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        this.G = false;
        this.H = false;
        this.I = false;
        this.f224260J.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
    }

    public final void z() {
        SnsMethodCalculate.markStartTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        if (this.F == null) {
            SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            return;
        }
        v vVar = this.A;
        if (vVar == null) {
            SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            return;
        }
        y yVarA = vVar.a();
        if (yVarA == null) {
            SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getContainerWidth", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
        int i16 = vVar.f224273a;
        SnsMethodCalculate.markEndTimeMs("getContainerWidth", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
        SnsMethodCalculate.markStartTimeMs("getBrandPreludeWidth", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.BrandPreludeInfo");
        int i17 = yVarA.f224283e;
        SnsMethodCalculate.markEndTimeMs("getBrandPreludeWidth", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.BrandPreludeInfo");
        if (i16 <= 0 || i17 <= 0) {
            m2.e(j(), "adBrandTopicWidth or brandPreludeWidth <= 0", null);
            SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            return;
        }
        FrameLayout frameLayout = this.f224266t;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int i18 = this.D;
            marginLayoutParams.width = i18;
            SnsMethodCalculate.markStartTimeMs("getContainerHeight", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
            int i19 = vVar.f224274b;
            SnsMethodCalculate.markEndTimeMs("getContainerHeight", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
            marginLayoutParams.height = (i18 * i19) / i16;
        }
        RoundCornerFrameLayout roundCornerFrameLayoutA = A();
        ViewGroup.LayoutParams layoutParams2 = roundCornerFrameLayoutA != null ? roundCornerFrameLayoutA.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            int i26 = (this.D * i17) / i16;
            marginLayoutParams2.width = i26;
            SnsMethodCalculate.markStartTimeMs("getBrandPreludeHeight", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.BrandPreludeInfo");
            int i27 = yVarA.f224284f;
            SnsMethodCalculate.markEndTimeMs("getBrandPreludeHeight", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.BrandPreludeInfo");
            marginLayoutParams2.height = (i26 * i27) / i17;
        }
        View viewB = B();
        ViewGroup.LayoutParams layoutParams3 = viewB != null ? viewB.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            int i28 = (this.D * 28) / i16;
            marginLayoutParams3.width = i28;
            marginLayoutParams3.height = (i28 * 73) / 28;
        }
        View viewD = D();
        ViewGroup.LayoutParams layoutParams4 = viewD != null ? viewD.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams4 != null) {
            int i29 = this.D;
            int i36 = (i29 * 28) / i16;
            marginLayoutParams4.width = i36;
            marginLayoutParams4.height = (i36 * 73) / 28;
            marginLayoutParams4.leftMargin = i29 - i36;
        }
        FrameLayout frameLayout2 = this.f224266t;
        if (frameLayout2 != null) {
            frameLayout2.requestLayout();
        }
        FrameLayout frameLayout3 = this.f224266t;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
    }
}
