package rq0;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.PlaybackTimelineToolbar;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class gb extends ao0.p {
    public TextView A;
    public WeImageView B;
    public WeImageView C;
    public WeImageView D;
    public PlaybackTimelineToolbar E;
    public FrameLayout F;
    public ao0.g0 G;
    public final SpannableStringBuilder H;
    public final oh5.g I;

    /* renamed from: J */
    public final oh5.g f347978J;
    public final oh5.g K;
    public final oh5.g L;
    public MJTime M;
    public final db N;
    public final oh5.g P;
    public final oh5.g Q;
    public final ph5.q R;
    public boolean S;

    /* renamed from: w */
    public final oh5.g f347979w;

    /* renamed from: x */
    public final int f347980x;

    /* renamed from: y */
    public final int f347981y;

    /* renamed from: z */
    public View f347982z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f347979w = oh5.h.a(new ab(this));
        this.f347980x = js4.m.a(getContext()).getDimensionPixelSize(R.dimen.agr);
        this.f347981y = js4.m.a(getContext()).getDimensionPixelSize(R.dimen.agq);
        this.G = new ao0.d0(false);
        this.H = new SpannableStringBuilder();
        this.I = oh5.h.a(new na(this));
        this.f347978J = oh5.h.a(new pa(this));
        this.K = oh5.h.a(fb.f347944d);
        this.L = oh5.h.a(eb.f347909d);
        MJTime InvalidTime = MJTime.InvalidTime;
        kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
        this.M = InvalidTime;
        this.N = new db(this);
        this.P = oh5.h.a(new qa(this));
        this.Q = oh5.h.a(new oa(this));
        this.R = new ph5.q();
        this.S = true;
    }

    public static final MJTime O3(gb gbVar, float f16) {
        MJTime mJTime = (MJTime) gbVar.G3().D.getValue();
        if (mJTime == null) {
            MJTime InvalidTime = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
            return InvalidTime;
        }
        MJTime mJTimeMulti = mJTime.multi(f16);
        kotlin.jvm.internal.o.f(mJTimeMulti, "multi(...)");
        return mJTimeMulti;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void P3(rq0.gb r3, com.tencent.maas.model.time.MJTime r4, com.tencent.maas.model.time.MJTime r5) {
        /*
            rq0.pb r0 = r3.L3()
            pq0.a0 r0 = r0.f348262w
            r1 = 0
            if (r0 == 0) goto Le
            pq0.r r0 = r0.n()
            goto Lf
        Le:
            r0 = r1
        Lf:
            boolean r2 = r0 instanceof pq0.f
            if (r2 == 0) goto L16
            r1 = r0
            pq0.f r1 = (pq0.f) r1
        L16:
            if (r1 == 0) goto L1e
            boolean r0 = r1.f329813i
            r1 = 1
            if (r0 != r1) goto L1e
            goto L1f
        L1e:
            r1 = 0
        L1f:
            if (r1 == 0) goto L22
            goto L3e
        L22:
            rq0.y8 r0 = r3.G3()
            boolean r0 = r0.R
            if (r0 == 0) goto L2b
            goto L3e
        L2b:
            if (r4 == 0) goto L3e
            boolean r0 = r4.isNumeric()
            if (r0 == 0) goto L3e
            if (r5 == 0) goto L3e
            boolean r0 = r5.isNumeric()
            if (r0 == 0) goto L3e
            r3.Y3(r4, r5)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.gb.P3(rq0.gb, com.tencent.maas.model.time.MJTime, com.tencent.maas.model.time.MJTime):void");
    }

    public final c5 Q3() {
        return (c5) ((oh5.n) this.f347979w).getValue();
    }

    public final MJTime R3() {
        MJTime mJTimeC4 = G3().c4();
        if (!mJTimeC4.isNumeric()) {
            MJTime InvalidTime = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
            return InvalidTime;
        }
        if (this.E == null) {
            kotlin.jvm.internal.o.o("timelineToolbar");
            throw null;
        }
        MJTime mJTimeMulti = mJTimeC4.multi(r1.getPercent());
        kotlin.jvm.internal.o.f(mJTimeMulti, "multi(...)");
        return mJTimeMulti;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x001f, code lost:
    
        if (((ao0.d0) r0).f8192b != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int S3() {
        /*
            r2 = this;
            ao0.g0 r0 = r2.G
            boolean r1 = r0 instanceof ao0.c0
            if (r1 == 0) goto L8
            r1 = 1
            goto La
        L8:
            boolean r1 = r0 instanceof ao0.f0
        La:
            if (r1 == 0) goto Ld
            goto L21
        Ld:
            boolean r1 = r0 instanceof ao0.e0
            if (r1 == 0) goto L17
            ao0.e0 r0 = (ao0.e0) r0
            r0.getClass()
            goto L24
        L17:
            boolean r1 = r0 instanceof ao0.d0
            if (r1 == 0) goto L26
            ao0.d0 r0 = (ao0.d0) r0
            boolean r0 = r0.f8192b
            if (r0 == 0) goto L24
        L21:
            int r0 = r2.f347980x
            goto L25
        L24:
            r0 = 0
        L25:
            return r0
        L26:
            oh5.j r0 = new oh5.j
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.gb.S3():int");
    }

    public final void T3() {
        View viewFindViewById = findViewById(R.id.qbq);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.qbt);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = findViewById(R.id.qbr);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void U3(boolean z16) {
        if (z16) {
            View viewFindViewById = findViewById(R.id.q3b);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = findViewById(R.id.q3b);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById3 = findViewById(R.id.q52);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById4 = findViewById(R.id.q4z);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById5 = findViewById(R.id.q51);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById6 = findViewById(R.id.q50);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewFindViewById6, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "hideTimelineBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void V3(ao0.g0 type) {
        kotlin.jvm.internal.o.g(type, "type");
        if (this.G.f8197a != type.f8197a) {
            this.G = type;
            Objects.toString(type);
            int i16 = this.G.f8197a;
            if (i16 == 1) {
                U3(((ao0.d0) type).f8192b);
                T3();
            } else if (i16 == 2) {
                W3();
                U3(false);
            } else if (i16 == 4) {
                X3();
                T3();
            } else if (i16 == 6) {
                W3();
                X3();
            }
        }
        if (type instanceof ao0.f0) {
            a4(((ao0.f0) type).f8195b);
        }
        if (type instanceof ao0.c0) {
            a4(((ao0.c0) type).f8190b);
        }
    }

    public final void W3() {
        FrameLayout frameLayout = this.F;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("vThumbLayout");
            throw null;
        }
        int height = frameLayout.getHeight();
        int i16 = this.f347981y;
        if (height != i16) {
            FrameLayout frameLayout2 = this.F;
            if (frameLayout2 == null) {
                kotlin.jvm.internal.o.o("vThumbLayout");
                throw null;
            }
            frameLayout2.getLayoutParams().height = i16;
        }
        View viewFindViewById = findViewById(R.id.qbq);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.qbt);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = findViewById(R.id.qbr);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void X3() {
        View view = this.f347982z;
        if (view == null) {
            kotlin.jvm.internal.o.o("timelineBgView");
            throw null;
        }
        int height = view.getHeight();
        int i16 = this.f347980x;
        if (height != i16) {
            View view2 = this.f347982z;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("timelineBgView");
                throw null;
            }
            view2.getLayoutParams().height = i16;
        }
        View viewFindViewById = findViewById(R.id.q3b);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showTimelineBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showTimelineBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.q52);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showTimelineBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showTimelineBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = findViewById(R.id.q4z);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showTimelineBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC", "showTimelineBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void Y3(MJTime mjTime, MJTime duration) {
        kotlin.jvm.internal.o.g(mjTime, "mjTime");
        kotlin.jvm.internal.o.g(duration, "duration");
        long milliseconds = (long) mjTime.toMilliseconds();
        long milliseconds2 = (long) duration.toMilliseconds();
        String strD = ao0.v.d(milliseconds);
        String str = strD + " / " + ao0.v.d(milliseconds2);
        SpannableStringBuilder timeSpanBuilder = this.H;
        timeSpanBuilder.clear();
        timeSpanBuilder.append((CharSequence) str);
        timeSpanBuilder.setSpan((ForegroundColorSpan) ((oh5.n) this.I).getValue(), 0, strD.length(), 34);
        timeSpanBuilder.setSpan((ForegroundColorSpan) ((oh5.n) this.f347978J).getValue(), strD.length(), str.length(), 34);
        TextView textView = this.A;
        if (textView == null) {
            kotlin.jvm.internal.o.o("timelineTimeView");
            throw null;
        }
        textView.setText(timeSpanBuilder);
        if (!ao0.v.c(mjTime, 4L)) {
            PlaybackTimelineToolbar playbackTimelineToolbar = this.E;
            if (playbackTimelineToolbar == null) {
                kotlin.jvm.internal.o.o("timelineToolbar");
                throw null;
            }
            if (playbackTimelineToolbar.getWidth() > 0 && !playbackTimelineToolbar.F) {
                int width = playbackTimelineToolbar.getWidth();
                playbackTimelineToolbar.A.setMax(width);
                playbackTimelineToolbar.E(width * (milliseconds / milliseconds2));
            }
        }
        c5 c5VarQ3 = Q3();
        c5VarQ3.getClass();
        kotlin.jvm.internal.o.g(timeSpanBuilder, "timeSpanBuilder");
        TextView textView2 = c5VarQ3.M;
        if (textView2 != null) {
            textView2.setText(timeSpanBuilder);
        } else {
            kotlin.jvm.internal.o.o("tvPlayerTime");
            throw null;
        }
    }

    public final void a4(boolean z16) {
        if (z16) {
            WeImageView weImageView = this.C;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("revokeButton");
                throw null;
            }
            weImageView.setVisibility(0);
            WeImageView weImageView2 = this.D;
            if (weImageView2 != null) {
                weImageView2.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("recoverButton");
                throw null;
            }
        }
        WeImageView weImageView3 = this.C;
        if (weImageView3 == null) {
            kotlin.jvm.internal.o.o("revokeButton");
            throw null;
        }
        weImageView3.setVisibility(4);
        WeImageView weImageView4 = this.D;
        if (weImageView4 != null) {
            weImageView4.setVisibility(4);
        } else {
            kotlin.jvm.internal.o.o("recoverButton");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        yo0.d dVarK4 = Q3().k4();
        dVarK4.getClass();
        db change = this.N;
        kotlin.jvm.internal.o.g(change, "change");
        ArrayList arrayList = dVarK4.f438116a;
        if (arrayList.contains(change)) {
            arrayList.remove(change);
        }
    }

    @Override // ao0.p, com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        Q3().k4().a(this.N);
        View viewFindViewById = findViewById(R.id.qbp);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        PlaybackTimelineToolbar playbackTimelineToolbar = (PlaybackTimelineToolbar) viewFindViewById;
        this.E = playbackTimelineToolbar;
        View viewFindViewById2 = playbackTimelineToolbar.findViewById(R.id.qbt);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.F = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = playbackTimelineToolbar.findViewById(R.id.q3b);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f347982z = viewFindViewById3;
        View viewFindViewById4 = playbackTimelineToolbar.findViewById(R.id.q52);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.A = (TextView) viewFindViewById4;
        View viewFindViewById5 = playbackTimelineToolbar.findViewById(R.id.q4z);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.B = (WeImageView) viewFindViewById5;
        View viewFindViewById6 = playbackTimelineToolbar.findViewById(R.id.q51);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.C = (WeImageView) viewFindViewById6;
        View viewFindViewById7 = playbackTimelineToolbar.findViewById(R.id.q50);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.D = (WeImageView) viewFindViewById7;
        V3(new ao0.e0(false));
        PlaybackTimelineToolbar playbackTimelineToolbar2 = this.E;
        if (playbackTimelineToolbar2 == null) {
            kotlin.jvm.internal.o.o("timelineToolbar");
            throw null;
        }
        playbackTimelineToolbar2.setOnSeekBarChangeListener(new cb(this));
        WeImageView weImageView = this.B;
        if (weImageView == null) {
            kotlin.jvm.internal.o.o("timelinePlayButton");
            throw null;
        }
        weImageView.setOnClickListener(new xa(this));
        WeImageView weImageView2 = this.C;
        if (weImageView2 == null) {
            kotlin.jvm.internal.o.o("revokeButton");
            throw null;
        }
        weImageView2.setOnClickListener(new ya(this));
        WeImageView weImageView3 = this.D;
        if (weImageView3 == null) {
            kotlin.jvm.internal.o.o("recoverButton");
            throw null;
        }
        weImageView3.setOnClickListener(new za(this));
        G3().A.observe(getActivity(), new ra(this));
        G3().D.observe(getActivity(), new sa(this));
        G3().F.observe(getActivity(), new ta(this));
    }
}
