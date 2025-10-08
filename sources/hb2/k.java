package hb2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import v72.b1;
import wa2.o0;

/* loaded from: classes3.dex */
public final class k extends wa2.i implements View.OnClickListener {

    /* renamed from: i */
    public final o0 f260441i;

    /* renamed from: m */
    public final b1 f260442m;

    /* renamed from: n */
    public final float f260443n;

    /* renamed from: o */
    public int f260444o;

    /* renamed from: p */
    public boolean f260445p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, o0 o0Var, int i16, kotlin.jvm.internal.i iVar) {
        int i17;
        super(context);
        o0Var = (i16 & 2) != 0 ? null : o0Var;
        kotlin.jvm.internal.o.g(context, "context");
        this.f260441i = o0Var;
        b1 b1VarA = b1.a(ad.b(context), this, false);
        this.f260442m = b1VarA;
        pg pgVarA = qg.a(a3.f181960a);
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = z.f182616a;
        int i18 = pgVarA.f196354a;
        if (!z16 && i18 > (i17 = pgVarA.f196355b)) {
            i18 = i17;
        }
        this.f260443n = i18 / 3.0f;
        addView(b1VarA.f379651a);
        b1VarA.f379652b.f379926b.setVisibility(8);
        b1VarA.f379654d.setVisibility(8);
    }

    public final o0 getService() {
        return this.f260441i;
    }

    @Override // wa2.i
    public String getTagString() {
        return "VisitorSinglePkGrabPreviewWidget";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o0 o0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveVisitorSinglePkGrabPreviewWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = this.f260442m.f379651a.getId();
        if (numValueOf != null && numValueOf.intValue() == id6 && (o0Var = this.f260441i) != null) {
            o0Var.R(0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveVisitorSinglePkGrabPreviewWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = i18 - i16;
        if (!this.f260445p || this.f260444o == i26) {
            return;
        }
        setScale(i26 / this.f260443n);
        this.f260444o = i26;
    }

    public final void setNeedAutoAdjust(boolean z16) {
        this.f260445p = z16;
    }

    public final void setScale(float f16) {
        if (f16 < 0.2f) {
            f16 = 0.3f;
        }
        int iB = (int) (is4.a.b(getContext(), 24) * f16);
        float f17 = 14 * f16;
        b1 b1Var = this.f260442m;
        b1Var.f379654d.setTextSize(1, f17);
        WeImageView weImageView = b1Var.f379653c;
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = iB;
            layoutParams.height = iB;
        }
        weImageView.requestLayout();
    }
}
