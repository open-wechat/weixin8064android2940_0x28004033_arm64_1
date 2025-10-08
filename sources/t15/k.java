package t15;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k extends h3 {
    public k(View view) {
        super(view);
        TextView textView = (TextView) this.itemView.findViewById(R.id.f42275jg3);
        if (textView != null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            textView.setVisibility(0);
            textView.setText("build=" + com.tencent.mm.sdk.platformtools.z.f182616a + "\nrev=" + com.tencent.mm.sdk.platformtools.z.f182620e);
        }
    }
}
