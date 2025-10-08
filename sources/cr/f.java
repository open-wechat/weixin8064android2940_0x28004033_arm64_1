package cr;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public class f extends u55.a {
    public f(i iVar) {
    }

    @Override // u55.a
    public boolean a() {
        return r4.G().getInt("heavy_user_session_cnt", -1) >= 520;
    }
}
