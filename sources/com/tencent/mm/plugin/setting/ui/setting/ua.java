package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes4.dex */
public final class ua extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SettingsDelAuthUI f152063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua(SettingsDelAuthUI settingsDelAuthUI) {
        super(0);
        this.f152063d = settingsDelAuthUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f152063d.findViewById(R.id.mpc);
        int i16 = R.id.moq;
        MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) q5.b.a(viewFindViewById, R.id.moq);
        if (mMRoundCornerImageView != null) {
            i16 = R.id.mor;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.mor);
            if (linearLayout != null) {
                i16 = R.id.mos;
                MMNeat7extView mMNeat7extView = (MMNeat7extView) q5.b.a(viewFindViewById, R.id.mos);
                if (mMNeat7extView != null) {
                    i16 = R.id.mot;
                    TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.mot);
                    if (textView != null) {
                        i16 = R.id.mou;
                        Button button = (Button) q5.b.a(viewFindViewById, R.id.mou);
                        if (button != null) {
                            i16 = R.id.mov;
                            TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.mov);
                            if (textView2 != null) {
                                i16 = R.id.mp0;
                                RecyclerView recyclerView = (RecyclerView) q5.b.a(viewFindViewById, R.id.mp0);
                                if (recyclerView != null) {
                                    ScrollView scrollView = (ScrollView) viewFindViewById;
                                    return new ip3.b(scrollView, mMRoundCornerImageView, linearLayout, mMNeat7extView, textView, button, textView2, recyclerView, scrollView);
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
