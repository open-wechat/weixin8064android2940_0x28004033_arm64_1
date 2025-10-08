package ck1;

import android.content.Intent;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashMap;
import java.util.Map;
import sb0.e3;

/* loaded from: classes7.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceIndexUI f24572d;

    public y(BrandServiceIndexUI brandServiceIndexUI) {
        this.f24572d = brandServiceIndexUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        if (this.f24572d.f88561g == 1) {
            i16 = 186;
            i17 = 52;
        } else {
            i16 = 6;
            i17 = 51;
        }
        int i18 = i16;
        int i19 = i17;
        ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Intent intentA = mh4.l2.a();
        intentA.putExtra("KRightBtn", true);
        intentA.putExtra("ftsneedkeyboard", true);
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsType", i19);
        intentA.putExtra("ftsbizscene", i18);
        ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Map mapB = mh4.l2.b(i18, false, i19);
        ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        String strF = mh4.l2.f(i18);
        HashMap map = (HashMap) mapB;
        map.put("sessionId", strF);
        map.put("subSessionId", strF);
        intentA.putExtra("sessionId", strF);
        intentA.putExtra("key_preload_biz", 4);
        ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        intentA.putExtra("rawUrl", mh4.l2.e(mapB, 0));
        oq4.l.z(a3.f181960a, intentA, null);
        mh4.e2.a(i18, strF, strF, false, "", i19, "", false, "");
    }
}
