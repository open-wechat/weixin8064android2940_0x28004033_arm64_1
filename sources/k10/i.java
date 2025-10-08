package k10;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class i implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ k f285554a;

    public i(k kVar) {
        this.f285554a = kVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        HashMap map = new HashMap();
        map.put("forward_sid", com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196124b);
        k kVar = this.f285554a;
        map.put("forw_confirm_screen_from", Integer.valueOf(kVar.f285559g));
        if (o.b(str, "page_out")) {
            map.put("forward_close_type", Integer.valueOf(kVar.f285556d));
        }
        return map;
    }
}
