package i33;

import com.tencent.mm.ui.widget.dialog.t1;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class f implements t1 {

    /* renamed from: a */
    public final /* synthetic */ j f266605a;

    public f(j jVar) {
        this.f266605a = jVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        HashMap map = new HashMap();
        map.put("confirm", Boolean.valueOf(z16));
        map.put("cancel", Boolean.FALSE);
        j jVar = this.f266605a;
        jVar.r().invoke(jVar.l(map));
    }
}
