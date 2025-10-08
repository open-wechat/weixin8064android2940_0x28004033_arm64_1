package qs4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;
import rg0.j1;
import wq4.eg3;
import wq4.fg3;
import yj.m;
import yy0.o1;

/* loaded from: classes9.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f339599d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f339600e;

    public a(int i16) {
        int i17;
        l lVar = new l();
        lVar.f66574a = new eg3();
        lVar.f66575b = new fg3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getupdateinfo";
        lVar.f66577d = 113;
        lVar.f66578e = 35;
        lVar.f66579f = 1000000035;
        o oVarA = lVar.a();
        this.f339599d = oVarA;
        eg3 eg3Var = (eg3) oVarA.f66620a.f66594a;
        eg3Var.f398188d = i16;
        eg3Var.f398189e = a0.f181947b;
        if (10012 == o1.f440467q && (i17 = o1.f440468r) > 0) {
            eg3Var.f398189e = i17;
        }
        if (i16 == 1) {
            g0.INSTANCE.idkeyStat(405L, 3L, 1L, true);
        } else if (i16 == 2) {
            g0.INSTANCE.idkeyStat(405L, 4L, 1L, true);
        } else if (i16 == 3) {
            g0.INSTANCE.idkeyStat(405L, 5L, 1L, true);
        } else if (i16 == 4) {
            g0.INSTANCE.idkeyStat(405L, 6L, 1L, true);
        }
        m2.j("MicroMsg.NetSceneGetUpdateInfo", "summerupdate dkchan NetSceneGetUpdateInfo updateType:%d channel:%d release:%d, stack[%s]", Integer.valueOf(eg3Var.f398188d), Integer.valueOf(eg3Var.f398189e), Integer.valueOf(a0.f181947b), new c4());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f339600e = u0Var;
        return dispatch(sVar, this.f339599d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws ParserConfigurationException, SAXException, IOException {
        m2.j("MicroMsg.NetSceneGetUpdateInfo", "summertoken GetUpdateInfo onGYNetEnd errType[%d], errCode[%d], errMsg[%s]", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            g0.INSTANCE.idkeyStat(405L, 7L, 1L, true);
        } else {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(405L, 8L, 1L, true);
            if (i17 == 4) {
                g0Var.idkeyStat(405L, 9L, 1L, true);
                if (i18 == -16) {
                    g0Var.idkeyStat(405L, 10L, 1L, true);
                } else if (i18 == -17) {
                    g0Var.idkeyStat(405L, 11L, 1L, true);
                } else if (i18 == -18) {
                    g0Var.idkeyStat(405L, 12L, 1L, true);
                }
            }
        }
        this.f339600e.onSceneEnd(i17, i18, str, this);
        String str2 = ((fg3) this.f339599d.f66621b.f66604a).f399054m;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            m2.s("MicroMsg.NetSceneGetUpdateInfo", "summertoken patchXml is null!", null);
            g0.INSTANCE.idkeyStat(405L, 14L, 1L, true);
            return;
        }
        m mVarA = m.a(str2);
        if (mVarA == null) {
            m2.j("MicroMsg.NetSceneGetUpdateInfo", "summertoken patchInfo is null patchXml[%s]", str2);
            return;
        }
        int i19 = mVarA.f437151c;
        m2.j("MicroMsg.NetSceneGetUpdateInfo", "summertoken patchVersionCode[%d]", Integer.valueOf(i19));
        j1.n().f345592b.g(new com.tencent.mm.modelsimple.o1(a3.f181961b, i19));
        g0.INSTANCE.idkeyStat(405L, 13L, 1L, true);
    }
}
