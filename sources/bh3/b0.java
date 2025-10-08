package bh3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import tw4.d5;
import tw4.u7;

/* loaded from: classes6.dex */
public class b0 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f15943d;

    public b0(ComposeUI composeUI) {
        this.f15943d = composeUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ComposeUI composeUI = this.f15943d;
        if (!composeUI.G || !ComposeUI.K6(composeUI, false) || composeUI.N != 20) {
            return true;
        }
        xg3.j jVar = new xg3.j();
        jVar.f423458d = composeUI.C;
        jVar.f423459e = composeUI.D;
        jVar.f423460f = composeUI.f145620f.getMailAddrs();
        jVar.f423461g = composeUI.f145625m.getMailAddrs();
        jVar.f423462h = composeUI.f145628p.getMailAddrs();
        jVar.f423464m = composeUI.f145631r.getText().toString();
        jVar.f423463i = composeUI.f145641z.e();
        int i16 = composeUI.N;
        if (i16 != 21 && i16 == 20) {
            jVar.f423465n = composeUI.O6();
            jVar.f423466o = composeUI.N;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.ComposeUI", "save draft mail as normal mode", null);
        }
        xg3.i iVar = ((ug3.s) ((xg3.t) bv4.n0.c(xg3.t.class))).aa().f423475c;
        xg3.s sVar = iVar.f423454a;
        try {
            sVar.a();
            String str = sVar.f423514a + iVar.a(jVar.f423459e, jVar.f423458d);
            byte[] byteArray = jVar.toByteArray();
            w6.T(str, byteArray, 0, byteArray.length);
            boolean z16 = x8.f182599a;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DraftBoxMgr", e16, "", new Object[0]);
        }
        d5 d5Var = composeUI.F;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        composeUI.F = u7.o(composeUI, composeUI.getString(R.string.hjy), 2000L);
        return true;
    }
}
