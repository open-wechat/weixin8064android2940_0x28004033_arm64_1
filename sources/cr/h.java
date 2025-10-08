package cr;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.r4;
import rg0.j1;

/* loaded from: classes9.dex */
public class h extends u55.a {
    public h(i iVar) {
    }

    @Override // u55.a
    public boolean a() {
        String strJ = j1.b().j();
        if (TextUtils.isEmpty(strJ)) {
            return false;
        }
        String string = r4.G().getString("heavy_user_game_" + strJ, "");
        return !TextUtils.isEmpty(string) && Integer.valueOf(string.split(":")[0]).intValue() >= 3;
    }
}
