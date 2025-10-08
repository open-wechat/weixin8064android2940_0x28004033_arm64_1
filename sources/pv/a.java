package pv;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f330825d;

    public a(f fVar) {
        this.f330825d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = !((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).aa(11, 2);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Intent intentA = mh4.l2.a();
        intentA.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, com.tencent.mm.sdk.platformtools.a3.j(R.string.fh4));
        intentA.putExtra("searchbar_tips", com.tencent.mm.sdk.platformtools.a3.j(R.string.fh4));
        intentA.putExtra("KRightBtn", true);
        intentA.putExtra("ftsneedkeyboard", z16);
        intentA.putExtra("publishIdPrefix", "bs");
        intentA.putExtra("ftsType", 2);
        intentA.putExtra("ftsbizscene", 11);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Map mapB = mh4.l2.b(11, true, 2);
        tb0.u0 u0Var = (tb0.u0) bv4.n0.c(tb0.u0.class);
        HashMap map = (HashMap) mapB;
        int iD1 = x8.D1((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
        ((sb0.e3) u0Var).getClass();
        String strF = mh4.l2.f(iD1);
        map.put("sessionId", strF);
        intentA.putExtra("key_preload_biz", 4);
        intentA.putExtra("sessionId", strF);
        ((com.tencent.mm.plugin.websearch.r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).getClass();
        intentA.putExtra("rawUrl", mh4.l2.e(mapB, 0));
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.addFlags(67108864);
        boolean zC = oj.C();
        f fVar = this.f330825d;
        Bundle bundle = !zC ? ActivityOptions.makeSceneTransitionAnimation(fVar.f330863d, new Pair[0]).toBundle() : null;
        ((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).getClass();
        String strOptString = mh4.i2.d("entranceWording").optString("bizAccountTopSearch");
        if (!TextUtils.isEmpty(strOptString)) {
            intentA.putExtra("key_search_input_hint", strOptString);
        }
        oq4.l.z(fVar.f330863d, intentA, bundle);
    }
}
