package com.tencent.mm.plugin.voiceprint.ui;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintStateSettingUI f166190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(VoicePrintStateSettingUI voicePrintStateSettingUI) {
        super(0);
        this.f166190d = voicePrintStateSettingUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f166190d.getBodyView().findViewById(R.id.p6e);
        int i16 = R.id.cm8;
        Button button = (Button) q5.b.a(viewFindViewById, R.id.cm8);
        if (button != null) {
            i16 = R.id.kj9;
            MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) q5.b.a(viewFindViewById, R.id.kj9);
            if (mMSwitchBtn != null) {
                i16 = R.id.p65;
                LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.p65);
                if (linearLayout != null) {
                    i16 = R.id.p6a;
                    ImageView imageView = (ImageView) q5.b.a(viewFindViewById, R.id.p6a);
                    if (imageView != null) {
                        i16 = R.id.p6d;
                        LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.p6d);
                        if (linearLayout2 != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
                            i16 = R.id.p6f;
                            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.p6f);
                            if (textView != null) {
                                i16 = R.id.p6h;
                                LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewFindViewById, R.id.p6h);
                                if (linearLayout3 != null) {
                                    i16 = R.id.p6i;
                                    TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.p6i);
                                    if (textView2 != null) {
                                        return new dp.e(constraintLayout, button, mMSwitchBtn, linearLayout, imageView, linearLayout2, constraintLayout, textView, linearLayout3, textView2);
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
