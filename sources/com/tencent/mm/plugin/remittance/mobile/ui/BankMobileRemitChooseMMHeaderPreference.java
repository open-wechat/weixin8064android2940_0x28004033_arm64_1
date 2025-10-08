package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class BankMobileRemitChooseMMHeaderPreference extends Preference {
    public final Map K;

    public BankMobileRemitChooseMMHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = new HashMap();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.acq);
        TextView textView = (TextView) view.findViewById(R.id.acr);
        if (!x8.K0(null)) {
            Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(null);
            if (bitmapFa != null) {
                imageView.setImageBitmap(bitmapFa);
            } else if (!x8.K0(null)) {
                a aVar = new a(this, imageView);
                ((HashMap) this.K).put(null, aVar);
                ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(null, aVar);
            }
        }
        if (x8.K0(null)) {
            return;
        }
        textView.setText((CharSequence) null);
    }

    public BankMobileRemitChooseMMHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = new HashMap();
    }

    public BankMobileRemitChooseMMHeaderPreference(Context context) {
        super(context);
        this.K = new HashMap();
    }
}
