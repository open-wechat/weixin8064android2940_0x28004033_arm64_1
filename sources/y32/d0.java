package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class d0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429117a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f429118b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f429119c;

    /* renamed from: d, reason: collision with root package name */
    public final FrameLayout f429120d;

    /* renamed from: e, reason: collision with root package name */
    public final NestedScrollView f429121e;

    /* renamed from: f, reason: collision with root package name */
    public final WxRecyclerView f429122f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderRefreshLayout f429123g;

    /* renamed from: h, reason: collision with root package name */
    public final ProgressBar f429124h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f429125i;

    /* renamed from: j, reason: collision with root package name */
    public final RelativeLayout f429126j;

    /* renamed from: k, reason: collision with root package name */
    public final TextView f429127k;

    public d0(FrameLayout frameLayout, LinearLayout linearLayout, WeImageView weImageView, TextView textView, FrameLayout frameLayout2, NestedScrollView nestedScrollView, WxRecyclerView wxRecyclerView, FinderRefreshLayout finderRefreshLayout, LinearLayout linearLayout2, TextView textView2, ProgressBar progressBar, TextView textView3, RelativeLayout relativeLayout, WeImageView weImageView2, TextView textView4, TextView textView5) {
        this.f429117a = frameLayout;
        this.f429118b = linearLayout;
        this.f429119c = textView;
        this.f429120d = frameLayout2;
        this.f429121e = nestedScrollView;
        this.f429122f = wxRecyclerView;
        this.f429123g = finderRefreshLayout;
        this.f429124h = progressBar;
        this.f429125i = textView3;
        this.f429126j = relativeLayout;
        this.f429127k = textView5;
    }

    public static d0 a(View view) {
        int i16 = R.id.gcg;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(view, R.id.gcg);
        if (linearLayout != null) {
            i16 = R.id.gch;
            WeImageView weImageView = (WeImageView) q5.b.a(view, R.id.gch);
            if (weImageView != null) {
                i16 = R.id.gci;
                TextView textView = (TextView) q5.b.a(view, R.id.gci);
                if (textView != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    i16 = R.id.l9h;
                    NestedScrollView nestedScrollView = (NestedScrollView) q5.b.a(view, R.id.l9h);
                    if (nestedScrollView != null) {
                        i16 = R.id.f42764la3;
                        WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(view, R.id.f42764la3);
                        if (wxRecyclerView != null) {
                            i16 = R.id.m6g;
                            FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) q5.b.a(view, R.id.m6g);
                            if (finderRefreshLayout != null) {
                                i16 = R.id.f43502oa1;
                                LinearLayout linearLayout2 = (LinearLayout) q5.b.a(view, R.id.f43502oa1);
                                if (linearLayout2 != null) {
                                    i16 = R.id.f43503oa2;
                                    TextView textView2 = (TextView) q5.b.a(view, R.id.f43503oa2);
                                    if (textView2 != null) {
                                        i16 = R.id.oai;
                                        ProgressBar progressBar = (ProgressBar) q5.b.a(view, R.id.oai);
                                        if (progressBar != null) {
                                            i16 = R.id.oao;
                                            TextView textView3 = (TextView) q5.b.a(view, R.id.oao);
                                            if (textView3 != null) {
                                                i16 = R.id.oaq;
                                                RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(view, R.id.oaq);
                                                if (relativeLayout != null) {
                                                    i16 = R.id.oar;
                                                    WeImageView weImageView2 = (WeImageView) q5.b.a(view, R.id.oar);
                                                    if (weImageView2 != null) {
                                                        i16 = R.id.oat;
                                                        TextView textView4 = (TextView) q5.b.a(view, R.id.oat);
                                                        if (textView4 != null) {
                                                            i16 = R.id.oav;
                                                            TextView textView5 = (TextView) q5.b.a(view, R.id.oav);
                                                            if (textView5 != null) {
                                                                return new d0(frameLayout, linearLayout, weImageView, textView, frameLayout, nestedScrollView, wxRecyclerView, finderRefreshLayout, linearLayout2, textView2, progressBar, textView3, relativeLayout, weImageView2, textView4, textView5);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f429117a;
    }
}
