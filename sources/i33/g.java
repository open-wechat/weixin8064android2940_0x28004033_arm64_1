package i33;

import com.tencent.mm.ui.widget.dialog.t1;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class g implements t1 {

    /* renamed from: a */
    public final /* synthetic */ j f266606a;

    public g(j jVar) {
        this.f266606a = jVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        HashMap map = new HashMap();
        map.put("confirm", Boolean.valueOf(z16));
        map.put("cancel", Boolean.TRUE);
        j jVar = this.f266606a;
        jVar.r().invoke(jVar.l(map));
    }
}
