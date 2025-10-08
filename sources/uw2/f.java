package uw2;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.base.stub.WXEntryActivity;
import com.tencent.mm.plugin.base.stub.z0;
import com.tencent.mm.plugin.gamesharecard.LiteAppBizDataInfo;
import wq4.h73;
import wq4.zw3;

/* loaded from: classes8.dex */
public class f implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vw2.e f376456d;

    public f(h hVar, vw2.e eVar) {
        this.f376456d = eVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) throws Throwable {
        vw2.e eVar = this.f376456d;
        if (i16 != 0 || i17 != 0) {
            WXEntryActivity wXEntryActivity = ((z0) eVar).f88407b;
            if (str != null) {
                int i18 = WXEntryActivity.f88266z;
                wXEntryActivity.Z6(str);
                return 0;
            }
            String string = wXEntryActivity.getResources().getString(R.string.j46);
            int i19 = WXEntryActivity.f88266z;
            wXEntryActivity.Z6(string);
            return 0;
        }
        h73 h73Var = (h73) oVar.f66621b.f66604a;
        if (h73Var == null) {
            return 0;
        }
        zw3 zw3Var = h73Var.f400590e;
        LiteAppBizDataInfo liteAppBizDataInfo = new LiteAppBizDataInfo(zw3Var.f416434d, zw3Var.f416435e, zw3Var.f416436f, zw3Var.f416437g, Integer.valueOf(zw3Var.f416438h), h73Var.f400590e.f416439i);
        String str2 = h73Var.f400589d;
        z0 z0Var = (z0) eVar;
        WXEntryActivity wXEntryActivity2 = z0Var.f88407b;
        if (str2 == null) {
            String string2 = wXEntryActivity2.getResources().getString(R.string.j46);
            int i26 = WXEntryActivity.f88266z;
            wXEntryActivity2.Z6(string2);
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("kWXEntryActivity_bundle_game_share_card_msgid", str2);
        bundle.putParcelable("kWXEntryActivity_bundle_game_share_card_liteapp", liteAppBizDataInfo);
        int i27 = WXEntryActivity.f88266z;
        wXEntryActivity2.P6(z0Var.f88406a, bundle);
        return 0;
    }
}
