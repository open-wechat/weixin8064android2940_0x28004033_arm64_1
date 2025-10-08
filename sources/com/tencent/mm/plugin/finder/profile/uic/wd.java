package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileQQMusicLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class wd extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ de f117445d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd(de deVar) {
        super(1);
        this.f117445d = deVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        sf2.t4 it = (sf2.t4) obj;
        kotlin.jvm.internal.o.g(it, "it");
        de deVar = this.f117445d;
        FinderProfileQQMusicLoader finderProfileQQMusicLoaderB3 = deVar.B3();
        long itemId = it.getItemId();
        Iterator it5 = finderProfileQQMusicLoaderB3.getDataList().iterator();
        int i17 = 0;
        while (true) {
            i16 = -1;
            if (!it5.hasNext()) {
                i17 = -1;
                break;
            }
            if (((sf2.j5) it5.next()).getItemId() == itemId) {
                break;
            }
            i17++;
        }
        if (i17 == -1 && itemId != 0) {
            Iterator it6 = finderProfileQQMusicLoaderB3.getDataList().iterator();
            int i18 = 0;
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                sf2.j5 j5Var = (sf2.j5) it6.next();
                if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getLocalId() == itemId) {
                    i16 = i18;
                    break;
                }
                i18++;
            }
            i17 = i16;
        }
        com.tencent.mm.sdk.platformtools.m2.j(finderProfileQQMusicLoaderB3.getF116508d(), "findMusicIndex id:" + itemId + "  index:" + i17, null);
        FinderProfileQQMusicLoader finderProfileQQMusicLoaderB32 = deVar.B3();
        com.tencent.mm.sdk.platformtools.m2.j(finderProfileQQMusicLoaderB32.getF116508d(), "updateMusic index:" + i17 + " action:33", null);
        if (i17 >= 0) {
            finderProfileQQMusicLoaderB32.getDispatcher().c(i17, 1, new oh5.l(33, 1));
        }
        return oh5.f0.f319900a;
    }
}
