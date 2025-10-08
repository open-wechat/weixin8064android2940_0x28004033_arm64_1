package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.view.MusicMvSliderSeekBar;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes10.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z5 f142714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(z5 z5Var) {
        super(0);
        this.f142714d = z5Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f142714d.findViewById(R.id.k1s);
        int i16 = R.id.k1e;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.k1e);
        if (linearLayout != null) {
            i16 = R.id.k1f;
            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.k1f);
            if (linearLayout2 != null) {
                i16 = R.id.k1g;
                ImageView imageView = (ImageView) q5.b.a(viewFindViewById, R.id.k1g);
                if (imageView != null) {
                    i16 = R.id.k1h;
                    RecyclerView recyclerView = (RecyclerView) q5.b.a(viewFindViewById, R.id.k1h);
                    if (recyclerView != null) {
                        i16 = R.id.k1i;
                        MusicMvSliderSeekBar musicMvSliderSeekBar = (MusicMvSliderSeekBar) q5.b.a(viewFindViewById, R.id.k1i);
                        if (musicMvSliderSeekBar != null) {
                            i16 = R.id.k1r;
                            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.k1r);
                            if (textView != null) {
                                LinearLayout linearLayout3 = (LinearLayout) viewFindViewById;
                                i16 = R.id.k1t;
                                FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.k1t);
                                if (frameLayout != null) {
                                    i16 = R.id.k1u;
                                    TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.k1u);
                                    if (textView2 != null) {
                                        i16 = R.id.k1v;
                                        LinearLayout linearLayout4 = (LinearLayout) q5.b.a(viewFindViewById, R.id.k1v);
                                        if (linearLayout4 != null) {
                                            i16 = R.id.k1w;
                                            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) q5.b.a(viewFindViewById, R.id.k1w);
                                            if (roundedCornerFrameLayout != null) {
                                                return new ta3.c(linearLayout3, linearLayout, linearLayout2, imageView, recyclerView, musicMvSliderSeekBar, textView, linearLayout3, frameLayout, textView2, linearLayout4, roundedCornerFrameLayout);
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
