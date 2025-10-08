package fu1;

import bv4.n0;
import com.tencent.mm.autogen.events.EmojiSyncTaskEvent;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.plugin.emoji.sync.l;
import com.tencent.mm.plugin.emoji.sync.m;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.r4;
import dl.q4;
import du1.q;
import java.io.IOException;
import rg0.j1;
import uu4.s;
import wq4.r53;
import xv.z;

/* loaded from: classes10.dex */
public class a extends l {

    /* renamed from: d */
    public m f233626d;

    /* renamed from: e */
    public final String f233627e;

    /* renamed from: f */
    public final boolean f233628f;

    /* renamed from: g */
    public du1.l f233629g;

    public a(String str) {
        this.f233628f = false;
        if (x8.K0(str)) {
            m2.e("MicroMsg.BKGLoader.EmojiStoreEmojiSyncTask", "[cpan]", null);
        }
        this.f233627e = str;
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public void a() {
        du1.l lVar = this.f233629g;
        if (lVar == null || x8.K0(lVar.f216108r)) {
            m2.j("MicroMsg.BKGLoader.EmojiStoreEmojiSyncTask", "failed cancel exchange emotion pack.", null);
            return;
        }
        ((wv.l) ((z) n0.c(z.class))).ga(this.f233629g.f216108r);
        m2.j("MicroMsg.BKGLoader.EmojiStoreEmojiSyncTask", "success cancel exchange emotion pack clientid:%s", this.f233629g.f216108r);
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public void b(m mVar) {
        this.f233626d = mVar;
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f233627e;
        return (x8.K0(str) || x8.K0(aVar.getKey()) || !str.equals(aVar.getKey())) ? false : true;
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public String getKey() {
        String str = this.f233627e;
        return str == null ? "" : str;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr;
        if (this.f233626d != null) {
            m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[cpan] task is ruing. key:%s", getKey());
        } else {
            m2.s("MicroMsg.BKGLoader.EmojiStoreEmojiSyncTask", "call back is null", null);
        }
        ((b0) n0.c(b0.class)).getClass();
        EmojiGroupInfo emojiGroupInfoR1 = r4.f().b().r1(getKey(), true);
        if (!this.f233628f && emojiGroupInfoR1 != null && emojiGroupInfoR1.field_sync == 2 && emojiGroupInfoR1.field_status == 7) {
            EmojiSyncTaskEvent emojiSyncTaskEvent = new EmojiSyncTaskEvent();
            String key = getKey();
            q4 q4Var = emojiSyncTaskEvent.f51450g;
            q4Var.f213899b = key;
            q4Var.f213898a = 2;
            q4Var.f213900c = true;
            emojiSyncTaskEvent.e();
            return;
        }
        String str = this.f233627e;
        this.f233629g = new du1.l(str);
        j1.n().f345592b.g(this.f233629g);
        r53 r53Var = new r53();
        ((b0) n0.c(b0.class)).getClass();
        s sVarX0 = r4.f().d().x0(str);
        if (sVarX0 != null && (bArr = sVarX0.field_content) != null) {
            try {
                r53Var.parseFrom(bArr);
            } catch (IOException e16) {
                m2.e("MicroMsg.BKGLoader.EmojiStoreEmojiSyncTask", "exception:%s", c4.c(e16));
            }
        }
        if (r53Var.f408766d == null) {
            j1.n().f345592b.g(new q(str, 15, -1));
        }
    }

    public a(String str, boolean z16) {
        this.f233628f = false;
        if (x8.K0(str)) {
            m2.e("MicroMsg.BKGLoader.EmojiStoreEmojiSyncTask", "[cpan]", null);
        }
        this.f233627e = str;
        this.f233628f = z16;
    }
}
