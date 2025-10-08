package ge3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class n implements d4 {

    /* renamed from: d */
    public final /* synthetic */ u f237800d;

    public n(u uVar) {
        this.f237800d = uVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        u uVar = this.f237800d;
        m2.j(uVar.f237809g, "errorTimeHandler callback", null);
        TextView textView = (TextView) uVar.findViewById(R.id.kpz);
        if (textView != null) {
            textView.setText(uVar.f237808f.getString(R.string.hg8));
        }
        if (textView == null) {
            return false;
        }
        textView.setTextColor(is4.a.d(uVar.f237808f, R.color.jj));
        return false;
    }
}
