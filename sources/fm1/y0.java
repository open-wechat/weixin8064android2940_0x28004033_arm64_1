package fm1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.ShareCouponCardEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import dl.hu;

/* loaded from: classes7.dex */
public class y0 extends com.tencent.mm.sdk.event.n {
    public y0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ShareCouponCardEvent shareCouponCardEvent = (ShareCouponCardEvent) iEvent;
        if (shareCouponCardEvent instanceof ShareCouponCardEvent) {
            hu huVar = shareCouponCardEvent.f52115g;
            String str = huVar.f213083a;
            long j16 = huVar.f213084b;
            String str2 = huVar.f213086d;
            gm1.f fVarD = um1.u.d(str);
            if (fVarD == null) {
                m2.e("ShareCardEventListener", "item == null", null);
            } else if (TextUtils.isEmpty(str)) {
                m2.e("ShareCardEventListener", "cardAppMsg is empty", null);
            } else {
                i8 i8VarCh = sn0.g0.ch(shareCouponCardEvent.f52115g.f213085c, j16);
                if (i8VarCh == null) {
                    m2.e("ShareCardEventListener", "msg == null", null);
                } else {
                    rn0.q qVarU = rn0.q.u(i8VarCh.j());
                    if (qVarU != null) {
                        qVarU.S0 = um1.u.c(fVarD);
                        qVarU.R0 = str;
                        qVarU.T0 = fVarD.f254408g;
                        qVarU.U0 = fVarD.f254405d;
                        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
                        gm1.q qVar = new gm1.q(qVarU.f347499y);
                        ((r20.e) fVar).getClass();
                        Bitmap bitmapD = yy0.w0.d(qVar);
                        byte[] bArrA = bitmapD != null ? com.tencent.mm.sdk.platformtools.x.a(bitmapD) : null;
                        em1.e eVar = (em1.e) bv4.n0.c(em1.e.class);
                        String str3 = qVarU.f347415d;
                        String str4 = fVarD.f254408g;
                        ((dm1.a) eVar).getClass();
                        ((Integer) com.tencent.mm.pluginsdk.model.app.t0.I(qVarU, str3, str4, str2, null, bArrA).first).intValue();
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
