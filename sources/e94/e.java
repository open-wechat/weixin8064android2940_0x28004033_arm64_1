package e94;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d94.b0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;

/* loaded from: classes14.dex */
public final class e extends g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f219893a;

    /* renamed from: b, reason: collision with root package name */
    public int f219894b;

    /* renamed from: c, reason: collision with root package name */
    public final int f219895c;

    /* renamed from: d, reason: collision with root package name */
    public final int f219896d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f219897e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f219898f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f219899g;

    /* renamed from: h, reason: collision with root package name */
    public View f219900h;

    public e(Context context, int i16, int i17, int i18, boolean z16, int i19, i iVar) {
        i16 = (i19 & 2) != 0 ? R.color.f35332c : i16;
        i17 = (i19 & 4) != 0 ? R.color.BW_0_Alpha_0_5 : i17;
        i18 = (i19 & 8) != 0 ? R.drawable.b6y : i18;
        z16 = (i19 & 16) != 0 ? true : z16;
        o.g(context, "context");
        this.f219893a = context;
        this.f219894b = i16;
        this.f219895c = i17;
        this.f219896d = i18;
        this.f219897e = z16;
        this.f219898f = h.a(new d(this));
        this.f219899g = h.a(new b(this));
        h.a(new c(this));
    }

    @Override // e94.g
    public View a() {
        WeImageView weImageView;
        View viewFindViewById;
        View viewFindViewById2;
        View view = this.f219900h;
        Context context = this.f219893a;
        if (view == null) {
            this.f219900h = ad.b(context).inflate(R.layout.f45566d15, (ViewGroup) null);
        }
        View view2 = this.f219900h;
        if (view2 != null && (viewFindViewById2 = view2.findViewById(R.id.f41689gy1)) != null) {
            viewFindViewById2.setBackgroundResource(this.f219896d);
        }
        View view3 = this.f219900h;
        boolean z16 = this.f219897e;
        if (view3 != null && (viewFindViewById = view3.findViewById(R.id.gxy)) != null) {
            if (!z16) {
                viewFindViewById.getLayoutParams().height = -2;
            }
            viewFindViewById.setBackgroundColor(context.getResources().getColor(this.f219894b));
        }
        View view4 = this.f219900h;
        if (view4 != null && (weImageView = (WeImageView) view4.findViewById(R.id.gxz)) != null) {
            weImageView.setVisibility(z16 ? 0 : 8);
            weImageView.setIconColor(context.getResources().getColor(this.f219895c));
        }
        return this.f219900h;
    }

    @Override // e94.g
    public void d(b0 layout) {
        o.g(layout, "layout");
        oh5.g gVar = this.f219898f;
        View view = (View) ((n) gVar).getValue();
        ViewGroup.LayoutParams layoutParams = ((View) ((n) gVar).getValue()).getLayoutParams();
        layoutParams.height = is4.a.b(this.f219893a, 4);
        view.setLayoutParams(layoutParams);
        ((WeImageView) ((n) this.f219899g).getValue()).setAlpha(0.0f);
    }

    @Override // e94.g
    public void e(b0 layout, float f16, String source) {
        o.g(layout, "layout");
        o.g(source, "source");
        super.e(layout, f16, source);
        if (this.f219897e) {
            float borderExpand = layout.getBorderExpand();
            float borderExpand2 = layout.getBorderExpand();
            Context context = this.f219893a;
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
            oh5.g gVar = this.f219898f;
            View view = (View) ((n) gVar).getValue();
            ViewGroup.LayoutParams layoutParams = ((View) ((n) gVar).getValue()).getLayoutParams();
            layoutParams.height = (int) (iB2 + (f18 * (iB - iB2)));
            view.setLayoutParams(layoutParams);
            ((WeImageView) ((n) this.f219899g).getValue()).setAlpha(f17);
        }
    }

    public final void f(int i16) {
        View viewFindViewById;
        this.f219894b = i16;
        View view = this.f219900h;
        if (view == null || (viewFindViewById = view.findViewById(R.id.gxy)) == null) {
            return;
        }
        viewFindViewById.setBackgroundColor(this.f219893a.getResources().getColor(i16));
    }
}
