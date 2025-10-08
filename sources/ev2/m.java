package ev2;

import android.content.res.Configuration;
import com.tencent.mm.ui.oj;
import com.tencent.tinker.entry.ApplicationLike;

/* loaded from: classes6.dex */
public class m implements sg0.q {
    @Override // sg0.q
    public void Df(ApplicationLike applicationLike, Configuration configuration) {
        qv2.j jVarD;
        if (oj.I() && oj.F() && (jVarD = qv2.j.d()) != null) {
            jVarD.f340483g.h(String.format("if (SystemInfo == 'undefined' || SystemInfo.isDarkMode == 'undefined) {return;} SystemInfo.isDarkMode=%b; console.log(SystemInfo.isDarkMode);", Boolean.valueOf(oj.C())), null);
        }
    }

    @Override // sg0.q
    public void H3(ApplicationLike applicationLike, int i16) {
    }

    @Override // sg0.q
    public void H4(ApplicationLike applicationLike) {
    }

    @Override // sg0.q
    public void pc(ApplicationLike applicationLike) {
    }
}
