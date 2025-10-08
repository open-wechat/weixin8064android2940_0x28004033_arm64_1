package kq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.af0;
import wq4.dc;

/* loaded from: classes10.dex */
public class m implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f293528a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f293529b;

    public m(n nVar, String str) {
        this.f293529b = nVar;
        this.f293528a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        m2.j("MicroMsg.EmojiUploadBackup", "backup callback: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        String str = this.f293528a;
        n nVar = this.f293529b;
        if (i16 == 0 && i17 == 0) {
            nVar.c(str);
            n.d(nVar, (af0) ((dc) fVar.f66523d).f397272e.getFirst());
            nVar.a(0, str);
            bq.v.f17352a.a(true);
            return null;
        }
        if (i17 != -434) {
            nVar.b();
            return null;
        }
        if (nVar.f293522b) {
            j1.u().d().x(y2.USERINFO_EMOJI_SYNC_CAPTURE_EMOJI_BATCH_DOWNLOAD_BOOLEAN, Boolean.TRUE);
        } else {
            j1.u().d().x(y2.USERINFO_EMOJI_SYNC_CUSTOM_EMOJI_BATCH_DOWNLOAD_BOOLEAN, Boolean.TRUE);
        }
        nVar.c(str);
        n.d(nVar, (af0) ((dc) fVar.f66523d).f397272e.getFirst());
        nVar.a(1, str);
        bq.v.f17352a.a(true);
        return null;
    }
}
