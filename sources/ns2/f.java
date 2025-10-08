package ns2;

import com.tencent.mm.plugin.fts.ui.k2;
import com.tencent.mm.plugin.fts.ui.p0;
import com.tencent.mm.plugin.fts.ui.widget.n;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class f implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f314028a;

    public f(g gVar) {
        this.f314028a = gVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.p0
    public void a(k2 k2Var, boolean z16, boolean z17, Boolean bool, boolean z18, boolean z19) {
        n nVar;
        m2.j("MicroMsg.FTS.FTSVoiceAISearchViewHelper", "[aisearch] onRelevantSearchAdded: isFromAdapter=" + z16 + ", isSugTop=" + bool + ", isRelevantResult=" + z18, null);
        if (z19 || (nVar = this.f314028a.f314031e) == null) {
            return;
        }
        nVar.p();
    }
}
