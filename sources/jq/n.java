package jq;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import wq4.r53;

/* loaded from: classes4.dex */
public final class n implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ EmojiGroupInfo f281967a;

    public n(EmojiGroupInfo emojiGroupInfo) {
        this.f281967a = emojiGroupInfo;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        m2.j("MicroMsg.EmojiPackSyncManager", "CgiGetEmotionDetail end: " + i16 + ", " + i17, null);
        r53 r53Var = (r53) fVar.f66523d;
        if (i16 == 0 && i17 == 0) {
            ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).da().d().G0(this.f281967a.field_productID, r53Var, k2.f(a3.f181960a));
        }
        return oh5.f0.f319900a;
    }
}
