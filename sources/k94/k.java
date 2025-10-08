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
import wq4.nx6;
import wq4.ox6;
import wq4.t20;

/* loaded from: classes9.dex */
public class k extends n1 implements l0 {

    /* renamed from: d */
    public u0 f287871d;

    /* renamed from: e */
    public final o f287872e;

    /* renamed from: f */
    public final ja6 f287873f;

    public k(ja6 ja6Var) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryVideo", "Create NetSceneTopStory Video contextId:%s searchId:%s", ja6Var.f402230r, ja6Var.f402225m);
        this.f287873f = ja6Var;
        l lVar = new l();
        lVar.f66577d = 1943;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/mmwebrecommend";
        lVar.f66574a = new nx6();
        lVar.f66575b = new ox6();
        o oVarA = lVar.a();
        this.f287872e = oVarA;
        nx6 nx6Var = (nx6) oVarA.f66620a.f66594a;
        nx6Var.f406109d = ja6Var.f402231s;
        nx6Var.f406110e = o1.a(1);
        nx6Var.f406112g = ja6Var.f402226n;
        nx6Var.f406113h = l2.i();
        nx6Var.f406114i = ja6Var.f402224i;
        nx6Var.f406115m = ja6Var.f402225m;
        LinkedList linkedList = nx6Var.f406118p;
        linkedList.addAll(ja6Var.f402229q);
        nx6Var.f406121s = (int) ja6Var.f402223h;
        t20 t20Var = new t20();
        t20Var.f410410d = "client_system_version";
        t20Var.f410411e = Build.VERSION.SDK_INT;
        linkedList.add(t20Var);
        t20 t20Var2 = new t20();
        t20Var2.f410410d = DownloadInfo.NETTYPE;
        t20Var2.f410412f = o1.b();
        linkedList.add(t20Var2);
        t20 t20Var3 = new t20();
        t20Var3.f410410d = "client_request_time";
        t20Var3.f410412f = String.valueOf(System.currentTimeMillis());
        linkedList.add(t20Var3);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            t20 t20Var4 = (t20) it.next();
            m2.j("MicroMsg.TopStory.NetSceneTopStoryVideo", "key: %s unit_value %s text_value %s", t20Var4.f410410d, Long.valueOf(t20Var4.f410411e), t20Var4.f410412f);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f287871d = u0Var;
        return dispatch(sVar, this.f287872e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1943;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryVideo", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f287871d.onSceneEnd(i17, i18, str, this);
    }
}
