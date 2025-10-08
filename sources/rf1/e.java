package rf1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import qf1.v;

/* loaded from: classes14.dex */
public final class e extends g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f344899a;

    /* renamed from: b, reason: collision with root package name */
    public int f344900b;

    /* renamed from: c, reason: collision with root package name */
    public final int f344901c;

    /* renamed from: d, reason: collision with root package name */
    public final int f344902d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f344903e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f344904f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f344905g;

    /* renamed from: h, reason: collision with root package name */
    public View f344906h;

    public e(Context context, int i16, int i17, int i18, boolean z16, int i19, i iVar) {
        i16 = (i19 & 2) != 0 ? R.color.f35332c : i16;
        i17 = (i19 & 4) != 0 ? R.color.BW_0_Alpha_0_5 : i17;
        i18 = (i19 & 8) != 0 ? R.drawable.cs5 : i18;
        z16 = (i19 & 16) != 0 ? true : z16;
        o.g(context, "context");
        this.f344899a = context;
        this.f344900b = i16;
        this.f344901c = i17;
        this.f344902d = i18;
        this.f344903e = z16;
        this.f344904f = h.a(new d(this));
        this.f344905g = h.a(new b(this));
        h.a(new c(this));
    }

    @Override // rf1.g
    public View a() {
        WeImageView weImageView;
        View viewFindViewById;
        View viewFindViewById2;
        View view = this.f344906h;
        Context context = this.f344899a;
        if (view == null) {
            this.f344906h = ad.b(context).inflate(R.layout.dy_, (ViewGroup) null);
        }
        View view2 = this.f344906h;
        if (view2 != null && (viewFindViewById2 = view2.findViewById(R.id.f41689gy1)) != null) {
            viewFindViewById2.setBackgroundResource(this.f344902d);
        }
        View view3 = this.f344906h;
        boolean z16 = this.f344903e;
        if (view3 != null && (viewFindViewById = view3.findViewById(R.id.gxy)) != null) {
            if (!z16) {
                viewFindViewById.getLayoutParams().height = -2;
            }
            viewFindViewById.setBackgroundColor(context.getResources().getColor(this.f344900b));
        }
        View view4 = this.f344906h;
        if (view4 != null && (weImageView = (WeImageView) view4.findViewById(R.id.gxz)) != null) {
            weImageView.setVisibility(z16 ? 0 : 8);
            weImageView.setIconColor(context.getResources().getColor(this.f344901c));
        }
        return this.f344906h;
    }

    @Override // rf1.g
    public void d(v layout) {
        o.g(layout, "layout");
        oh5.g gVar = this.f344904f;
        View view = (View) ((n) gVar).getValue();
        ViewGroup.LayoutParams layoutParams = ((View) ((n) gVar).getValue()).getLayoutParams();
        layoutParams.height = is4.a.b(this.f344899a, 4);
        view.setLayoutParams(layoutParams);
        ((WeImageView) ((n) this.f344905g).getValue()).setAlpha(0.0f);
    }

    @Override // rf1.g
    public void e(v layout, float f16, String source) {
        o.g(layout, "layout");
        o.g(source, "source");
        super.e(layout, f16, source);
        if (this.f344903e) {
            float borderExpand = layout.getBorderExpand();
            float borderExpand2 = layout.getBorderExpand();
            Context context = this.f344899a;
            float fB = (f16 - borderExpand) / ((borderExpand2 + is4.a.b(context, 56)) - borderExpand);
            float f17 = (fB - 0.5f) * 2.0f;
            if (f17 < 0.0f) {
                f17 = 0.0f;
            }
            if (f17 > 1.0f) {
                f17 = 1.0f;
            }
            if (fB > 1.0f) {
                fB = 1.0f;
            }
            float f18 = 0.0f < fB ? fB : 0.0f;
            int iB = is4.a.b(context, 16);
            int iB2 = is4.a.b(context, 4);
            oh5.g gVar = this.f344904f;
            View view = (View) ((n) gVar).getValue();
            ViewGroup.LayoutParams layoutParams = ((View) ((n) gVar).getValue()).getLayoutParams();
            layoutParams.height = (int) (iB2 + (f18 * (iB - iB2)));
            view.setLayoutParams(layoutParams);
            ((WeImageView) ((n) this.f344905g).getValue()).setAlpha(f17);
        }
    }

    public final void f(int i16) {
        View viewFindViewById;
        this.f344900b = i16;
        View view = this.f344906h;
        if (view == null || (viewFindViewById = view.findViewById(R.id.gxy)) == null) {
            return;
        }
        viewFindViewById.setBackgroundColor(this.f344899a.getResources().getColor(i16));
    }
}
