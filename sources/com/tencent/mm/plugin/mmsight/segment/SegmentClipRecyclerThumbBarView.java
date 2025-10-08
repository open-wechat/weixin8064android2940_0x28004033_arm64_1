package com.tencent.mm.plugin.mmsight.segment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002:\u0006%&'()*B\u001d\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"B%\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010#\u001a\u00020\u0003\u00a2\u0006\u0004\b!\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0003H\u0016J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R3\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n`\u00178\u0006\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006+"}, d2 = {"Lcom/tencent/mm/plugin/mmsight/segment/SegmentClipRecyclerThumbBarView;", "Landroid/widget/RelativeLayout;", "Lcom/tencent/mm/plugin/mmsight/segment/f;", "", "getThumbHeight", "", "duration", "Loh5/f0;", "setTotalDurationMs", "getDurationMs", "", "durationSecond", "setClipWindowDuration", "count", "setMinThumbViewCountForWindow", "Lcom/tencent/mm/plugin/mmsight/segment/g;", "preparedListener", "setOnPreparedListener", "Lcom/tencent/mm/plugin/mmsight/segment/e;", "l", "setSegmentThumbBarTouchListener", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "w", "Ljava/util/HashMap;", "getMediaItemStartTimeMsPositionMap", "()Ljava/util/HashMap;", "mediaItemStartTimeMsPositionMap", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/mmsight/segment/p0", "com/tencent/mm/plugin/mmsight/segment/q0", "com/tencent/mm/plugin/mmsight/segment/r0", "com/tencent/mm/plugin/mmsight/segment/s0", "com/tencent/mm/plugin/mmsight/segment/t0", "com/tencent/mm/plugin/mmsight/segment/u0", "plugin-mmsightui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SegmentClipRecyclerThumbBarView extends RelativeLayout implements f {
    public final e1 A;
    public final t0 B;

    /* renamed from: d */
    public int f140105d;

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f140106e;

    /* renamed from: f */
    public String f140107f;

    /* renamed from: g */
    public int f140108g;

    /* renamed from: h */
    public int f140109h;

    /* renamed from: i */
    public int f140110i;

    /* renamed from: m */
    public int f140111m;

    /* renamed from: n */
    public g f140112n;

    /* renamed from: o */
    public e f140113o;

    /* renamed from: p */
    public RecyclerView f140114p;

    /* renamed from: q */
    public SegmentClipWindow f140115q;

    /* renamed from: r */
    public SegmentClipTimeCursorView f140116r;

    /* renamed from: s */
    public TextView f140117s;

    /* renamed from: t */
    public TextView f140118t;

    /* renamed from: u */
    public int f140119u;

    /* renamed from: v */
    public double f140120v;

    /* renamed from: w, reason: from kotlin metadata */
    public final HashMap mediaItemStartTimeMsPositionMap;

    /* renamed from: x */
    public l65.k f140122x;

    /* renamed from: y */
    public List f140123y;

    /* renamed from: z */
    public final HashSet f140124z;

    public SegmentClipRecyclerThumbBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private final int getThumbHeight() {
        return is4.a.f(getContext(), R.dimen.ad8);
    }

    public final int a() {
        int i16 = this.f140109h;
        if (i16 == ((int) (this.f140120v * 1000))) {
            return this.f140105d;
        }
        if (i16 > 0) {
            return Math.max(0, (int) Math.floor(i16 / this.f140108g));
        }
        return 0;
    }

    public void b(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        SegmentClipTimeCursorView segmentClipTimeCursorView = this.f140116r;
        if (segmentClipTimeCursorView != null) {
            segmentClipTimeCursorView.setVisibility(4);
        }
        String strR = is4.a.r(getContext(), R.string.gga);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        d(true, strR, this.f140119u);
        this.f140107f = path;
        int thumbHeight = getThumbHeight();
        this.f140110i = thumbHeight;
        if (this.f140111m <= 0) {
            this.f140111m = (thumbHeight * 9) / 16;
        }
        this.f140119u = (getWidth() - (this.f140105d * this.f140111m)) / 2;
        m2.j("MicroMsg.SegmentClip.RecyclerThumbBarView", "thumb size=[" + this.f140111m + ',' + this.f140110i + "], layout width=" + getWidth() + ", HorizontalPadding=" + this.f140119u, null);
        RecyclerView recyclerView = this.f140114p;
        if ((recyclerView != null ? recyclerView.getAdapter() : null) == null) {
            RecyclerView recyclerView2 = this.f140114p;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.B);
            }
            setClipToPadding(false);
            setClipChildren(false);
            RecyclerView recyclerView3 = this.f140114p;
            if (recyclerView3 != null) {
                recyclerView3.setClipChildren(false);
            }
            RecyclerView recyclerView4 = this.f140114p;
            if (recyclerView4 != null) {
                recyclerView4.setClipToPadding(false);
            }
        }
        RecyclerView recyclerView5 = this.f140114p;
        if (recyclerView5 != null) {
            int i16 = this.f140119u;
            recyclerView5.setPadding(i16, 0, i16, 0);
        }
        SegmentClipWindow segmentClipWindow = this.f140115q;
        int borderWidth = segmentClipWindow != null ? segmentClipWindow.getBorderWidth() : 0;
        int i17 = this.f140119u;
        int i18 = borderWidth / 2;
        double d16 = this.f140120v;
        TextView textView = this.f140117s;
        ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(i17 + i18, i18, 0, 0);
            TextView textView2 = this.f140117s;
            if (textView2 != null) {
                textView2.setLayoutParams(layoutParams2);
            }
        }
        double dPow = Math.pow(10.0d, 1);
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(Math.rint(d16 * dPow) / dPow)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        String string = getContext().getString(R.string.ief);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        TextView textView3 = this.f140117s;
        if (textView3 != null) {
            textView3.setText(str2);
        }
        TextView textView4 = this.f140117s;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        kotlinx.coroutines.l.d(this.f140106e, null, null, new w0(this, path, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.segment.SegmentClipRecyclerThumbBarView.c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d(boolean z16, String str, int i16) {
        m2.j("MicroMsg.SegmentClip.RecyclerThumbBarView", "updateClipWindowTipsView: " + z16 + ", " + i16, null);
        boolean z17 = false;
        if (z16) {
            TextView textView = this.f140118t;
            if (textView != null) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    int i17 = i16 + 0;
                    layoutParams2.setMargins(i17, 0, i17, 0);
                }
                textView.setLayoutParams(layoutParams2);
                textView.setVisibility(0);
                textView.setText(str);
            }
        } else {
            TextView textView2 = this.f140118t;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.f140118t;
            if (textView3 != null) {
                textView3.setText("");
            }
        }
        TextView textView4 = this.f140118t;
        if (textView4 != null && textView4.getVisibility() == 0) {
            z17 = true;
        }
        if (!z17) {
            SegmentClipWindow segmentClipWindow = this.f140115q;
            if (segmentClipWindow == null) {
                return;
            }
            segmentClipWindow.setContentDescription(is4.a.r(getContext(), R.string.lpu));
            return;
        }
        SegmentClipWindow segmentClipWindow2 = this.f140115q;
        if (segmentClipWindow2 == null) {
            return;
        }
        TextView textView5 = this.f140118t;
        segmentClipWindow2.setContentDescription(textView5 != null ? textView5.getText() : null);
    }

    /* renamed from: getDurationMs, reason: from getter */
    public int getF140109h() {
        return this.f140109h;
    }

    public final HashMap<String, Double> getMediaItemStartTimeMsPositionMap() {
        return this.mediaItemStartTimeMsPositionMap;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        measureChild(this.f140114p, i16, i17);
        measureChild(this.f140116r, i16, i17);
        RecyclerView recyclerView = this.f140114p;
        int measuredHeight = recyclerView != null ? recyclerView.getMeasuredHeight() : 0;
        SegmentClipTimeCursorView segmentClipTimeCursorView = this.f140116r;
        setMeasuredDimension(getMeasuredWidth(), measuredHeight + (segmentClipTimeCursorView != null ? segmentClipTimeCursorView.getMeasuredHeight() : 0));
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.f
    public void setClipWindowDuration(double d16) {
        this.f140120v = d16;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.f
    public void setMinThumbViewCountForWindow(int i16) {
        this.f140105d = Math.max(0, i16);
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.f
    public void setOnPreparedListener(g gVar) {
        this.f140112n = gVar;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.f
    public void setSegmentThumbBarTouchListener(e l16) {
        kotlin.jvm.internal.o.g(l16, "l");
        this.f140113o = l16;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.f
    public void setTotalDurationMs(long j16) {
        this.f140109h = (int) j16;
    }

    public SegmentClipRecyclerThumbBarView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140105d = 10;
        this.f140106e = kotlinx.coroutines.y0.b();
        this.f140107f = "";
        this.f140109h = -1;
        this.mediaItemStartTimeMsPositionMap = new HashMap();
        this.f140123y = ph5.p0.f327427d;
        this.f140124z = new HashSet();
        e1 e1Var = new e1(this);
        this.A = e1Var;
        this.B = new t0(this, e1Var);
        v0 v0Var = new v0(this);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.cje, (ViewGroup) this, true);
        this.f140114p = (RecyclerView) viewInflate.findViewById(R.id.gdu);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        RecyclerView recyclerView = this.f140114p;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.f140114p;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        RecyclerView recyclerView3 = this.f140114p;
        if (recyclerView3 != null) {
            recyclerView3.f(v0Var);
        }
        this.f140119u = is4.a.f(getContext(), R.dimen.dn);
        this.f140115q = (SegmentClipWindow) viewInflate.findViewById(R.id.gdl);
        TextView textView = (TextView) viewInflate.findViewById(R.id.gdm);
        this.f140117s = textView;
        oj.p0(textView != null ? textView.getPaint() : null);
        TextView textView2 = this.f140117s;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        SegmentClipTimeCursorView segmentClipTimeCursorView = (SegmentClipTimeCursorView) viewInflate.findViewById(R.id.gdi);
        this.f140116r = segmentClipTimeCursorView;
        if (segmentClipTimeCursorView != null) {
            segmentClipTimeCursorView.setVisibility(4);
        }
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.gdn);
        this.f140118t = textView3;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.f140118t;
        if (textView4 != null) {
            textView4.setTextSize(0, textView4.getTextSize() / is4.a.q(a3.f181960a));
        }
    }
}
