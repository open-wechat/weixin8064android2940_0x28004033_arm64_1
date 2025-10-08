package s65;

import android.content.Context;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import com.tencent.mm.R;
import com.tencent.mm.view.EmojiPanelSlideIndicatorView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes10.dex */
public final class f0 implements com.tencent.mm.pluginsdk.ui.n1 {

    /* renamed from: a */
    public final Context f352413a;

    /* renamed from: b */
    public final dq.h f352414b;

    /* renamed from: c */
    public View f352415c;

    /* renamed from: d */
    public float f352416d;

    /* renamed from: e */
    public com.tencent.mm.pluginsdk.ui.m1 f352417e;

    /* renamed from: f */
    public VelocityTracker f352418f;

    /* renamed from: g */
    public final int f352419g;

    /* renamed from: h */
    public int f352420h;

    /* renamed from: i */
    public final int f352421i;

    /* renamed from: j */
    public final OverScroller f352422j;

    /* renamed from: k */
    public boolean f352423k;

    /* renamed from: l */
    public final int f352424l;

    /* renamed from: m */
    public di5.a f352425m;

    /* renamed from: n */
    public boolean f352426n;

    /* renamed from: o */
    public boolean f352427o;

    /* renamed from: p */
    public int f352428p;

    /* renamed from: q */
    public final Set f352429q;

    /* renamed from: r */
    public boolean f352430r;

    /* renamed from: s */
    public int f352431s;

    /* renamed from: t */
    public iq.e f352432t;

    public f0(Context context, dq.h config) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        this.f352413a = context;
        this.f352414b = config;
        this.f352420h = -1;
        this.f352423k = true;
        this.f352424l = context.getResources().getDimensionPixelOffset(R.dimen.bo);
        this.f352429q = new LinkedHashSet();
        this.f352430r = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f352419g = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f352421i = viewConfiguration.getScaledTouchSlop();
        this.f352422j = new OverScroller(context, z.f352727a);
    }

    public final void a() {
        OverScroller overScroller = this.f352422j;
        if (overScroller.computeScrollOffset()) {
            d(overScroller.getCurrY());
            com.tencent.mm.pluginsdk.ui.m1 m1Var = this.f352417e;
            if (m1Var != null) {
                m1Var.a(this.f352431s);
            }
            if (!overScroller.isFinished()) {
                View view = this.f352415c;
                if (view != null) {
                    Runnable runnable = new Runnable() { // from class: s65.b0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f352349d.a();
                        }
                    };
                    WeakHashMap weakHashMap = g4.o1.f235921a;
                    g4.x0.m(view, runnable);
                    return;
                }
                return;
            }
            int i16 = this.f352431s;
            int i17 = this.f352428p;
            this.f352414b.f215350n = i16 == i17;
            com.tencent.mm.pluginsdk.ui.m1 m1Var2 = this.f352417e;
            if (m1Var2 != null) {
                m1Var2.b(i16 == i17);
            }
            di5.a aVar = this.f352425m;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    public void b(int i16, int i17, int i18) {
        int i19 = this.f352424l;
        this.f352428p = (i16 - i19) + i18 > i17 ? ((i16 - i17) - i19) - i18 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPanelDragIndicator", "determineExtent: parentHeight=" + i16 + ", collapsedHeight=" + i17 + ", inputHeight=" + i18 + ", maxExtendedHeight=" + this.f352428p, null);
    }

    public boolean c() {
        return this.f352427o || !this.f352422j.isFinished() || this.f352431s > 0;
    }

    public void d(int i16) {
        this.f352431s = i16;
        boolean z16 = i16 == 0;
        if (this.f352430r != z16) {
            Set set = this.f352429q;
            if (z16) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    EmojiPanelSlideIndicatorView emojiPanelSlideIndicatorView = (EmojiPanelSlideIndicatorView) ((a0) it.next());
                    emojiPanelSlideIndicatorView.f199987e = false;
                    emojiPanelSlideIndicatorView.setContentDescription(emojiPanelSlideIndicatorView.getResources().getString(R.string.by8));
                    emojiPanelSlideIndicatorView.notifySubtreeAccessibilityStateChanged(emojiPanelSlideIndicatorView, emojiPanelSlideIndicatorView, 4);
                }
            } else {
                Iterator it5 = set.iterator();
                while (it5.hasNext()) {
                    EmojiPanelSlideIndicatorView emojiPanelSlideIndicatorView2 = (EmojiPanelSlideIndicatorView) ((a0) it5.next());
                    emojiPanelSlideIndicatorView2.f199987e = true;
                    emojiPanelSlideIndicatorView2.setContentDescription(emojiPanelSlideIndicatorView2.getResources().getString(R.string.by7));
                    emojiPanelSlideIndicatorView2.notifySubtreeAccessibilityStateChanged(emojiPanelSlideIndicatorView2, emojiPanelSlideIndicatorView2, 4);
                }
            }
        }
        this.f352430r = z16;
    }

    public final void e(int i16, int i17) {
        int i18 = i16 - this.f352431s;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPanelDragIndicator", "settle, target: " + i16 + ", duration: " + i17 + ", dy: " + i18, null);
        OverScroller overScroller = this.f352422j;
        overScroller.forceFinished(true);
        overScroller.startScroll(0, this.f352431s, 0, i18, i17);
        View view = this.f352415c;
        if (view != null) {
            Runnable runnable = new Runnable() { // from class: s65.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f352398d.a();
                }
            };
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.x0.m(view, runnable);
        }
    }
}
