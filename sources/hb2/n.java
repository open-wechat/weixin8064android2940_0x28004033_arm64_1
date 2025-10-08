package hb2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import java.util.ArrayList;
import v72.c1;
import wa2.o0;

/* loaded from: classes3.dex */
public class n extends wa2.i implements View.OnClickListener {

    /* renamed from: i, reason: collision with root package name */
    public final o0 f260451i;

    /* renamed from: m, reason: collision with root package name */
    public final c1 f260452m;

    /* renamed from: n, reason: collision with root package name */
    public final float f260453n;

    /* renamed from: o, reason: collision with root package name */
    public int f260454o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f260455p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, o0 o0Var) {
        int i16;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f260451i = o0Var;
        c1 c1VarA = c1.a(ad.b(context), this, false);
        this.f260452m = c1VarA;
        pg pgVarA = qg.a(a3.f181960a);
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        this.f260453n = i17 / 4.0f;
        addView(c1VarA.f379666a);
        c1VarA.f379668c.setVisibility(8);
    }

    public final o0 getService() {
        return this.f260451i;
    }

    @Override // wa2.i
    public String getTagString() {
        return "GrabRequestWidget";
    }

    public final c1 getViewBinding() {
        return this.f260452m;
    }

    @Override // wa2.i
    public void l(be2.a widgetMode, l92.a data) {
        kotlin.jvm.internal.o.g(widgetMode, "widgetMode");
        kotlin.jvm.internal.o.g(data, "data");
        super.l(widgetMode, data);
        this.f260452m.f379666a.setBackground(p() ? getContext().getResources().getDrawable(R.drawable.cq6) : getContext().getResources().getDrawable(R.drawable.cq5));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveVisitorTeamPkGrabPreviewWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveVisitorTeamPkGrabPreviewWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = i18 - i16;
        if (!this.f260455p || this.f260454o == i26) {
            return;
        }
        setAlpha(0.0f);
        this.f260454o = i26;
        setScale(i26 / this.f260453n);
    }

    public final void setNeedAutoAdjust(boolean z16) {
        this.f260455p = z16;
    }

    public final void setScale(float f16) {
        if (f16 < 0.2f) {
            f16 = 0.3f;
        }
        post(new m(this, f16));
    }

    public final void w(int i16, float f16) {
        c1 c1Var = this.f260452m;
        c1Var.f379668c.setTextSize(1, f16);
        ViewGroup.LayoutParams layoutParams = c1Var.f379667b.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i16;
            layoutParams.height = i16;
        }
        setAlpha(1.0f);
        c1Var.f379667b.requestLayout();
    }
}
