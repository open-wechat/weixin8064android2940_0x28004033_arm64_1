package t02;

import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import wh1.w;

/* loaded from: classes6.dex */
public class a extends m4 {

    /* renamed from: v, reason: collision with root package name */
    public String f360089v;

    public a(w wVar) {
        super(wVar);
        this.f360089v = "";
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean C1() {
        return x8.K0(this.f360089v) || w6.k(this.f360089v);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        m2.j("MicroMsg.FilesFloatBall.FavoriteFilePFloatBallHelper", "onReceivedBallInfoRemovedEvent, filePath:%s", this.f360089v);
        q2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        m2.j("MicroMsg.FilesFloatBall.FavoriteFilePFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent, filePath:%s", this.f360089v);
        this.f87783u = false;
        w wVar = this.f87776n;
        if (wVar == null || wVar.getActivity() == null) {
            return;
        }
        wVar.getActivity().finish();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean t1() {
        return true;
    }
}
