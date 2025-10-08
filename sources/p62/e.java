package p62;

import com.tencent.mm.plugin.finder.live.plugin.sn;
import com.tencent.mm.plugin.finder.live.plugin.tn;

/* loaded from: classes3.dex */
public final class e implements tn {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f324703a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f324704b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f324705c;

    public e(l lVar, di5.a aVar, di5.l lVar2) {
        this.f324703a = lVar;
        this.f324704b = aVar;
        this.f324705c = lVar2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.tn
    public void a(boolean z16, int i16, sn errType, String str, Long l16, int i17, String str2, String str3, rb2.v1 v1Var) {
        kotlin.jvm.internal.o.g(errType, "errType");
        String str4 = " sendGiftCallback success:" + z16 + "  errCode:" + i16 + "  errType:" + errType + "  rewardGiftId:" + str + "  balance:" + l16 + "  cnt:" + i17 + "  comboId:" + str2 + "  errMsg:" + str3;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubblePresenter", "#onVisitorClick" + str4, null);
        if (z16) {
            aj0.c.e(this.f324703a.f324901g, aj0.b.D4, null, 2, null);
        } else {
            this.f324704b.invoke();
            this.f324705c.invoke(str4);
        }
    }
}
