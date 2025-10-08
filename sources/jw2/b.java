package jw2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f284432a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f284433b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f284434c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f284435d;

    /* renamed from: e, reason: collision with root package name */
    public final View f284436e;

    /* renamed from: f, reason: collision with root package name */
    public final View f284437f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f284438g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f284439h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f284440i;

    /* renamed from: j, reason: collision with root package name */
    public final TextView f284441j;

    /* renamed from: k, reason: collision with root package name */
    public final ImageView f284442k;

    public b(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, View view, View view2, WeImageView weImageView, TextView textView3, TextView textView4, TextView textView5, ImageView imageView2, TextView textView6) {
        this.f284432a = linearLayout;
        this.f284433b = imageView;
        this.f284434c = textView;
        this.f284435d = textView2;
        this.f284436e = view;
        this.f284437f = view2;
        this.f284438g = weImageView;
        this.f284439h = textView3;
        this.f284440i = textView4;
        this.f284441j = textView5;
        this.f284442k = imageView2;
    }

    public static b a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.bi7, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.a9o;
        ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.a9o);
        if (imageView != null) {
            i16 = R.id.civ;
            TextView textView = (TextView) q5.b.a(viewInflate, R.id.civ);
            if (textView != null) {
                i16 = R.id.cua;
                TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.cua);
                if (textView2 != null) {
                    i16 = R.id.d1d;
                    View viewA = q5.b.a(viewInflate, R.id.d1d);
                    if (viewA != null) {
                        i16 = R.id.d1e;
                        View viewA2 = q5.b.a(viewInflate, R.id.d1e);
                        if (viewA2 != null) {
                            i16 = R.id.f42950m35;
                            WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.f42950m35);
                            if (weImageView != null) {
                                i16 = R.id.o7m;
                                TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.o7m);
                                if (textView3 != null) {
                                    i16 = R.id.o_4;
                                    TextView textView4 = (TextView) q5.b.a(viewInflate, R.id.o_4);
                                    if (textView4 != null) {
                                        i16 = R.id.o_5;
                                        TextView textView5 = (TextView) q5.b.a(viewInflate, R.id.o_5);
                                        if (textView5 != null) {
                                            i16 = R.id.osq;
                                            ImageView imageView2 = (ImageView) q5.b.a(viewInflate, R.id.osq);
                                            if (imageView2 != null) {
                                                i16 = R.id.osr;
                                                TextView textView6 = (TextView) q5.b.a(viewInflate, R.id.osr);
                                                if (textView6 != null) {
                                                    return new b((LinearLayout) viewInflate, imageView, textView, textView2, viewA, viewA2, weImageView, textView3, textView4, textView5, imageView2, textView6);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f284432a;
    }
}
