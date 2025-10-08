package i62;

import android.content.Intent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveCreateVisitorModeUI;
import com.tencent.mm.plugin.finder.feed.ui.v8;
import com.tencent.mm.plugin.finder.feed.ui.w8;
import com.tencent.mm.plugin.finder.feed.ui.x8;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.k91;
import wq4.kd;
import wq4.o12;
import wq4.oh5;
import wq4.p12;
import wq4.rq0;

/* loaded from: classes6.dex */
public final class f0 extends qp2.j {

    /* renamed from: t */
    public final String f267315t;

    /* renamed from: u */
    public final e0 f267316u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(String nickname, String url, int i16, long j16, e0 e0Var) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(nickname, "nickname");
        kotlin.jvm.internal.o.g(url, "url");
        this.f267315t = "Finder.CgiFinderLiveSetSockPuppetAttr";
        this.f267316u = e0Var;
        o12 o12Var = new o12();
        o12Var.set(2, nickname);
        o12Var.set(3, url);
        o12Var.set(1, i4.f235504a.a(6816));
        o12Var.set(4, Integer.valueOf(i16));
        o12Var.set(5, Long.valueOf(j16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = o12Var;
        p12 p12Var = new p12();
        p12Var.set(0, new kd());
        kd kdVar = (kd) p12Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = p12Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivesetsockpuppetattr";
        lVar.f66577d = 6816;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("init nickname:");
        sb6.append(o12Var.getString(2));
        sb6.append(",url:");
        sb6.append(o12Var.getString(3));
        sb6.append(",live_identity:");
        rq0 rq0Var = (rq0) o12Var.getCustom(1);
        sb6.append(rq0Var != null ? Integer.valueOf(rq0Var.getInteger(6)) : null);
        sb6.append(",scene:");
        sb6.append(o12Var.getInteger(4));
        sb6.append(", show_ts:");
        sb6.append(o12Var.getLong(5));
        m2.j("Finder.CgiFinderLiveSetSockPuppetAttr", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        String string;
        String string2;
        String string3;
        p12 resp = (p12) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267315t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        e0 e0Var = this.f267316u;
        if (i16 != 0 || i17 != 0) {
            if (e0Var != null) {
                ah0.v.V(new v8(((x8) e0Var).f104881a, i17, str));
                return;
            }
            return;
        }
        if (e0Var != null) {
            FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI = ((x8) e0Var).f104881a;
            m2.j(finderLiveCreateVisitorModeUI.f103558s, "save alias nickName:" + finderLiveCreateVisitorModeUI.I + ",avatar:" + finderLiveCreateVisitorModeUI.G, null);
            StringBuilder sb6 = new StringBuilder("save alias_info?.head_img_url:");
            k91 k91Var = (k91) resp.getCustom(1);
            sb6.append(k91Var != null ? k91Var.getString(1) : null);
            m2.j(finderLiveCreateVisitorModeUI.f103558s, sb6.toString(), null);
            Intent intent = new Intent();
            k91 k91Var2 = (k91) resp.getCustom(1);
            if (k91Var2 == null || (string = k91Var2.getString(0)) == null) {
                string = finderLiveCreateVisitorModeUI.I;
            }
            intent.putExtra("KEY_ALIAS_VISITOR_NICKNAME", string);
            k91 k91Var3 = (k91) resp.getCustom(1);
            if (k91Var3 == null || (string2 = k91Var3.getString(1)) == null) {
                string2 = finderLiveCreateVisitorModeUI.G;
            }
            intent.putExtra("KEY_ALIAS_VISITOR_AVATAR", string2);
            k91 k91Var4 = (k91) resp.getCustom(1);
            if (k91Var4 == null || (string3 = k91Var4.getString(3)) == null) {
                string3 = finderLiveCreateVisitorModeUI.G;
            }
            intent.putExtra("KEY_ALIAS_VISITOR_USERNAME", string3);
            finderLiveCreateVisitorModeUI.setResult(-1, intent);
            ah0.v.V(new w8(finderLiveCreateVisitorModeUI));
            finderLiveCreateVisitorModeUI.finish();
        }
    }
}
