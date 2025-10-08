package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes10.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f142281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(h4 h4Var) {
        super(0);
        this.f142281d = h4Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f142281d.findViewById(R.id.hdb);
        int i16 = R.id.f39534o6;
        FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.f39534o6);
        if (frameLayout != null) {
            i16 = R.id.f39535o7;
            MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) q5.b.a(viewFindViewById, R.id.f39535o7);
            if (mMRoundCornerImageView != null) {
                i16 = R.id.b5e;
                WeImageView weImageView = (WeImageView) q5.b.a(viewFindViewById, R.id.b5e);
                if (weImageView != null) {
                    i16 = R.id.f41496g70;
                    WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewFindViewById, R.id.f41496g70);
                    if (wxRecyclerView != null) {
                        i16 = R.id.g7f;
                        TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.g7f);
                        if (textView != null) {
                            i16 = R.id.g8c;
                            WxRecyclerView wxRecyclerView2 = (WxRecyclerView) q5.b.a(viewFindViewById, R.id.g8c);
                            if (wxRecyclerView2 != null) {
                                i16 = R.id.g8f;
                                TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.g8f);
                                if (textView2 != null) {
                                    RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
                                    i16 = R.id.f42424k15;
                                    Guideline guideline = (Guideline) q5.b.a(viewFindViewById, R.id.f42424k15);
                                    if (guideline != null) {
                                        i16 = R.id.k16;
                                        MusicMVCardChooseView musicMVCardChooseView = (MusicMVCardChooseView) q5.b.a(viewFindViewById, R.id.k16);
                                        if (musicMVCardChooseView != null) {
                                            i16 = R.id.k1d;
                                            Guideline guideline2 = (Guideline) q5.b.a(viewFindViewById, R.id.k1d);
                                            if (guideline2 != null) {
                                                i16 = R.id.k1p;
                                                Guideline guideline3 = (Guideline) q5.b.a(viewFindViewById, R.id.k1p);
                                                if (guideline3 != null) {
                                                    i16 = R.id.k1q;
                                                    RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(viewFindViewById, R.id.k1q);
                                                    if (relativeLayout2 != null) {
                                                        i16 = R.id.k1x;
                                                        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.k1x);
                                                        if (linearLayout != null) {
                                                            i16 = R.id.kam;
                                                            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.kam);
                                                            if (linearLayout2 != null) {
                                                                i16 = R.id.kax;
                                                                WeImageView weImageView2 = (WeImageView) q5.b.a(viewFindViewById, R.id.kax);
                                                                if (weImageView2 != null) {
                                                                    return new ta3.d(relativeLayout, frameLayout, mMRoundCornerImageView, weImageView, wxRecyclerView, textView, wxRecyclerView2, textView2, relativeLayout, guideline, musicMVCardChooseView, guideline2, guideline3, relativeLayout2, linearLayout, linearLayout2, weImageView2);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
