package dq4;

import com.tencent.mm.pluginsdk.ui.preference.FMessageListView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.t6;
import ht4.o0;
import ht4.u0;

/* loaded from: classes7.dex */
public class m implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FMessageListView f215588d;

    public m(FMessageListView fMessageListView) {
        this.f215588d = fMessageListView;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        long jU;
        FMessageListView fMessageListView = this.f215588d;
        if (fMessageListView.f180634o) {
            return;
        }
        fMessageListView.getClass();
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.FMessageListView", "updateFMsg, id is null", null);
            return;
        }
        try {
            jU = x8.U(str, 0L);
        } catch (Exception e16) {
            m2.e("MicroMsg.FMessageListView", "updateFMsg, id = " + str + ", ex = " + e16.getMessage(), null);
            jU = 0L;
        }
        if (jU == 0) {
            m2.e("MicroMsg.FMessageListView", "updateFMsg fail, sysRowId is invalid", null);
            return;
        }
        t6 t6Var = new t6();
        if (!yv0.w.da().get(jU, t6Var)) {
            m2.e("MicroMsg.FMessageListView", "updateFMsg, get fail, id = " + jU, null);
            return;
        }
        j jVar = fMessageListView.f180630h;
        if (jVar == null || !jVar.f215582a.equals(t6Var.field_talker)) {
            return;
        }
        String str2 = fMessageListView.f180630h.f215584c;
        if (str2 != null && str2.length() > 0) {
            fMessageListView.setVisibility(0);
        }
        fMessageListView.a(r.b(fMessageListView.f180629g, t6Var));
    }
}
