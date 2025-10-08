package bu3;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.u7;

/* loaded from: classes3.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18096e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f18097f;

    public e(f fVar, int i16, String str) {
        this.f18097f = fVar;
        this.f18095d = i16;
        this.f18096e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt$4");
        try {
            int i16 = this.f18095d;
            String string = this.f18096e;
            f fVar = this.f18097f;
            if (i16 == 0) {
                Context contextB = f.b(fVar);
                if (TextUtils.isEmpty(string)) {
                    string = f.b(fVar).getString(R.string.j6q);
                }
                u7.h(contextB, string);
            } else {
                Context contextB2 = f.b(fVar);
                if (TextUtils.isEmpty(string)) {
                    string = f.b(fVar).getString(R.string.j6p);
                }
                u7.g(contextB2, string);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt$4");
    }
}
