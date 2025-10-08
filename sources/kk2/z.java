package kk2;

import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;

/* loaded from: classes3.dex */
public final class z {

    /* renamed from: a */
    public MagicRewardView f290897a;

    /* renamed from: b */
    public MagicRewardView f290898b;

    /* JADX WARN: Removed duplicated region for block: B:147:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.reward.view.MagicRewardView a(java.lang.String r18, mk2.c r19, android.view.ViewGroup r20, int r21, android.view.ViewGroup.LayoutParams r22) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kk2.z.a(java.lang.String, mk2.c, android.view.ViewGroup, int, android.view.ViewGroup$LayoutParams):com.tencent.mm.plugin.finder.reward.view.MagicRewardView");
    }

    public final void b(String source, mk2.c type) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            m2.j("MagicRewardViewManager", source + " dettachView PLAYER,playMagicRewardView:" + this.f290897a, null);
            MagicRewardView magicRewardView = this.f290897a;
            if (magicRewardView != null) {
                k4.f304092a.Q2(magicRewardView);
                return;
            }
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        m2.j("MagicRewardViewManager", source + " dettachView EDITOR,editMagicRewardView:" + this.f290898b, null);
        MagicRewardView magicRewardView2 = this.f290898b;
        if (magicRewardView2 != null) {
            k4.f304092a.Q2(magicRewardView2);
        }
    }
}
