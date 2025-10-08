package du1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;
import wq4.mh6;
import wq4.nh6;

/* loaded from: classes2.dex */
public class z extends n1 implements l0 {

    /* renamed from: d */
    public u0 f216167d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f216168e;

    /* renamed from: f */
    public final List f216169f;

    /* renamed from: g */
    public final int f216170g;

    public z(List list, int i16) {
        this.f216169f = new ArrayList();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mh6();
        lVar.f66575b = new nh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmuploadmypanellist";
        lVar.f66577d = 717;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216168e = lVar.a();
        this.f216169f = list;
        this.f216170g = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216167d = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216168e;
        mh6 mh6Var = (mh6) oVar.f66620a.f66594a;
        int i16 = this.f216170g;
        mh6Var.f404914d = i16;
        List<String> list = this.f216169f;
        if (list != null) {
            for (String str : list) {
                if (!x8.K0(str) && str.equals(String.valueOf(17))) {
                    str = "com.tencent.xin.emoticon.tusiji";
                }
                mh6Var.f404915e.add(str);
            }
            m2.j("MicroMsg.emoji.NetSceneUploadMyPanelList", "opcode is:%d mProductIdList size:%s", Integer.valueOf(i16), Integer.valueOf(list.size()));
        }
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 717;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.emoji.NetSceneUploadMyPanelList", "errType:%d, errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            j1.u().d().x(y2.USERINFO_EMOJI_SYNC_STORE_EMOJI_UPLODD_LONG, Long.valueOf(System.currentTimeMillis()));
            j1.u().d().x(y2.USERINFO_EMOJI_SYNC_STORE_EMOJI_UPLODD_FINISH_BOOLEAN, Boolean.TRUE);
            g0.INSTANCE.idkeyStat(165L, 0L, 1L, false);
        } else {
            j1.u().d().x(y2.USERINFO_EMOJI_SYNC_STORE_EMOJI_UPLODD_LONG, Long.valueOf((System.currentTimeMillis() - 86400000) + 3600000));
            g0.INSTANCE.idkeyStat(165L, 1L, 1L, false);
        }
        this.f216167d.onSceneEnd(i17, i18, str, this);
    }
}
