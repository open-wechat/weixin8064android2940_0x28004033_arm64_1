package cm4;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes6.dex */
public class w implements d4 {

    /* renamed from: d */
    public final /* synthetic */ x f25343d;

    public w(x xVar) {
        this.f25343d = xVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        x xVar = this.f25343d;
        if (!xVar.f25355k || xVar.f25354j) {
            SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("we_pkg_sp", 4);
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("white_screen_times", 0).commit();
            }
        } else {
            m2.j("MicroMsg.Wepkg.WePkgPlugin", "white screen", null);
            x3.h(new v(this));
        }
        return false;
    }
}
