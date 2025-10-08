package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FeedMegaVideoAnimPlayEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class FinderFeedMegaVideoBtnAnimUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public RecyclerView f125523d;

    /* renamed from: e, reason: collision with root package name */
    public View f125524e;

    /* renamed from: f, reason: collision with root package name */
    public int f125525f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f125526g;

    /* renamed from: h, reason: collision with root package name */
    public final ValueAnimator f125527h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f125528i;

    /* renamed from: m, reason: collision with root package name */
    public final FinderFeedMegaVideoBtnAnimUIC$videoFinishListener$1 f125529m;

    /* renamed from: n, reason: collision with root package name */
    public final FinderFeedMegaVideoBtnAnimUIC$lifecycleObserver$1 f125530n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC$videoFinishListener$1] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC$lifecycleObserver$1] */
    public FinderFeedMegaVideoBtnAnimUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f125527h = valueAnimatorOfFloat;
        this.f125528i = true;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125529m = new IListener<FeedMegaVideoAnimPlayEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC$videoFinishListener$1
            {
                this.__eventId = -1291074182;
            }

            /* JADX WARN: Code restructure failed: missing block: B:40:0x008a, code lost:
            
                if (r11.f212919c == false) goto L44;
             */
            /* JADX WARN: Code restructure failed: missing block: B:41:0x008c, code lost:
            
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedMegaVideoBtnAnimUIC", "reset mega video anim status, feedId = " + r11.f212917a, null);
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
            
                if (r0.f125528i == false) goto L62;
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
            
                r8.f355559d = false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x00a9, code lost:
            
                if (r11.f212920d == false) goto L47;
             */
            /* JADX WARN: Code restructure failed: missing block: B:46:0x00ab, code lost:
            
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedMegaVideoBtnAnimUIC", "video is completed, feedId = " + r11.f212917a, null);
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x00c1, code lost:
            
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedMegaVideoBtnAnimUIC", "start finder feed mega video button anim, feedId = " + r11.f212917a, null);
                ah0.v.V(new com.tencent.mm.plugin.finder.viewmodel.component.md(r7, r0));
             */
            /* JADX WARN: Code restructure failed: missing block: B:48:0x00de, code lost:
            
                if (r8.f355559d != false) goto L62;
             */
            /* JADX WARN: Code restructure failed: missing block: B:49:0x00e0, code lost:
            
                r15 = r0.getActivity();
                kotlin.jvm.internal.o.g(r15, "activity");
                r15 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(r15).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                r0 = fk2.g5.f230342a;
                r0 = ah0.v.t(r8.getItemId());
                r1 = r15.getString(0);
                r3 = "";
             */
            /* JADX WARN: Code restructure failed: missing block: B:50:0x010b, code lost:
            
                if (r1 != null) goto L52;
             */
            /* JADX WARN: Code restructure failed: missing block: B:51:0x010d, code lost:
            
                r1 = "";
             */
            /* JADX WARN: Code restructure failed: missing block: B:52:0x010e, code lost:
            
                r4 = r15.getString(1);
             */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x0112, code lost:
            
                if (r4 != null) goto L55;
             */
            /* JADX WARN: Code restructure failed: missing block: B:54:0x0114, code lost:
            
                r4 = "";
             */
            /* JADX WARN: Code restructure failed: missing block: B:55:0x0115, code lost:
            
                r15 = r15.getString(2);
             */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x011a, code lost:
            
                if (r15 != null) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:58:0x011d, code lost:
            
                r3 = r15;
             */
            /* JADX WARN: Code restructure failed: missing block: B:59:0x011e, code lost:
            
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21412, r0, r1, r4, r3);
                r8.f355559d = true;
             */
            /* JADX WARN: Removed duplicated region for block: B:60:0x012c  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x012e A[LOOP:0: B:11:0x0027->B:61:0x012e, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0132 A[EDGE_INSN: B:65:0x0132->B:62:0x0132 BREAK  A[LOOP:0: B:11:0x0027->B:61:0x012e], SYNTHETIC] */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r15) {
                /*
                    Method dump skipped, instructions count: 307
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC$videoFinishListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f125530n = new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC$lifecycleObserver$1
            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
            public final void onDestroy() {
                FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = this.f125531d;
                finderFeedMegaVideoBtnAnimUIC.f125529m.dead();
                finderFeedMegaVideoBtnAnimUIC.getActivity().getLifecycle().c(this);
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
            public final void onPause() {
                FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = this.f125531d;
                finderFeedMegaVideoBtnAnimUIC.f125529m.dead();
                finderFeedMegaVideoBtnAnimUIC.f125528i = false;
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
            public final void onResume() {
                FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = this.f125531d;
                finderFeedMegaVideoBtnAnimUIC.f125529m.alive();
                finderFeedMegaVideoBtnAnimUIC.f125528i = true;
            }
        };
    }

    public static final int B3(FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC, float f16, int i16, int i17) {
        finderFeedMegaVideoBtnAnimUIC.getClass();
        int iRed = Color.red(i16);
        int iBlue = Color.blue(i16);
        int iGreen = Color.green(i16);
        int iRed2 = Color.red(i17);
        return Color.rgb(iRed + ((int) ((iRed2 - iRed) * f16)), iGreen + ((int) (f16 * (Color.green(i17) - iGreen))), iBlue + ((int) ((Color.blue(i17) - iBlue) * f16)));
    }

    public final void C3(RecyclerView rv5) {
        kotlin.jvm.internal.o.g(rv5, "rv");
        this.f125523d = rv5;
        if (!this.f125526g) {
            alive();
        }
        this.f125526g = true;
        getActivity().getLifecycle().a(this.f125530n);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC$videoFinishListener$1] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC$lifecycleObserver$1] */
    public FinderFeedMegaVideoBtnAnimUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f125527h = valueAnimatorOfFloat;
        this.f125528i = true;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125529m = new IListener<FeedMegaVideoAnimPlayEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC$videoFinishListener$1
            {
                this.__eventId = -1291074182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    Method dump skipped, instructions count: 307
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC$videoFinishListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f125530n = new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC$lifecycleObserver$1
            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
            public final void onDestroy() {
                FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = this.f125531d;
                finderFeedMegaVideoBtnAnimUIC.f125529m.dead();
                finderFeedMegaVideoBtnAnimUIC.getActivity().getLifecycle().c(this);
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
            public final void onPause() {
                FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = this.f125531d;
                finderFeedMegaVideoBtnAnimUIC.f125529m.dead();
                finderFeedMegaVideoBtnAnimUIC.f125528i = false;
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
            public final void onResume() {
                FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = this.f125531d;
                finderFeedMegaVideoBtnAnimUIC.f125529m.alive();
                finderFeedMegaVideoBtnAnimUIC.f125528i = true;
            }
        };
    }
}
