package gl;

import java.util.HashMap;

/* loaded from: classes4.dex */
public class cd extends xu4.a0 {

    /* renamed from: i, reason: collision with root package name */
    public static cd f248811i;

    /* renamed from: j, reason: collision with root package name */
    public static final HashMap f248812j;

    static {
        HashMap map = new HashMap();
        f248812j = map;
        map.put(-403906948, new vc());
        map.put(268557265, new wc());
        map.put(20610547, new xc());
        map.put(1692712704, new yc());
        map.put(-491946003, new zc());
        map.put(1810537579, new ad());
        map.put(-1687968802, new bd());
    }

    public cd() {
        System.currentTimeMillis();
        nh5.a.g(null, rg0.j1.b().h() != 0);
        if (!w("", rg0.j1.u().h() + "enFavorite.db", "", rg0.j1.b().h(), vn.w0.g(true), f248812j, true)) {
            throw new nt0.c(1);
        }
        String str = this.f427750g;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteDataBase", "dbinit failed :" + str, null);
            vs4.c.b("init db Favorite Failed: [ " + str + "]", "DBinit");
        }
        System.currentTimeMillis();
    }

    @Override // xu4.a0
    public void p(String str) {
        super.p(str);
        f248811i = null;
    }
}
