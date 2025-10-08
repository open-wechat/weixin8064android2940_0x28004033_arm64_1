package fe1;

import android.content.Context;
import android.view.View;

/* loaded from: classes10.dex */
public class l extends View {

    /* renamed from: d */
    public final /* synthetic */ m f228006d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context) {
        super(context);
        this.f228006d = mVar;
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        this.f228006d.getClass();
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int i18 = this.f228006d.f228008e;
        if (i18 > 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
        }
        super.onMeasure(i16, i17);
    }
}
