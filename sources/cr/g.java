package cr;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public class g extends u55.a {
    public g(i iVar) {
    }

    @Override // u55.a
    public boolean a() {
        return r4.G().getLong("extreme_storage_wechat_total", -1L) >= 25000000000L;
    }
}
