package ce4;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class b implements d4 {

    /* renamed from: d */
    public final /* synthetic */ c f23269d;

    public b(c cVar) {
        this.f23269d = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        c cVar = this.f23269d;
        int[] iArr = cVar.f23270a;
        int i16 = iArr[cVar.f23272c % iArr.length];
        TextView textView = cVar.f23271b;
        if (textView != null) {
            if (-1 == i16) {
                textView.setText((CharSequence) null);
            } else {
                textView.setText(i16);
            }
        }
        cVar.f23272c++;
        return true;
    }
}
