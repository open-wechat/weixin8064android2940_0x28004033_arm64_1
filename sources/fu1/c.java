package fu1;

import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.emoji.sync.k;
import com.tencent.mm.plugin.emoji.sync.l;
import com.tencent.mm.plugin.emoji.sync.m;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import du1.j;
import rg0.j1;

/* loaded from: classes10.dex */
public class c extends l {

    /* renamed from: d */
    public m f233632d;

    /* renamed from: e */
    public final String f233633e;

    /* renamed from: f */
    public n1 f233634f;

    /* renamed from: g */
    public final EmojiInfo f233635g;

    public c(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.BKGLoader.EmojiUploadTask", "[cpan] can not create task. md5 is null.", null);
        }
        this.f233633e = str;
        ((b0) n0.c(b0.class)).getClass();
        this.f233635g = r4.f().c().X1(str);
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public void a() {
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public void b(m mVar) {
        this.f233632d = mVar;
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        String str = this.f233633e;
        return (x8.K0(str) || x8.K0(cVar.f233633e) || !str.equals(cVar.f233633e)) ? false : true;
    }

    @Override // com.tencent.mm.plugin.emoji.sync.l
    public String getKey() {
        return this.f233633e;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f233632d;
        String str = this.f233633e;
        if (mVar != null) {
            m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[cpan] task is ruing. key:%s", str);
        } else {
            m2.s("MicroMsg.BKGLoader.EmojiUploadTask", "call back is null.", null);
        }
        EmojiInfo emojiInfo = this.f233635g;
        if (emojiInfo == null) {
            ((k) this.f233632d).d(str, 1, false);
        } else {
            this.f233634f = new j(emojiInfo);
            j1.n().f345592b.g(this.f233634f);
        }
    }
}
