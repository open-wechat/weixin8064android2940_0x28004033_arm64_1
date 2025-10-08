package g10;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import java.util.Map;
import nt0.kc;

/* loaded from: classes7.dex */
public final class x implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f234973a;

    public x(z zVar) {
        this.f234973a = zVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        int i16;
        if (r4.H("message_fold_config2").n("fold_button_status_int_sync", 65536) != 65536) {
            i16 = r4.M("message_fold_config2").n("fold_button_status_int_sync", 65536) == 131072 ? 2 : 3;
        } else {
            i16 = 1;
        }
        HashMap map = new HashMap();
        map.put("forward_sid", com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196124b);
        map.put("forward_version", 1);
        map.put("forwarding_lists_state", Integer.valueOf(i16));
        boolean zB = kotlin.jvm.internal.o.b(str, "page_in");
        z zVar = this.f234973a;
        if (zB) {
            map.put("forward_init_time_ms", Long.valueOf(zVar.f234976e));
        } else if (kotlin.jvm.internal.o.b(str, "page_out")) {
            map.put("forward_page_out_type", Integer.valueOf(zVar.f234978g));
            map.put("forward_finish_time_ms", Long.valueOf(kc.c() - zVar.I3()));
        }
        return map;
    }
}
