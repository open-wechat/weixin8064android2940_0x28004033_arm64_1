package w94;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.topstory.ui.uic.TopStorySearchUIC;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import es2.n;
import h94.e0;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import mh4.l2;
import o10.u;
import o94.y;
import oh5.f0;
import sb0.e3;
import tb0.u0;

/* loaded from: classes9.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStorySearchUIC f389985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TopStorySearchUIC topStorySearchUIC) {
        super(1);
        this.f389985d = topStorySearchUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y yVar;
        e0 state = (e0) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof n94.b) && (yVar = ((n94.b) dVar).f309451b) != null) {
            int i16 = yVar.f317463d;
            int i17 = yVar.f317462c;
            TopStorySearchUIC topStorySearchUIC = this.f389985d;
            topStorySearchUIC.getClass();
            ((e3) ((u0) n0.c(u0.class))).getClass();
            Intent intentA = l2.a();
            intentA.putExtra("ftsneedkeyboard", true);
            intentA.putExtra("ftsbizscene", i17);
            intentA.putExtra("ftsType", i16);
            intentA.putExtra("key_change_search_icon", true);
            Map mapB = l2.b(i17, false, i16);
            ((u) ((q10.q) n0.c(q10.q.class))).getClass();
            long jG = n.g(1005);
            HashMap map = (HashMap) mapB;
            map.put("sessionId", String.valueOf(jG));
            map.put("subSessionId", String.valueOf(jG));
            map.put("isSug", "1");
            intentA.putExtra("sessionId", String.valueOf(jG));
            intentA.putExtra("subSessionId", String.valueOf(jG));
            String strE = l2.e(mapB, 0);
            intentA.putExtra("rawUrl", strE);
            intentA.putExtra("key_load_js_without_delay", true);
            intentA.putExtra("key_search_icon_and_hint_fix_default", true);
            intentA.putExtra("key_preload_biz", 4);
            intentA.putExtra("key_back_and_clear_query", true);
            m2.j("MicroMsg.TopStorySearchUIC", "openSearchPage searchType:" + i16 + " searchScene:" + i17 + " url:" + strE, null);
            oq4.l.z(topStorySearchUIC.getActivity(), intentA, null);
        }
        return f0.f319900a;
    }
}
