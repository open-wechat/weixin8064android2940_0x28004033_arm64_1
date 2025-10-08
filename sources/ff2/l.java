package ff2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class l extends a22.a {

    /* renamed from: n */
    public final Context f228687n;

    /* renamed from: o */
    public final int f228688o;

    /* renamed from: p */
    public final boolean f228689p;

    /* renamed from: q */
    public int f228690q;

    /* renamed from: r */
    public String f228691r;

    /* renamed from: s */
    public TextView f228692s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, int i16, String title, boolean z16, int i17, int i18, int i19, boolean z17) {
        super(i16, title, z16, i17, i18);
        o.g(context, "context");
        o.g(title, "title");
        this.f228687n = context;
        this.f228688o = i19;
        this.f228689p = z17;
    }

    @Override // a22.a, po2.k, po2.i
    public int a() {
        return this.f228688o;
    }

    @Override // a22.a, po2.i
    public int[] b() {
        return new int[]{0, 0};
    }

    @Override // po2.k, po2.i
    public void c(ViewGroup viewGroup) {
        ViewTreeObserver viewTreeObserver;
        TextView textView;
        super.c(viewGroup);
        TextView textView2 = this.f329215j;
        if (textView2 != null) {
            textView2.setIncludeFontPadding(false);
        }
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(R.id.nv5);
            if (viewFindViewById != null) {
                viewFindViewById.setPadding(this.f228690q, viewFindViewById.getPaddingTop(), this.f228690q, viewFindViewById.getPaddingBottom());
            }
            TextView textView3 = (TextView) viewGroup.findViewById(R.id.nuu);
            this.f228692s = textView3;
            if (textView3 != null) {
                textView3.setTextSize(1, 12.0f);
            }
            String str = this.f228691r;
            if (!(str == null || str.length() == 0) && (textView = this.f228692s) != null) {
                textView.setText(this.f228691r);
            }
            if (this.f228689p) {
                View viewFindViewById2 = viewGroup.findViewById(R.id.r8v);
                RoundCornerRelativeLayout roundCornerRelativeLayout = viewFindViewById2 instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) viewFindViewById2 : null;
                if (roundCornerRelativeLayout == null || (viewTreeObserver = roundCornerRelativeLayout.getViewTreeObserver()) == null) {
                    return;
                }
                viewTreeObserver.addOnGlobalLayoutListener(new k(roundCornerRelativeLayout, roundCornerRelativeLayout));
            }
        }
    }

    @Override // a22.a, po2.k, po2.i
    public void d(boolean z16, ViewGroup tabView) {
        TextView textView;
        o.g(tabView, "tabView");
        super.d(z16, tabView);
        if (this.f228689p) {
            View viewFindViewById = tabView.findViewById(R.id.r8v);
            RoundCornerRelativeLayout roundCornerRelativeLayout = viewFindViewById instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) viewFindViewById : null;
            if (roundCornerRelativeLayout != null) {
                roundCornerRelativeLayout.setRadius(roundCornerRelativeLayout.getHeight() / 2.0f);
            }
            if (z16) {
                if (roundCornerRelativeLayout != null) {
                    roundCornerRelativeLayout.setBackgroundColor(a3.a(R.color.b));
                }
            } else if (roundCornerRelativeLayout != null) {
                roundCornerRelativeLayout.setBackgroundColor(a3.a(R.color.a9e));
            }
        }
        if (z16 || (textView = this.f228692s) == null) {
            return;
        }
        textView.setText("");
    }
}
