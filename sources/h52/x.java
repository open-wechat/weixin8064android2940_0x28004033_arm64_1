package h52;

import ah0.v;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.window.layout.WindowMetricsCalculator;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.network.s0;
import com.tencent.mm.plugin.scanner.word.ImageWordScanDetailEngine;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import dl.ct;
import h52.w;
import kotlin.jvm.internal.o;
import oh5.f0;
import w80.z1;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f259157a;

    /* renamed from: b, reason: collision with root package name */
    public final p f259158b;

    /* renamed from: c, reason: collision with root package name */
    public final io3.g f259159c;

    /* renamed from: d, reason: collision with root package name */
    public final o f259160d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f259161e;

    /* renamed from: f, reason: collision with root package name */
    public io3.h f259162f;

    /* renamed from: g, reason: collision with root package name */
    public int f259163g;

    /* renamed from: h, reason: collision with root package name */
    public String f259164h;

    /* renamed from: i, reason: collision with root package name */
    public int f259165i;

    /* renamed from: j, reason: collision with root package name */
    public ImageView f259166j;

    /* renamed from: k, reason: collision with root package name */
    public ImageView f259167k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f259168l;

    /* renamed from: m, reason: collision with root package name */
    public final ValueAnimator f259169m;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f259170n;

    /* renamed from: o, reason: collision with root package name */
    public final s0 f259171o;

    /* renamed from: p, reason: collision with root package name */
    public ym3.c f259172p;

    /* renamed from: q, reason: collision with root package name */
    public long f259173q;

    /* renamed from: r, reason: collision with root package name */
    public final ym3.e f259174r;

    public x(MMActivity activity, p callback, io3.g engineCallBack, o imageOCRCallback, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(engineCallBack, "engineCallBack");
        kotlin.jvm.internal.o.g(imageOCRCallback, "imageOCRCallback");
        this.f259157a = activity;
        this.f259158b = callback;
        this.f259159c = engineCallBack;
        this.f259160d = imageOCRCallback;
        this.f259161e = z16;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        kotlin.jvm.internal.o.f(valueAnimatorOfFloat, "ofFloat(...)");
        this.f259169m = valueAnimatorOfFloat;
        final b0 b0Var = b0.f50648d;
        IListener<ScanTranslationResultEvent> iListener = new IListener<ScanTranslationResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.ui.commentimage.menu.FinderCommentImageTransAndOcrLogic$scanTranslationResultEventListener$1
            {
                this.__eventId = -1699517927;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ScanTranslationResultEvent event = (ScanTranslationResultEvent) iEvent;
                o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("scanTranslationResult ");
                ct ctVar = event.f52085g;
                sb6.append(ctVar.f212513a);
                sb6.append(", ");
                sb6.append(ctVar.f212515c);
                m2.j("FinderCommentImageTransAndOcrLogic", sb6.toString(), null);
                v.V(new w(this.f104110d, event));
                return true;
            }
        };
        this.f259170n = iListener;
        this.f259171o = new v(this);
        this.f259174r = new q(this);
        View viewFindViewById = activity.findViewById(R.id.ma9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f259167k = (ImageView) viewFindViewById;
        View viewFindViewById2 = activity.findViewById(R.id.ma7);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f259168l = (ImageView) viewFindViewById2;
        View viewFindViewById3 = activity.findViewById(R.id.ma_);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f259166j = (ImageView) viewFindViewById3;
        ImageView imageView = this.f259168l;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("cancelTranslationBtn");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin += oj.j(activity);
        ImageView imageView2 = this.f259168l;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("cancelTranslationBtn");
            throw null;
        }
        imageView2.setLayoutParams(layoutParams2);
        ImageView imageView3 = this.f259168l;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("cancelTranslationBtn");
            throw null;
        }
        imageView3.setOnClickListener(new s(this));
        valueAnimatorOfFloat.setDuration(5000L);
        valueAnimatorOfFloat.addListener(new r(this, this));
        valueAnimatorOfFloat.addUpdateListener(new t(this, WindowMetricsCalculator.INSTANCE.getOrCreate().computeCurrentWindowMetrics(activity).getBounds().height()));
        iListener.alive();
    }

    public static final void a(x xVar) {
        ImageView imageView = xVar.f259166j;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
        imageView.setVisibility(8);
        ImageView imageView2 = xVar.f259167k;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("scanTransLayer");
            throw null;
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = xVar.f259168l;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("cancelTranslationBtn");
            throw null;
        }
        imageView3.setVisibility(8);
        ValueAnimator valueAnimator = xVar.f259169m;
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(0);
        valueAnimator.end();
    }

    public final boolean b() {
        ym3.c cVar = this.f259172p;
        if (cVar == null) {
            return false;
        }
        if (cVar == null) {
            kotlin.jvm.internal.o.o("imageOCRHelper");
            throw null;
        }
        if (((qn3.l) cVar).c()) {
            return false;
        }
        ((j) this.f259160d).a();
        ym3.c cVar2 = this.f259172p;
        if (cVar2 == null) {
            kotlin.jvm.internal.o.o("imageOCRHelper");
            throw null;
        }
        if (!((qn3.l) cVar2).b(this.f259173q)) {
            return false;
        }
        this.f259173q = 0L;
        return true;
    }

    public final void c() {
        this.f259165i = 0;
        ImageView imageView = this.f259166j;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
        imageView.setVisibility(8);
        ImageView imageView2 = this.f259167k;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("scanTransLayer");
            throw null;
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = this.f259168l;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("cancelTranslationBtn");
            throw null;
        }
        imageView3.setVisibility(8);
        ValueAnimator valueAnimator = this.f259169m;
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(0);
        valueAnimator.end();
    }

    public final void d(String imgPath) {
        f0 f0Var;
        kotlin.jvm.internal.o.g(imgPath, "imgPath");
        MMActivity mMActivity = this.f259157a;
        if (mMActivity.isFinishing()) {
            return;
        }
        if (this.f259162f == null) {
            bv4.m mVarC = n0.c(z1.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            this.f259162f = new ImageWordScanDetailEngine(mMActivity);
        }
        io3.h hVar = this.f259162f;
        if (hVar != null) {
            ((ImageWordScanDetailEngine) hVar).b(imgPath, this.f259159c);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("FinderCommentImageTransAndOcrLogic", "scanEngine is null!!", null);
        }
    }
}
