package v72;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class n implements q5.a {

    /* renamed from: a */
    public final LinearLayout f379877a;

    /* renamed from: b */
    public final TextView f379878b;

    /* renamed from: c */
    public final TextView f379879c;

    /* renamed from: d */
    public final MMEditText f379880d;

    /* renamed from: e */
    public final View f379881e;

    /* renamed from: f */
    public final MMEditText f379882f;

    /* renamed from: g */
    public final TextView f379883g;

    /* renamed from: h */
    public final TextView f379884h;

    /* renamed from: i */
    public final TextView f379885i;

    public n(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, MMEditText mMEditText, View view, MMEditText mMEditText2, FrameLayout frameLayout, TextView textView3, TextView textView4, TextView textView5) {
        this.f379877a = linearLayout;
        this.f379878b = textView;
        this.f379879c = textView2;
        this.f379880d = mMEditText;
        this.f379881e = view;
        this.f379882f = mMEditText2;
        this.f379883g = textView3;
        this.f379884h = textView4;
        this.f379885i = textView5;
    }

    public static n a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.aq1, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.i46;
        TextView textView = (TextView) q5.b.a(viewInflate, R.id.i46);
        if (textView != null) {
            i16 = R.id.i47;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.i47);
            if (linearLayout != null) {
                i16 = R.id.tco;
                TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.tco);
                if (textView2 != null) {
                    i16 = R.id.i48;
                    MMEditText mMEditText = (MMEditText) q5.b.a(viewInflate, R.id.i48);
                    if (mMEditText != null) {
                        i16 = R.id.tcp;
                        View viewA = q5.b.a(viewInflate, R.id.tcp);
                        if (viewA != null) {
                            i16 = R.id.tcq;
                            MMEditText mMEditText2 = (MMEditText) q5.b.a(viewInflate, R.id.tcq);
                            if (mMEditText2 != null) {
                                i16 = R.id.i49;
                                FrameLayout frameLayout = (FrameLayout) q5.b.a(viewInflate, R.id.i49);
                                if (frameLayout != null) {
                                    i16 = R.id.i4_;
                                    TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.i4_);
                                    if (textView3 != null) {
                                        i16 = R.id.tcr;
                                        TextView textView4 = (TextView) q5.b.a(viewInflate, R.id.tcr);
                                        if (textView4 != null) {
                                            i16 = R.id.i4c;
                                            TextView textView5 = (TextView) q5.b.a(viewInflate, R.id.i4c);
                                            if (textView5 != null) {
                                                return new n((LinearLayout) viewInflate, textView, linearLayout, textView2, mMEditText, viewA, mMEditText2, frameLayout, textView3, textView4, textView5);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379877a;
    }
}
