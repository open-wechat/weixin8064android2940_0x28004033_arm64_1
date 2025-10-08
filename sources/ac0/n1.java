package ac0;

import android.content.Intent;
import com.tencent.mm.autogen.events.AcceptCouponCardEvent;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.event.IEvent;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class n1 extends com.tencent.mm.sdk.event.n {
    public n1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException, NumberFormatException, UnsupportedEncodingException {
        AcceptCouponCardEvent acceptCouponCardEvent = (AcceptCouponCardEvent) iEvent;
        if (acceptCouponCardEvent instanceof AcceptCouponCardEvent) {
            Intent intent = new Intent();
            dl.b bVar = acceptCouponCardEvent.f51308g;
            if (bVar != null) {
                intent.putExtra("card_list", bVar.f212354a);
                intent.putExtra("result_code", bVar.f212355b);
            }
            if (bVar == null || bVar.f212355b != -1) {
                h8.b().mmOnActivityResult(16, 0, intent);
            } else {
                h8.b().mmOnActivityResult(16, -1, intent);
            }
        }
        return false;
    }
}
