package ns2;

import bv4.n0;
import com.tencent.mm.repairer.config.search.RepairerConfigSearchYuanbaoNoAdInfo;
import com.tencent.mm.sdk.platformtools.m2;
import dj.b0;
import dj.w;
import ej.i;
import ej.m;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f314024d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        m mVarAa;
        if (qy1.d.g().c(new RepairerConfigSearchYuanbaoNoAdInfo()) == 1) {
            m2.j("MicroMsg.FTS.FTSVoiceAISearchViewHelper", "[fts] hardcode no adinfo", null);
            mVarAa = null;
        } else {
            mVarAa = ((w) ((i) n0.c(i.class))).aa(b0.f211801h);
        }
        StringBuilder sb6 = new StringBuilder("[fts] getAdInfo(MagicAdPosId.SEARCH_SIDEBAR) returns ");
        sb6.append(mVarAa != null ? mVarAa.f221725a : null);
        m2.j("MicroMsg.FTS.FTSVoiceAISearchViewHelper", sb6.toString(), null);
        return mVarAa;
    }
}
