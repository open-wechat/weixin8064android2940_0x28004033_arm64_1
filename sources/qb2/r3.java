package qb2;

import com.tencent.mm.plugin.finder.live.plugin.sn;
import com.tencent.mm.plugin.finder.live.plugin.tn;

/* loaded from: classes3.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ tn f334854d;

    /* renamed from: e */
    public final /* synthetic */ String f334855e;

    /* renamed from: f */
    public final /* synthetic */ int f334856f;

    /* renamed from: g */
    public final /* synthetic */ String f334857g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(tn tnVar, String str, int i16, String str2) {
        super(0);
        this.f334854d = tnVar;
        this.f334855e = str;
        this.f334856f = i16;
        this.f334857g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "[WeCoin] doPostGift consumeGift onCancel errorType", null);
        tn tnVar = this.f334854d;
        if (tnVar != null) {
            tn.b(tnVar, false, -3, sn.f108304f, this.f334855e, null, this.f334856f, this.f334857g, null, null, 400, null);
        }
        return oh5.f0.f319900a;
    }
}
