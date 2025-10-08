package r01;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class a {
    public static Intent a(q01.b bVar) {
        if (bVar == null) {
            m2.e("MicroMsg.AddrUtil", "addressObj == null", null);
            return null;
        }
        Intent intent = new Intent();
        intent.putExtra("addressID", bVar.f332028d);
        intent.putExtra("nationalCode", bVar.f332037p);
        intent.putExtra("userName", bVar.f332035n);
        intent.putExtra("telNumber", bVar.f332036o);
        intent.putExtra("addressPostalCode", bVar.f332033i);
        intent.putExtra("proviceFirstStageName", bVar.f332030f);
        intent.putExtra("addressCitySecondStageName", bVar.f332031g);
        intent.putExtra("addressCountiesThirdStageName", bVar.f332032h);
        intent.putExtra("addressCountiesFourStageName", bVar.f332038q);
        intent.putExtra("addressDetailInfo", bVar.f332034m);
        intent.putExtra("formatErrorCode", 0);
        return intent;
    }
}
