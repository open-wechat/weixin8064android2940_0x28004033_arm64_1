package e70;

import android.content.res.Configuration;
import com.tencent.tinker.entry.ApplicationLike;
import rd5.t0;
import sg0.q;

/* loaded from: classes11.dex */
public class k implements q {
    @Override // sg0.q
    public void Df(ApplicationLike applicationLike, Configuration configuration) {
    }

    @Override // sg0.q
    public void H3(ApplicationLike applicationLike, int i16) {
        if (i16 <= 15) {
            ((t0) t0.f344539d).h(new j(this, i16), "MicroMsg.PluginPerformance");
        }
    }

    @Override // sg0.q
    public void H4(ApplicationLike applicationLike) {
        ((t0) t0.f344539d).h(new i(this), "MicroMsg.PluginPerformance");
    }

    @Override // sg0.q
    public void pc(ApplicationLike applicationLike) {
    }
}
