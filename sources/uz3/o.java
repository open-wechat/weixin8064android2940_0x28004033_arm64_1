package uz3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FullCardAdTimeLineItemNew f377148d;

    public o(FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew) {
        this.f377148d = fullCardAdTimeLineItemNew;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$6");
        Activity activity = this.f377148d.f159342f;
        if (activity == null || activity.isFinishing()) {
            m2.e("MicroMsg.FullCardAdTimeLineItemNew", "onCompletion, postDelayed-run activity isFinished", null);
        } else {
            FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew = this.f377148d;
            SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            fullCardAdTimeLineItemNew.f159409w = false;
            SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            if (this.f377148d.f159408v) {
                this.f377148d.f159407u.H0.f386225p.c(true);
                FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew2 = this.f377148d;
                fullCardAdTimeLineItemNew2.f159412z.j(fullCardAdTimeLineItemNew2.f159407u.H0.T.f386203c);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$6");
    }
}
