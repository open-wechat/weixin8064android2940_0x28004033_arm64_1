package y32;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class t implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f429326a;

    /* renamed from: b, reason: collision with root package name */
    public final m f429327b;

    /* renamed from: c, reason: collision with root package name */
    public final m f429328c;

    /* renamed from: d, reason: collision with root package name */
    public final m f429329d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f429330e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f429331f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f429332g;

    public t(LinearLayout linearLayout, m mVar, m mVar2, m mVar3, TextView textView, LinearLayout linearLayout2, TextView textView2) {
        this.f429326a = linearLayout;
        this.f429327b = mVar;
        this.f429328c = mVar2;
        this.f429329d = mVar3;
        this.f429330e = textView;
        this.f429331f = linearLayout2;
        this.f429332g = textView2;
    }

    public static t a(View view) {
        int i16 = R.id.b6z;
        View viewA = q5.b.a(view, R.id.b6z);
        if (viewA != null) {
            m mVarA = m.a(viewA);
            i16 = R.id.f40238b70;
            View viewA2 = q5.b.a(view, R.id.f40238b70);
            if (viewA2 != null) {
                m mVarA2 = m.a(viewA2);
                i16 = R.id.f40239b71;
                View viewA3 = q5.b.a(view, R.id.f40239b71);
                if (viewA3 != null) {
                    m mVarA3 = m.a(viewA3);
                    i16 = R.id.i2p;
                    TextView textView = (TextView) q5.b.a(view, R.id.i2p);
                    if (textView != null) {
                        i16 = R.id.i2q;
                        LinearLayout linearLayout = (LinearLayout) q5.b.a(view, R.id.i2q);
                        if (linearLayout != null) {
                            i16 = R.id.obc;
                            TextView textView2 = (TextView) q5.b.a(view, R.id.obc);
                            if (textView2 != null) {
                                return new t((LinearLayout) view, mVarA, mVarA2, mVarA3, textView, linearLayout, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f429326a;
    }
}
