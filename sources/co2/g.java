package co2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import bo2.q;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes2.dex */
public final class g extends i {

    /* renamed from: b, reason: collision with root package name */
    public final Context f25571b;

    /* renamed from: c, reason: collision with root package name */
    public final int f25572c;

    /* renamed from: d, reason: collision with root package name */
    public final int f25573d;

    /* renamed from: e, reason: collision with root package name */
    public final int f25574e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f25575f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f25576g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f25577h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f25578i;

    /* renamed from: j, reason: collision with root package name */
    public View f25579j;

    public /* synthetic */ g(Context context, int i16, int i17, int i18, boolean z16, boolean z17, int i19, kotlin.jvm.internal.i iVar) {
        this(context, (i19 & 2) != 0 ? R.color.f35335f : i16, (i19 & 4) != 0 ? R.color.BW_0_Alpha_0_5 : i17, (i19 & 8) != 0 ? R.drawable.abt : i18, (i19 & 16) != 0 ? true : z16, (i19 & 32) != 0 ? false : z17);
    }

    @Override // co2.i
    public View a() {
        WeImageView weImageView;
        View viewFindViewById;
        View viewFindViewById2;
        View view = this.f25579j;
        Context context = this.f25571b;
        if (view == null) {
            this.f25579j = ad.b(context).inflate(R.layout.b6j, (ViewGroup) null);
        }
        View view2 = this.f25579j;
        if (view2 != null && (viewFindViewById2 = view2.findViewById(R.id.f41689gy1)) != null) {
            viewFindViewById2.setBackgroundResource(this.f25574e);
        }
        View view3 = this.f25579j;
        boolean z16 = this.f25575f;
        if (view3 != null && (viewFindViewById = view3.findViewById(R.id.gxy)) != null) {
            if (!z16 && !this.f25576g) {
                viewFindViewById.getLayoutParams().height = -2;
            }
            viewFindViewById.setBackgroundColor(context.getResources().getColor(this.f25572c));
        }
        View view4 = this.f25579j;
        if (view4 != null && (weImageView = (WeImageView) view4.findViewById(R.id.gxz)) != null) {
            weImageView.setVisibility(z16 ? 0 : 8);
            weImageView.setIconColor(context.getResources().getColor(this.f25573d));
        }
        return this.f25579j;
    }

    @Override // co2.i
    public void e(q layout) {
        o.g(layout, "layout");
        oh5.g gVar = this.f25577h;
        View view = (View) ((n) gVar).getValue();
        ViewGroup.LayoutParams layoutParams = ((View) ((n) gVar).getValue()).getLayoutParams();
        layoutParams.height = is4.a.b(this.f25571b, 4);
        view.setLayoutParams(layoutParams);
        ((WeImageView) ((n) this.f25578i).getValue()).setAlpha(0.0f);
    }

    @Override // co2.i
    public void g(q layout, float f16, String source) {
        o.g(layout, "layout");
        o.g(source, "source");
        super.g(layout, f16, source);
        if (this.f25575f) {
            float borderExpand = layout.getBorderExpand();
            float borderExpand2 = layout.getBorderExpand();
            Context context = this.f25571b;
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
            oh5.g gVar = this.f25577h;
            View view = (View) ((n) gVar).getValue();
            ViewGroup.LayoutParams layoutParams = ((View) ((n) gVar).getValue()).getLayoutParams();
            layoutParams.height = (int) (iB2 + (f18 * (iB - iB2)));
            view.setLayoutParams(layoutParams);
            ((WeImageView) ((n) this.f25578i).getValue()).setAlpha(f17);
        }
    }

    public g(Context context, int i16, int i17, int i18, boolean z16, boolean z17) {
        o.g(context, "context");
        this.f25571b = context;
        this.f25572c = i16;
        this.f25573d = i17;
        this.f25574e = i18;
        this.f25575f = z16;
        this.f25576g = z17;
        this.f25577h = oh5.h.a(new f(this));
        this.f25578i = oh5.h.a(new d(this));
        oh5.h.a(new e(this));
    }
}
