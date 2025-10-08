package wt1;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d4;

/* loaded from: classes10.dex */
public class g extends com.tencent.mm.sdk.event.n {
    public g() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        d4 d4VarFa = ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).fa();
        d4VarFa.getClass();
        String lowerCase = com.tencent.mm.sdk.platformtools.k2.d().toLowerCase();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiDescNewMgr", "[cpan] language change Current Language:%s LastLanguage:%s", lowerCase, d4VarFa.f183318b);
        if (!d4VarFa.f183317a || (!x8.K0(d4VarFa.f183318b) && !d4VarFa.f183318b.equalsIgnoreCase(lowerCase))) {
            d4VarFa.g();
        }
        bq.t.g().o(true);
        return false;
    }
}
