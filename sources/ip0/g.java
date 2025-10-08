package ip0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.AdjustSeekBar;
import com.tencent.mm.ui.ad;
import di5.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import js0.e3;
import js0.m7;
import kotlin.jvm.internal.o;
import pq0.r;
import zj0.l0;

/* loaded from: classes6.dex */
public final class g extends l {

    /* renamed from: J, reason: collision with root package name */
    public p f271803J;
    public di5.a K;
    public di5.a L;
    public ViewGroup M;
    public AdjustSeekBar N;
    public TextView P;
    public ViewGroup Q;
    public View R;
    public View S;
    public a T;
    public List U;
    public final l0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, r focusedSegmentVM) {
        super(context, focusedSegmentVM);
        o.g(context, "context");
        o.g(focusedSegmentVM, "focusedSegmentVM");
        this.V = (l0) n0.c(l0.class);
    }

    public final void K() {
        boolean z16;
        View view = this.S;
        if (view == null) {
            return;
        }
        List list = this.U;
        if (list == null) {
            o.o("colorAdjItems");
            throw null;
        }
        if (list.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                z16 = true;
                if (Float.compare(((a) it.next()).f271793d, (float) 0) != 0) {
                    break;
                }
            }
            z16 = false;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/subpanels/color/ColorAdjPanel", "updateResetButtonState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/subpanels/color/ColorAdjPanel", "updateResetButtonState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void L(float f16) {
        if (Float.compare(f16, 0.0f) == 0) {
            TextView textView = this.P;
            if (textView != null) {
                textView.setText("0");
                return;
            } else {
                o.o("intensityTv");
                throw null;
            }
        }
        TextView textView2 = this.P;
        if (textView2 == null) {
            o.o("intensityTv");
            throw null;
        }
        String str = String.format("%+d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (f16 * 100))}, 1));
        o.f(str, "format(...)");
        textView2.setText(str);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        o.g(context, "context");
        o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dfw, bodyContainerLayout);
    }

    public final di5.a getOnApplyToAllButtonClicked() {
        return this.K;
    }

    public final di5.a getOnResetButtonClicked() {
        return this.L;
    }

    public final p getOnValueChangedCallback() {
        return this.f271803J;
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String strR = is4.a.r(getContext(), R.string.f48313ll1);
        o.f(strR, "getString(...)");
        return strR;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        super.p();
        z.b(this, this.R, null);
        m7 m7Var = (m7) this.V;
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new e3(m7Var, null), 3, null);
    }

    public final void setOnApplyToAllButtonClicked(di5.a aVar) {
        this.K = aVar;
    }

    public final void setOnResetButtonClicked(di5.a aVar) {
        this.L = aVar;
    }

    public final void setOnValueChangedCallback(p pVar) {
        this.f271803J = pVar;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void u(q panel) {
        o.g(panel, "panel");
        View viewFindViewById = findViewById(R.id.q7k);
        o.f(viewFindViewById, "findViewById(...)");
        this.M = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.q7j);
        o.f(viewFindViewById2, "findViewById(...)");
        this.N = (AdjustSeekBar) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.q7l);
        o.f(viewFindViewById3, "findViewById(...)");
        this.P = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.q3x);
        o.f(viewFindViewById4, "findViewById(...)");
        this.Q = (ViewGroup) viewFindViewById4;
        this.R = findViewById(R.id.q3i);
        this.S = findViewById(R.id.q3o);
        ViewGroup viewGroup = this.M;
        if (viewGroup == null) {
            o.o("seekbarContainer");
            throw null;
        }
        viewGroup.setVisibility(4);
        ViewGroup viewGroup2 = this.M;
        if (viewGroup2 == null) {
            o.o("seekbarContainer");
            throw null;
        }
        viewGroup2.setEnabled(false);
        b[] bVarArrValues = b.values();
        ArrayList arrayList = new ArrayList(bVarArrValues.length);
        for (b bVar : bVarArrValues) {
            int iH = is4.a.h(getContext(), R.dimen.f36535df);
            int iH2 = is4.a.h(getContext(), R.dimen.f36489c8);
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setTag(bVar);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iH, -2);
            linearLayout.setOrientation(1);
            layoutParams.setMarginStart(iH2);
            layoutParams.setMarginEnd(iH2);
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.setGravity(1);
            ImageView imageView = new ImageView(linearLayout.getContext());
            imageView.setLayoutParams(new LinearLayout.LayoutParams(iH, iH));
            imageView.setImageResource(bVar.f271796e);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setBackgroundResource(R.drawable.b4o);
            linearLayout.addView(imageView);
            TextView textView = new TextView(linearLayout.getContext());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = is4.a.h(textView.getContext(), R.dimen.f36550dv);
            textView.setLayoutParams(layoutParams2);
            textView.setText(bVar.f271795d);
            textView.setTextColor(is4.a.d(textView.getContext(), R.color.ac_));
            textView.setTextSize(1, 12.0f);
            linearLayout.addView(textView);
            TextView textView2 = new TextView(getContext());
            textView2.setTextColor(is4.a.d(textView2.getContext(), R.color.ac9));
            textView2.setTextSize(1, 10.0f);
            textView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(textView2);
            arrayList.add(new a(bVar, 0.0f, linearLayout, textView2));
        }
        this.U = arrayList;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            ViewGroup viewGroup3 = this.Q;
            if (viewGroup3 == null) {
                o.o("itemContainer");
                throw null;
            }
            viewGroup3.addView(aVar.f271791b);
            aVar.f271791b.setOnClickListener(new d(this, aVar));
            Segment segment = getFocusedSegmentVM().f329847a;
            ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            if (clipSegment != null) {
                int iOrdinal = aVar.f271790a.ordinal();
                if (iOrdinal == 0) {
                    aVar.a(clipSegment.p1());
                } else if (iOrdinal == 1) {
                    aVar.a(clipSegment.r1());
                } else if (iOrdinal == 2) {
                    aVar.a(clipSegment.t1());
                } else if (iOrdinal == 3) {
                    aVar.a(clipSegment.w1());
                } else if (iOrdinal == 4) {
                    aVar.a(clipSegment.y1());
                } else if (iOrdinal == 5) {
                    aVar.a(clipSegment.u1());
                }
            }
        }
        View view = this.R;
        if (view != null) {
            view.setOnClickListener(new e(this));
        }
        View view2 = this.S;
        if (view2 != null) {
            view2.setOnClickListener(new f(this));
        }
        K();
    }
}
