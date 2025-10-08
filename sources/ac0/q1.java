package ac0;

import android.content.Intent;
import com.tencent.mm.autogen.events.ConsumedCouponCardCodeEvent;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.event.IEvent;
import dl.o3;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class q1 extends com.tencent.mm.sdk.event.n {
    public q1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException, NumberFormatException, UnsupportedEncodingException {
        ConsumedCouponCardCodeEvent consumedCouponCardCodeEvent = (ConsumedCouponCardCodeEvent) iEvent;
        if (consumedCouponCardCodeEvent instanceof ConsumedCouponCardCodeEvent) {
            Intent intent = new Intent();
            o3 o3Var = consumedCouponCardCodeEvent.f51422g;
            if (o3Var == null || o3Var.f213740a != -1) {
                h8.b().mmOnActivityResult(29, 0, intent);
            } else {
                h8.b().mmOnActivityResult(29, -1, intent);
            }
        }
        return false;
    }
}
