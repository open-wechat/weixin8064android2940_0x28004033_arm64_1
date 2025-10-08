package fu1;

import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.plugin.emoji.sync.k;
import com.tencent.mm.plugin.emoji.sync.l;
import com.tencent.mm.plugin.emoji.sync.m;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.r4;

/* loaded from: classes10.dex */
public class b extends l {

    /* renamed from: d */
    public m f233630d;

    /* renamed from: e */
    public final String f233631e;

    public b(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.BKGLoader.EmojiStoreTukaziSyncTask", "[cpan] empty productid", null);
        }
        this.f233631e = str;
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public void a() {
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public void b(m mVar) {
        this.f233630d = mVar;
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f233631e;
        return (x8.K0(str) || x8.K0(bVar.getKey()) || !str.equals(bVar.getKey())) ? false : true;
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public String getKey() {
        String str = this.f233631e;
        return str == null ? "" : str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f233630d != null) {
            m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[cpan] task is ruing. key:%s", getKey());
        } else {
            m2.s("MicroMsg.BKGLoader.EmojiStoreTukaziSyncTask", "call back is null", null);
        }
        ((b0) n0.c(b0.class)).getClass();
        EmojiGroupInfo emojiGroupInfoR1 = r4.f().b().r1("17", false);
        emojiGroupInfoR1.field_flag = 0;
        ((b0) n0.c(b0.class)).getClass();
        r4.f().b().replace(emojiGroupInfoR1);
        m mVar = this.f233630d;
        if (mVar != null) {
            ((k) mVar).d(getKey(), 2, true);
        }
    }
}
