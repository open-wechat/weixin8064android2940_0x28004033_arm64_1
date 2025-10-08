package r34;

import com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.LinkedList;
import wq4.z66;
import wq4.zp6;

/* loaded from: classes4.dex */
public class u extends f8 {

    /* renamed from: h */
    public final /* synthetic */ String[] f341813h;

    /* renamed from: i */
    public final /* synthetic */ int[] f341814i;

    /* renamed from: j */
    public final /* synthetic */ ILiveConEngineCallback_AIDL f341815j;

    /* renamed from: k */
    public final /* synthetic */ int f341816k;

    /* renamed from: l */
    public final /* synthetic */ int f341817l;

    /* renamed from: m */
    public final /* synthetic */ int f341818m;

    /* renamed from: n */
    public final /* synthetic */ long f341819n;

    /* renamed from: o */
    public final /* synthetic */ int f341820o;

    /* renamed from: p */
    public final /* synthetic */ y f341821p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar, long j16, Integer num, String[] strArr, int[] iArr, ILiveConEngineCallback_AIDL iLiveConEngineCallback_AIDL, int i16, int i17, int i18, long j17, int i19) {
        super(j16, num);
        this.f341821p = yVar;
        this.f341813h = strArr;
        this.f341814i = iArr;
        this.f341815j = iLiveConEngineCallback_AIDL;
        this.f341816k = i16;
        this.f341817l = i17;
        this.f341818m = i18;
        this.f341819n = j17;
        this.f341820o = i19;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        String[] strArr = this.f341813h;
        try {
            zp6 zp6Var = new zp6();
            LinkedList linkedList = zp6Var.f416313d;
            m2.j("MicroMsg.TalkRoomEngineProxy", "Open Engine svr cnt %d", Integer.valueOf(strArr.length));
            for (int i16 = 0; i16 < strArr.length; i16++) {
                z66 z66Var = new z66();
                String str = strArr[i16];
                z66Var.f415775d = str;
                if (str == null) {
                    m2.j("MicroMsg.TalkRoomEngineProxy", "Open Engine ip_str null skip", null);
                } else {
                    z66Var.f415776e = this.f341814i[i16];
                    linkedList.add(z66Var);
                    m2.j("MicroMsg.TalkRoomEngineProxy", "Open Engine svr:[%s][%d] ", z66Var.f415775d, Integer.valueOf(z66Var.f415776e));
                }
            }
            m2.j("MicroMsg.TalkRoomEngineProxy", "Open Engine valid svr cnt %d", Integer.valueOf(linkedList.size()));
            return Integer.valueOf(this.f341821p.f341828e.Open(this.f341815j, this.f341816k, this.f341817l, this.f341818m, this.f341819n, this.f341820o, zp6Var.toByteArray(), zp6Var.toByteArray().length));
        } catch (IOException e16) {
            m2.n("MicroMsg.TalkRoomEngineProxy", e16, "engine.Open exception", new Object[0]);
            return -1;
        }
    }
}
