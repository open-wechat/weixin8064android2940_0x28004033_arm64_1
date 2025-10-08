package xz0;

import android.content.SharedPreferences;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.s2;

/* loaded from: classes.dex */
public class f extends com.tencent.mm.sdk.event.n {
    public f() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("system_config_prefs", 0);
        int i16 = sharedPreferences.getInt("new_launch_image_sub_type", 0);
        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        if (s2Var.f214046a == 43 && i16 > 0 && i16 == s2Var.f214047b) {
            String str = s2Var.f214048c;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(723L, 6L, 1L, false);
            sharedPreferences.edit().putInt("new_launch_image_res_version", checkResUpdateCacheFileEvent.f51400g.f214049d).commit();
            m2.j("MicroMsg.CheckResUpdateListener", "filePath: %s", str);
            a.b(str);
        }
        return false;
    }
}
