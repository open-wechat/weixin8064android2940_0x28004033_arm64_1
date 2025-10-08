package ux;

import com.tencent.mm.storage.l7;

/* loaded from: classes7.dex */
public final class a implements l7 {
    @Override // com.tencent.mm.storage.l7
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (i16 == 5 && (obj instanceof String)) {
            if (((CharSequence) obj).length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftConversationObserver", "onNotifyChange, obj is null", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftConversationObserver", "onNotifyChange, delete, obj:" + obj, null);
            ((o0) ((ox.r1) bv4.n0.c(ox.r1.class))).ma((String) obj);
        }
    }
}
