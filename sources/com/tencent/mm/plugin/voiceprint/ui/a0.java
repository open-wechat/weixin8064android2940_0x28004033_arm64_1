package com.tencent.mm.plugin.voiceprint.ui;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintCreateFinishUI f166174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(VoicePrintCreateFinishUI voicePrintCreateFinishUI) {
        super(0);
        this.f166174d = voicePrintCreateFinishUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f166174d.getBodyView().findViewById(R.id.p68);
        int i16 = R.id.p66;
        TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.p66);
        if (textView != null) {
            i16 = R.id.p67;
            TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.p67);
            if (textView2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
                i16 = R.id.p6_;
                Button button = (Button) q5.b.a(viewFindViewById, R.id.p6_);
                if (button != null) {
                    i16 = R.id.p6g;
                    ImageView imageView = (ImageView) q5.b.a(viewFindViewById, R.id.p6g);
                    if (imageView != null) {
                        return new dp.d(constraintLayout, textView, textView2, constraintLayout, button, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
