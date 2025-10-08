package qb2;

import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import java.util.Map;
import wq4.b70;

/* loaded from: classes3.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z52.h f334263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f334264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b70 f334265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(z52.h hVar, String str, b70 b70Var) {
        super(1);
        this.f334263d = hVar;
        this.f334264e = str;
        this.f334265f = b70Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        yb5.h result = (yb5.h) obj;
        kotlin.jvm.internal.o.g(result, "result");
        boolean z16 = result == yb5.h.f433682e || result == yb5.h.f433683f || result == yb5.h.f433684g || result == yb5.h.f433685h;
        z52.h hVar = this.f334263d;
        if (z16) {
            di5.p pVar = w6.f335082t;
            if (pVar != null) {
                String field_rewardProductId = hVar.field_rewardProductId;
                kotlin.jvm.internal.o.f(field_rewardProductId, "field_rewardProductId");
                pVar.invoke(field_rewardProductId, Boolean.TRUE);
            }
            w6.f335082t = null;
            Map map = w6.f335071i;
            kotlin.jvm.internal.o.f(map, "<get-customGiftResourceMd5Map>(...)");
            map.put(hVar.field_rewardProductId, Boolean.TRUE);
            MagicRewardView magicRewardView = (MagicRewardView) ((oh5.n) w6.f335083u).getValue();
            String string = this.f334265f.getString(7);
            if (string == null) {
                string = "";
            }
            magicRewardView.setGiftName(string);
            w6.f335077o.put(hVar.field_rewardProductId, Float.valueOf(magicRewardView.d() * 1000));
        }
        w6 w6Var = w6.f335063a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", this.f334264e + " fetchCustomGiftMagicRewardResource customGift id:" + hVar.field_rewardProductId + " name:" + hVar.field_name + " success:" + z16 + ", duration:" + w6.f335077o.get(hVar.field_rewardProductId) + '!', null);
        return oh5.f0.f319900a;
    }
}
