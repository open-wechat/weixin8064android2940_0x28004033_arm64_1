package y62;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class ek implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ nk f430540d;

    public ek(nk nkVar) {
        this.f430540d = nkVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        nk nkVar = this.f430540d;
        com.tencent.mm.sdk.platformtools.m2.j(nkVar.f431342p, "[hasLikedLive] b = " + bool, null);
        View viewS3 = nkVar.S3(nkVar);
        if (viewS3 != null && viewS3.getVisibility() == 0) {
            kotlin.jvm.internal.o.d(bool);
            if (bool.booleanValue()) {
                TextView textViewQ3 = nkVar.Q3();
                if (textViewQ3 != null) {
                    textViewQ3.setText(nkVar.B3().getString(R.string.m89));
                }
                WeImageView weImageViewP3 = nkVar.P3();
                if (weImageViewP3 == null) {
                    return;
                }
                weImageViewP3.setVisibility(8);
                return;
            }
            TextView textViewQ32 = nkVar.Q3();
            if (textViewQ32 != null) {
                textViewQ32.setText(nkVar.B3().getString(R.string.m8_));
            }
            WeImageView weImageViewP32 = nkVar.P3();
            if (weImageViewP32 == null) {
                return;
            }
            weImageViewP32.setVisibility(0);
        }
    }
}
