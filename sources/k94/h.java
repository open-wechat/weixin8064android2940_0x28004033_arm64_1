package k94;

import android.os.Build;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.Iterator;
import java.util.LinkedList;
import mh4.l2;
import wq4.ja6;
import wq4.ma6;
import wq4.nx6;
import wq4.ox6;
import wq4.t20;

/* loaded from: classes9.dex */
public class h extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f287858d;

    /* renamed from: e, reason: collision with root package name */
    public final o f287859e;

    /* renamed from: f, reason: collision with root package name */
    public final ma6 f287860f;

    public h(ja6 ja6Var, int i16, int i17, ma6 ma6Var, long j16) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryRelevantVideo", "Create NetSceneTopStoryVideo %s %s %s", ja6Var.f402230r, ja6Var.f402225m, Long.valueOf(j16));
        this.f287860f = ma6Var;
        l lVar = new l();
        lVar.f66577d = 1943;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/mmwebrecommend";
        lVar.f66574a = new nx6();
        lVar.f66575b = new ox6();
        o oVarA = lVar.a();
        this.f287859e = oVarA;
        nx6 nx6Var = (nx6) oVarA.f66620a.f66594a;
        nx6Var.f406109d = ja6Var.f402231s;
        nx6Var.f406110e = o1.a(1);
        nx6Var.f406112g = ja6Var.f402226n;
        nx6Var.f406113h = l2.i();
        nx6Var.f406114i = ja6Var.f402224i;
        nx6Var.f406115m = ja6Var.f402225m;
        LinkedList linkedList = nx6Var.f406118p;
        linkedList.addAll(ja6Var.f402229q);
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            t20 t20Var = (t20) it.next();
            if (t20Var.f410410d.equals("relevant_vid")) {
                t20Var.f410412f = ma6Var.f404806h;
                break;
            }
        }
        t20 t20Var2 = new t20();
        t20Var2.f410410d = "relevant_vid";
        t20Var2.f410412f = ma6Var.f404806h;
        linkedList.add(t20Var2);
        nx6Var.f406121s = (int) ja6Var.f402223h;
        nx6Var.f406125w = i16;
        nx6Var.f406126x = i17;
        t20 t20Var3 = new t20();
        t20Var3.f410410d = "client_system_version";
        t20Var3.f410411e = Build.VERSION.SDK_INT;
        linkedList.add(t20Var3);
        t20 t20Var4 = new t20();
        t20Var4.f410410d = DownloadInfo.NETTYPE;
        t20Var4.f410412f = o1.b();
        linkedList.add(t20Var4);
        t20 t20Var5 = new t20();
        t20Var5.f410410d = "client_request_time";
        t20Var5.f410412f = String.valueOf(System.currentTimeMillis());
        linkedList.add(t20Var5);
        t20 t20Var6 = new t20();
        t20Var6.f410410d = "relevant_play_time";
        t20Var6.f410412f = String.valueOf(j16);
        t20Var6.f410411e = j16;
        linkedList.add(t20Var6);
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            t20 t20Var7 = (t20) it5.next();
            m2.j("MicroMsg.TopStory.NetSceneTopStoryRelevantVideo", "key: %s unit_value %s text_value %s", t20Var7.f410410d, Long.valueOf(t20Var7.f410411e), t20Var7.f410412f);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f287858d = u0Var;
        return dispatch(sVar, this.f287859e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1943;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryRelevantVideo", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f287858d.onSceneEnd(i17, i18, str, this);
    }
}
