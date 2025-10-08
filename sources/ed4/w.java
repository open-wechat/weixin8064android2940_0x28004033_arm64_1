package ed4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.LinkedList;
import wq4.ko6;
import wq4.lq6;
import wq4.mq6;
import wq4.oh5;
import wq4.tz5;
import wq4.wp6;
import wq4.xp6;

/* loaded from: classes13.dex */
public class w extends e0 {
    public w(long j16, long j17, int i16, String str, String str2, double d16, double d17, int i17, int i18, byte[] bArr) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new lq6();
        lVar.f66575b = new mq6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipspeedresult";
        lVar.f66577d = 901;
        lVar.f66578e = 901;
        lVar.f66579f = 1000000901;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f220545d = oVarA;
        lq6 lq6Var = (lq6) oVarA.f66620a.f66594a;
        lq6Var.f404326d = j16;
        lq6Var.f404327e = j17;
        lq6Var.f404328f = i16;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        lq6Var.f404329g = oh5Var;
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = str2;
        oh5Var2.f406578e = true;
        lq6Var.f404330h = oh5Var2;
        lq6Var.f404331i = d16;
        lq6Var.f404332m = d17;
        lq6Var.f404333n = i17;
        lq6Var.f404334o = i18;
        try {
            xp6 xp6Var = (xp6) new xp6().parseFrom(bArr);
            for (int i19 = 0; i19 < xp6Var.f414544d.size(); i19++) {
                tz5 tz5Var = new tz5();
                LinkedList linkedList = xp6Var.f414544d;
                tz5Var.f411183d = ((wp6) linkedList.get(i19)).f413609e;
                tz5Var.f411184e = ((wp6) linkedList.get(i19)).f413610f;
                tz5Var.f411185f = ((wp6) linkedList.get(i19)).f413611g;
                ko6 ko6Var = new ko6();
                tz5Var.f411186g = ko6Var;
                ko6Var.f403319d = ((wp6) linkedList.get(i19)).f413612h;
                tz5Var.f411186g.f403320e = ((wp6) linkedList.get(i19)).f413613i;
                tz5Var.f411186g.f403321f = ((wp6) linkedList.get(i19)).f413623v;
                tz5Var.f411187h = ((wp6) linkedList.get(i19)).f413614m;
                tz5Var.f411188i = ((wp6) linkedList.get(i19)).f413615n;
                tz5Var.f411189m = ((wp6) linkedList.get(i19)).f413616o;
                tz5Var.f411190n = ((wp6) linkedList.get(i19)).f413618q.size();
                for (int i26 = 0; i26 < tz5Var.f411190n; i26++) {
                    tz5Var.f411191o.add((Integer) ((wp6) linkedList.get(i19)).f413618q.get(i26));
                }
                tz5Var.f411192p = ((wp6) linkedList.get(i19)).f413619r;
                for (int i27 = 0; i27 < tz5Var.f411192p; i27++) {
                    tz5Var.f411193q.add((Integer) ((wp6) linkedList.get(i19)).f413620s.get(i27));
                }
                tz5Var.f411194r = ((wp6) linkedList.get(i19)).f413621t;
                for (int i28 = 0; i28 < tz5Var.f411194r; i28++) {
                    tz5Var.f411195s.add((Integer) ((wp6) linkedList.get(i19)).f413622u.get(i28));
                }
                tz5Var.f411196t = ((wp6) linkedList.get(i19)).f413624w;
                lq6Var.f404335p.add(tz5Var);
                nd4.d0.c("MicroMsg.NetSceneVoipSpeedResult", "VoipContext NetSceneVoipSpeedResult testid:" + j16 + " roomkey=" + j17 + " ipstr=" + tz5Var.f411186g.f403321f + " client ipstr=" + tz5Var.f411196t);
            }
        } catch (IOException e16) {
            m2.n("MicroMsg.NetSceneVoipSpeedResult", e16, "", new Object[0]);
        }
    }

    @Override // ed4.e0
    public u0 M() {
        return new v(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 901;
    }
}
