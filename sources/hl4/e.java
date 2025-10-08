package hl4;

import android.app.Activity;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fl4.w;
import java.util.Map;
import mh4.i2;
import mh4.l2;
import oq4.l;
import sb0.a2;
import sb0.e3;
import tb0.u0;
import tb0.v0;

/* loaded from: classes.dex */
public class e implements w {
    @Override // fl4.w
    public void Cb(Activity activity, String str) {
        if (!o1.g(0)) {
            m2.e("MicroMsg.FTS.SearchOneSearchOpener", "fts h5 template not avail", null);
            return;
        }
        ((e3) ((u0) n0.c(u0.class))).getClass();
        Intent intentA = l2.a();
        intentA.putExtra("ftsbizscene", 20);
        ((e3) ((u0) n0.c(u0.class))).getClass();
        Map mapB = l2.b(20, true, 0);
        intentA.putExtra("ftsneedkeyboard", true);
        intentA.putExtra("rawUrl", l2.e(mapB, 0));
        l.j(activity, "webview", ".ui.tools.fts.FTSSearchOneSearchWebViewUI", intentA, null);
    }

    @Override // fl4.w
    public String Yc(String str) {
        ((a2) ((v0) n0.c(v0.class))).getClass();
        return i2.d("discoverSearchEntry").optString("labIcon");
    }

    @Override // fl4.w
    public String p9(String str) {
        ((a2) ((v0) n0.c(v0.class))).getClass();
        String strOptString = i2.d("discoverSearchEntry").optString("wording");
        return x8.K0(strOptString) ? a3.f181960a.getString(R.string.cfz) : strOptString;
    }
}
