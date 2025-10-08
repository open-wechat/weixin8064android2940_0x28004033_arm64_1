package qp3;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelsimple.e1;
import com.tencent.mm.plugin.setting.ui.qrcode.ShareToQQUI;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;
import vz0.i0;

/* loaded from: classes7.dex */
public class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareToQQUI f338786d;

    public i(ShareToQQUI shareToQQUI) {
        this.f338786d = shareToQQUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        e1 e1Var;
        ShareToQQUI shareToQQUI = this.f338786d;
        shareToQQUI.f150731i = true;
        int i16 = shareToQQUI.f150729g;
        if (i16 == 2 || i16 == 1) {
            p90.j jVar = (p90.j) n0.c(p90.j.class);
            String string = shareToQQUI.f150728f.getText().toString();
            int i17 = shareToQQUI.f150729g;
            boolean z16 = i17 == 1;
            boolean z17 = i17 == 2;
            ((o90.e) jVar).getClass();
            e1Var = new e1(string, z16, false, z17, true);
        } else {
            if (i16 != 4) {
                tw4.e1.i(shareToQQUI.getContext(), R.string.j3t, R.string.f46545yv);
                return true;
            }
            long jR1 = x8.r1((Long) j1.u().d().l(65831, null));
            String str = (String) j1.u().d().l(65830, null);
            if (str == null) {
                str = "";
            }
            if (System.currentTimeMillis() - jR1 > 86400000 && str.length() > 0) {
                shareToQQUI.f150730h = new com.tencent.mm.ui.mmfb.sdk.l();
                shareToQQUI.f150730h.g(str);
                new i0(shareToQQUI.f150730h, new g(this)).c();
            }
            p90.j jVar2 = (p90.j) n0.c(p90.j.class);
            String string2 = shareToQQUI.f150728f.getText().toString();
            ((o90.e) jVar2).getClass();
            e1Var = new e1(string2);
        }
        j1.d().g(e1Var);
        shareToQQUI.f150727e = tw4.e1.P(shareToQQUI.getContext(), shareToQQUI.getString(R.string.f46545yv), shareToQQUI.getString(R.string.f46524yb), true, true, new h(this, e1Var));
        return true;
    }
}
