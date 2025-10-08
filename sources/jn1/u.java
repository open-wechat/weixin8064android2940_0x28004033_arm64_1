package jn1;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.cast.ui.ScreenCastActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ScreenCastActivity f281409d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ScreenCastActivity screenCastActivity) {
        super(0);
        this.f281409d = screenCastActivity;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f281409d.findViewById(R.id.bd_);
        int i16 = R.id.bd9;
        WeImageView weImageView = (WeImageView) q5.b.a(viewFindViewById, R.id.bd9);
        if (weImageView != null) {
            ScrollView scrollView = (ScrollView) viewFindViewById;
            i16 = R.id.cwk;
            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.cwk);
            if (textView != null) {
                i16 = R.id.kt3;
                ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.kt3);
                if (progressBar != null) {
                    i16 = R.id.kt4;
                    WeImageView weImageView2 = (WeImageView) q5.b.a(viewFindViewById, R.id.kt4);
                    if (weImageView2 != null) {
                        i16 = R.id.ku5;
                        WeImageView weImageView3 = (WeImageView) q5.b.a(viewFindViewById, R.id.ku5);
                        if (weImageView3 != null) {
                            i16 = R.id.mb5;
                            RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewFindViewById, R.id.mb5);
                            if (relativeLayout != null) {
                                i16 = R.id.mb6;
                                WeImageView weImageView4 = (WeImageView) q5.b.a(viewFindViewById, R.id.mb6);
                                if (weImageView4 != null) {
                                    i16 = R.id.ngy;
                                    Button button = (Button) q5.b.a(viewFindViewById, R.id.ngy);
                                    if (button != null) {
                                        i16 = R.id.ngz;
                                        RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(viewFindViewById, R.id.ngz);
                                        if (relativeLayout2 != null) {
                                            i16 = R.id.ni1;
                                            TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.ni1);
                                            if (textView2 != null) {
                                                return new zm1.a(scrollView, weImageView, scrollView, textView, progressBar, weImageView2, weImageView3, relativeLayout, weImageView4, button, relativeLayout2, textView2);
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
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
