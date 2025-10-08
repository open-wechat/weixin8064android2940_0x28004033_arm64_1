package m83;

import android.webkit.ValueCallback;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.model.e3;
import tw4.u7;

/* loaded from: classes13.dex */
public final class o implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ p f303488a;

    public o(p pVar) {
        this.f303488a = pVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            return;
        }
        p pVar = this.f303488a;
        if (num != null && -17 == num.intValue()) {
            u7.g(pVar.getContext(), pVar.getContext().getString(R.string.cf7));
        } else {
            u7.g(pVar.getContext(), pVar.getContext().getString(R.string.ibr));
        }
        k1 mScreenReportData = pVar.getMScreenReportData();
        if (mScreenReportData != null) {
            kotlin.jvm.internal.o.d(num);
            mScreenReportData.f303469j = num.intValue();
        }
        e3.sa().h();
    }
}
