package bd4;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class b0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ c0 f14537d;

    public b0(c0 c0Var) {
        this.f14537d = c0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        c0 c0Var = this.f14537d;
        TextView textView = c0Var.f14544c;
        if (textView != null) {
            String[] strArr = c0Var.f14542a;
            textView.setText(strArr[c0Var.f14546e % strArr.length]);
        }
        c0Var.f14546e++;
        return true;
    }
}
