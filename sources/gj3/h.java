package gj3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fj3.u;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes6.dex */
public final class h extends c {

    /* renamed from: b, reason: collision with root package name */
    public final Context f247325b;

    /* renamed from: c, reason: collision with root package name */
    public final int f247326c;

    /* renamed from: d, reason: collision with root package name */
    public final int f247327d;

    /* renamed from: e, reason: collision with root package name */
    public final int f247328e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f247329f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f247330g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f247331h;

    /* renamed from: i, reason: collision with root package name */
    public View f247332i;

    public h(Context context, int i16, int i17, int i18, boolean z16, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 2) != 0 ? R.color.f35734ac1 : i16;
        i17 = (i19 & 4) != 0 ? R.color.BW_0_Alpha_0_5 : i17;
        i18 = (i19 & 8) != 0 ? R.drawable.cjy : i18;
        z16 = (i19 & 16) != 0 ? true : z16;
        o.g(context, "context");
        this.f247325b = context;
        this.f247326c = i16;
        this.f247327d = i17;
        this.f247328e = i18;
        this.f247329f = z16;
        this.f247330g = oh5.h.a(new g(this));
        this.f247331h = oh5.h.a(new e(this));
        oh5.h.a(new f(this));
    }

    @Override // gj3.c
    public View a() {
        WeImageView weImageView;
        View viewFindViewById;
        View viewFindViewById2;
        View view = this.f247332i;
        Context context = this.f247325b;
        if (view == null) {
            this.f247332i = ad.b(context).inflate(R.layout.dbr, (ViewGroup) null);
        }
        View view2 = this.f247332i;
        if (view2 != null && (viewFindViewById2 = view2.findViewById(R.id.f41689gy1)) != null) {
            viewFindViewById2.setBackgroundResource(this.f247328e);
        }
        View view3 = this.f247332i;
        boolean z16 = this.f247329f;
        if (view3 != null && (viewFindViewById = view3.findViewById(R.id.gxy)) != null) {
            if (!z16) {
                viewFindViewById.getLayoutParams().height = -2;
            }
            viewFindViewById.setBackgroundColor(context.getResources().getColor(this.f247326c));
        }
        View view4 = this.f247332i;
        if (view4 != null && (weImageView = (WeImageView) view4.findViewById(R.id.gxz)) != null) {
            weImageView.setVisibility(z16 ? 0 : 8);
            weImageView.setIconColor(context.getResources().getColor(this.f247327d));
        }
        return this.f247332i;
    }

    @Override // gj3.c
    public void e(u layout) {
        o.g(layout, "layout");
        oh5.g gVar = this.f247330g;
        View view = (View) ((n) gVar).getValue();
        ViewGroup.LayoutParams layoutParams = ((View) ((n) gVar).getValue()).getLayoutParams();
        layoutParams.height = is4.a.b(this.f247325b, 4);
        view.setLayoutParams(layoutParams);
        ((WeImageView) ((n) this.f247331h).getValue()).setAlpha(0.0f);
    }

    @Override // gj3.c
    public void f(u layout, float f16, String source) {
        o.g(layout, "layout");
        o.g(source, "source");
        super.f(layout, f16, source);
        if (this.f247329f) {
            float borderExpand = layout.getBorderExpand();
            float borderExpand2 = layout.getBorderExpand();
            Context context = this.f247325b;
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
            oh5.g gVar = this.f247330g;
            View view = (View) ((n) gVar).getValue();
            ViewGroup.LayoutParams layoutParams = ((View) ((n) gVar).getValue()).getLayoutParams();
            layoutParams.height = (int) (iB2 + (f18 * (iB - iB2)));
            view.setLayoutParams(layoutParams);
            ((WeImageView) ((n) this.f247331h).getValue()).setAlpha(f17);
        }
    }
}
