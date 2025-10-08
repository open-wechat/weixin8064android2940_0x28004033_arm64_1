package vh4;

import android.content.Intent;
import b32.a1;
import bv4.n0;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import gj4.y2;
import java.util.Map;
import pp2.f5;

/* loaded from: classes.dex */
public final class m extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m f381859d = new m();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.WebSearch.OpenFinderProfileJSApi", "handleMsg params:" + msg.f247333a, null);
        Map map = msg.f247333a;
        String strE = o1.e(map, "userName");
        String strE2 = o1.e(map, "reportExtraInfo");
        Intent intent = new Intent();
        intent.putExtra("finder_username", strE);
        intent.putExtra("report_scene", 14);
        intent.putExtra("key_enter_profile_type", 1);
        intent.putExtra("key_extra_info", strE2);
        boolean z16 = o1.d(map, "isInsideFinder", 0) == 1 || o1.c(map, "isInsideFinder", false);
        int iD = o1.d(map, "commentScene", 0);
        intent.putExtra("key_is_in_finder", z16);
        intent.putExtra("key_entry_type", iD);
        ((w6) ((f5) n0.c(f5.class))).Rb(6, 2, 32, intent);
        ((f5) n0.c(f5.class)).getClass();
        a1.f11528a.t(env.f247396a, intent);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "openFinderProfileJsApi";
    }
}
