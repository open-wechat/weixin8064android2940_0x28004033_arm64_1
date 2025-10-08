package y62;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.ej1;
import wq4.g21;
import wq4.si1;
import wq4.v61;
import wq4.w61;

/* loaded from: classes.dex */
public final class me extends hb {

    /* renamed from: p */
    public final String f431256p;

    /* renamed from: q */
    public boolean f431257q;

    /* renamed from: r */
    public boolean f431258r;

    /* renamed from: s */
    public boolean f431259s;

    /* renamed from: t */
    public boolean f431260t;

    /* renamed from: u */
    public boolean f431261u;

    /* renamed from: v */
    public Integer f431262v;

    /* renamed from: w */
    public Integer f431263w;

    /* renamed from: x */
    public boolean f431264x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431256p = "Micro.LiveEmojiMsgConfigController";
        this.f431260t = true;
    }

    public final void Y3(Long l16, String str) {
        String str2 = this.f431256p;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "[refreshCanSendEmoji-" + str + "] flag = " + l16, null);
        if (l16 != null) {
            long jLongValue = l16.longValue();
            xb5.h[] hVarArr = xb5.h.f422277d;
            boolean z16 = ah0.v.z(jLongValue, 4);
            if (z16 != this.f431257q) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "canSendEmojiMsg set to " + z16, null);
            }
            this.f431257q = z16;
            xb5.h[] hVarArr2 = xb5.h.f422277d;
            boolean z17 = ah0.v.z(jLongValue, 16);
            if (z17 != this.f431258r) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "canShowEmojiPanel set to " + z17, null);
            }
            this.f431258r = z17;
            xb5.h[] hVarArr3 = xb5.h.f422277d;
            boolean z18 = ah0.v.z(jLongValue, 32);
            if (z18 != this.f431259s) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "anchorEmojiSwitchGrayout set to " + z18, null);
            }
            this.f431259s = z18;
            xb5.h[] hVarArr4 = xb5.h.f422277d;
            boolean z19 = ah0.v.z(jLongValue, 8);
            if (z19 != this.f431260t) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "anchorEmojiSwitchHide set to " + z19, null);
            }
            this.f431260t = z19;
            xb5.h[] hVarArr5 = xb5.h.f422277d;
            boolean z26 = ah0.v.z(jLongValue, 128);
            if (z26 != this.f431261u) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "canShowEmojiRecommend set to " + z26, null);
            }
            this.f431261u = z26;
        }
    }

    @Override // y62.hb, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        ej1 ej1Var;
        super.onLiveMsg(g21Var);
        Y3((g21Var == null || (ej1Var = (ej1) g21Var.getCustom(33)) == null) ? null : Long.valueOf(ej1Var.getLong(5)), "onLiveMsg");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        w61 w61Var;
        si1 si1Var;
        ej1 ej1Var;
        super.onLiveStart(v61Var);
        Y3((v61Var == null || (ej1Var = (ej1) v61Var.getCustom(68)) == null) ? null : Long.valueOf(ej1Var.getLong(5)), "onLiveStart");
        if (v61Var == null || (w61Var = (w61) v61Var.getCustom(85)) == null || (si1Var = (si1) w61Var.getCustom(18)) == null) {
            return;
        }
        this.f431262v = Integer.valueOf((int) (si1Var.getFloat(0) * B3().getResources().getDimensionPixelSize(R.dimen.dv)));
        this.f431263w = Integer.valueOf((int) (si1Var.getFloat(1) * B3().getResources().getDimensionPixelSize(R.dimen.dv)));
        this.f431264x = si1Var.getBoolean(2);
        com.tencent.mm.sdk.platformtools.m2.j(this.f431256p, "isInLine = " + this.f431264x, null);
    }
}
