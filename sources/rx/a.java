package rx;

import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.p7;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import v52.d5;
import wq4.vi2;

/* loaded from: classes3.dex */
public final class a {
    public a(i iVar) {
    }

    public final void a(TextView priceTv, int i16, int i17, vi2 item, boolean z16) {
        o.g(priceTv, "priceTv");
        o.g(item, "item");
        String string = item.getString(46);
        boolean z17 = false;
        if (string != null) {
            if (string.length() > 0) {
                z17 = true;
            }
        }
        if (z17) {
            priceTv.setText(item.getString(46));
        } else {
            priceTv.setText(a3.f181960a.getResources().getString(R.string.nck, ((p7) ((d5) n0.c(d5.class))).sa(i17)));
        }
        m2.j("MicroMsg.FinderLiveShoppingPriceView", "set product price for " + item.getString(9) + ", price = " + ((Object) priceTv.getText()), null);
        if (i17 > i16 || i17 < 0) {
            m2.j("MicroMsg.FinderLiveShoppingPriceView", "invalid price,min:" + i17 + ",max:" + i16, null);
        }
    }
}
