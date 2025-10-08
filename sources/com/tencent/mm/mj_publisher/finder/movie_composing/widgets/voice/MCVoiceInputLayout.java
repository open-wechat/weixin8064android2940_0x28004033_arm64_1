package com.tencent.mm.mj_publisher.finder.movie_composing.widgets.voice;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import np0.a1;
import np0.j2;
import np0.w;
import vq0.b;
import vq0.c;
import vq0.d;
import vq0.f;
import vq0.g;
import vq0.h;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u000e\u0002\u000fB'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/voice/MCVoiceInputLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lvq0/c;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setRecordListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "vq0/b", "vq0/d", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MCVoiceInputLayout extends ConstraintLayout {
    public static final /* synthetic */ int I = 0;
    public final g A;
    public final g B;
    public c C;
    public final Rect D;
    public final Rect E;
    public boolean F;
    public d G;
    public b H;

    /* renamed from: v */
    public final View f65388v;

    /* renamed from: w */
    public final View f65389w;

    /* renamed from: x */
    public final TextView f65390x;

    /* renamed from: y */
    public final TextView f65391y;

    /* renamed from: z */
    public final TextView f65392z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MCVoiceInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void A(int i16, int i17) {
        if (this.G == d.f385395e) {
            boolean zContains = this.E.contains(i16, i17);
            m2.j("MCVoiceInputLayout", "actionUp: cancel endRecord cancel " + zContains, null);
            C(zContains);
        }
    }

    public final void C(boolean z16) {
        View view;
        c cVar = this.C;
        if (cVar != null) {
            j2 j2Var = ((a1) cVar).f313060a;
            np0.d dVar = (np0.d) j2Var.f65158w;
            if (dVar != null && (view = dVar.G) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "onRecordEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "onRecordEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            l.d(j2Var.getMainScope(), null, null, new w(j2Var, z16, null), 3, null);
        }
        G(b.f385390d);
        J(d.f385394d);
    }

    public final void E() {
        View view = this.f65389w;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/voice/MCVoiceInputLayout", "hideCancelButton", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/voice/MCVoiceInputLayout", "hideCancelButton", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void F() {
        View view = this.f65389w;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/voice/MCVoiceInputLayout", "showCancelButton", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/voice/MCVoiceInputLayout", "showCancelButton", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void G(b bVar) {
        b bVar2 = this.H;
        if (bVar2 == bVar) {
            return;
        }
        Objects.toString(bVar2);
        Objects.toString(bVar);
        this.H = bVar;
        int iOrdinal = bVar.ordinal();
        g gVar = this.B;
        if (iOrdinal == 0) {
            gVar.d();
            return;
        }
        TextView textView = this.f65390x;
        TextView textView2 = this.f65391y;
        g gVar2 = this.A;
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            textView.setVisibility(8);
            textView2.setVisibility(0);
            gVar.d();
            gVar2.e();
            performHapticFeedback(0, 2);
            return;
        }
        this.f65392z.setVisibility(8);
        textView2.setVisibility(8);
        F();
        textView.setVisibility(0);
        gVar.e();
        f fVar = gVar2.f385406d;
        f fVar2 = f.HOVER;
        if (fVar != fVar2) {
            gVar2.f385406d = fVar2;
            gVar2.invalidateSelf();
        }
        performHapticFeedback(0, 2);
    }

    public final void H() {
        if (this.G != d.f385395e) {
            boolean z16 = this.F;
            TextView textView = this.f65392z;
            if (z16) {
                textView.setTextColor(is4.a.d(getContext(), R.color.a22));
            } else {
                textView.setTextColor(is4.a.d(getContext(), R.color.acz));
            }
        }
    }

    public final void I() {
        d dVar = this.G;
        d dVar2 = d.f385395e;
        TextView textView = this.f65391y;
        if (dVar == dVar2) {
            textView.setText(is4.a.r(getContext(), R.string.h_));
            textView.setTextColor(is4.a.d(getContext(), R.color.m));
            textView.setTranslationY(m.a(getContext()).getDimension(R.dimen.ca));
        } else {
            textView.setText(is4.a.r(getContext(), R.string.h8));
            if (this.F) {
                textView.setTextColor(is4.a.d(getContext(), R.color.ac_));
            } else {
                textView.setTextColor(is4.a.d(getContext(), R.color.pp));
            }
            textView.setTranslationY(0.0f);
        }
    }

    public final void J(d dVar) {
        d dVar2 = this.G;
        if (dVar == dVar2) {
            return;
        }
        Objects.toString(dVar2);
        Objects.toString(dVar);
        this.G = dVar;
        int iOrdinal = dVar.ordinal();
        TextView textView = this.f65392z;
        TextView textView2 = this.f65391y;
        g gVar = this.A;
        if (iOrdinal == 0) {
            this.f65390x.setVisibility(8);
            E();
            textView2.setVisibility(0);
            I();
            textView.setVisibility(0);
            gVar.d();
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        F();
        textView2.setVisibility(0);
        I();
        textView.setVisibility(8);
        gVar.e();
    }

    public final void setRecordListener(c listener) {
        o.g(listener, "listener");
        this.C = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MCVoiceInputLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        g gVar = new g(context, h.RECORD);
        this.A = gVar;
        g gVar2 = new g(context, h.CANCEL);
        this.B = gVar2;
        this.D = new Rect();
        this.E = new Rect();
        this.F = true;
        this.G = d.f385394d;
        View viewInflate = ad.b(context).inflate(R.layout.djm, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.lok);
        o.f(viewFindViewById, "findViewById(...)");
        this.f65388v = viewFindViewById;
        viewFindViewById.setLayerType(1, null);
        viewFindViewById.setBackground(gVar);
        viewFindViewById.setEnabled(false);
        gVar.d();
        View viewFindViewById2 = viewInflate.findViewById(R.id.b5j);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f65389w = viewFindViewById2;
        viewFindViewById2.setLayerType(1, null);
        viewFindViewById2.setBackground(gVar2);
        viewFindViewById2.setEnabled(false);
        gVar2.d();
        View viewFindViewById3 = viewInflate.findViewById(R.id.ry);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f65390x = textView;
        View viewFindViewById4 = viewInflate.findViewById(R.id.bhh);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f65391y = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.aa3);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f65392z = (TextView) viewFindViewById5;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/voice/MCVoiceInputLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById2, "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/voice/MCVoiceInputLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(8);
        setOnTouchListener(new vq0.a(this));
        this.H = b.f385390d;
    }
}
