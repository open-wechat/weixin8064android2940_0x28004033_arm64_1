package ha3;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class d implements h3 {
    public d(e eVar) {
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        m2.j("MicroMsg.Music.MusicWechatReportService", "reportMusicInfo callback errType:%d errCode:%d msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        return 0;
    }
}
