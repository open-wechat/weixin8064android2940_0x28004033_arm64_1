package vj;

import android.content.Context;
import android.os.Bundle;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.nb0;
import gf5.vc0;
import gf5.xc0;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public interface n6 {
    e9 A();

    int a();

    float b();

    ka c();

    void d(float f16);

    boolean e(String str);

    String f(int i16);

    do5.v g();

    int getDuration();

    r9 getType();

    do5.j h();

    kb0 i();

    boolean isAvailable();

    int j();

    void k(String str, kb0 kb0Var, x74.e eVar);

    void l(String str, x74.e eVar);

    boolean m(r9 r9Var, String str, fz fzVar, String str2);

    void n(boolean z16);

    boolean next();

    void o(Context context, boolean z16, kb0 kb0Var, x74.e eVar, jx jxVar, Bundle bundle, vc0 vc0Var, a aVar, Boolean bool, di5.a aVar2);

    void p(boolean z16);

    boolean pause();

    boolean q(String str);

    void r(boolean z16);

    boolean resume();

    void s(jx jxVar);

    boolean seekTo(long j16);

    boolean stop();

    void t(int i16);

    boolean u();

    void v(kb0 kb0Var, List list, jx jxVar, nb0 nb0Var, x74.e eVar);

    JSONObject w(kb0 kb0Var, float f16);

    Context x();

    xc0 y();

    boolean z();
}
