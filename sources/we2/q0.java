package we2;

import android.content.Intent;
import com.tencent.mm.ui.rc;
import java.util.List;

/* loaded from: classes2.dex */
public final class q0 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cf2.a f391402a;

    public q0(cf2.a aVar) {
        this.f391402a = aVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        cf2.a aVar;
        ye2.a aVar2;
        if (i16 != -1 || intent == null || (aVar = this.f391402a) == null || (aVar2 = (ye2.a) ((com.tencent.mm.plugin.finder.megavideo.topstory.flow.b1) aVar).f113979a.get()) == null) {
            return;
        }
        long longExtra = intent.getLongExtra("key_see_later_data_key", 0L);
        ye2.p0 p0Var = (ye2.p0) aVar2;
        oh5.l lVar = u0.f391432g;
        if (lVar == null || longExtra != ((Number) lVar.f319907d).longValue()) {
            return;
        }
        p0Var.j().i((List) lVar.f319908e, null);
        u0.f391432g = null;
    }
}
