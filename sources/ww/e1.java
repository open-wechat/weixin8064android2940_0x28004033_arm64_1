package ww;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import tq4.jg;
import tq4.kg;
import tq4.rh;

/* loaded from: classes4.dex */
public final class e1 implements tf1.j {

    /* renamed from: d */
    public final /* synthetic */ f1 f417677d;

    public e1(f1 f1Var) {
        this.f417677d = f1Var;
    }

    @Override // tf1.j
    public void onAuthResponse(jg jgVar, kg kgVar, boolean z16) {
        int i16 = z16 ? 1 : 7;
        long jT = rg0.j1.u().d().t(y2.USERINFO_BYP_INFO_KEY_LONG_SYNC, 0L);
        m2.j("MMTypingFeatureService", "onAuthResponse autoAuth=" + z16 + " docgi syncKey=" + jT, null);
        f1.aa(this.f417677d, jT, i16);
    }

    @Override // tf1.j
    public void onRegResponse(rh rhVar, String str, int i16, String str2, String str3, int i17) {
    }
}
