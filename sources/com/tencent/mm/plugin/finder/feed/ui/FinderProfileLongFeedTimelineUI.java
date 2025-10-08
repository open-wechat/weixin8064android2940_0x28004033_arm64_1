package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.gp;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileLiveUserPageTimeLineLoader;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderProfileLongFeedTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderProfileTimeLineUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileLongFeedTimelineUI extends FinderProfileTimeLineUI {
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI, com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 203;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI
    public gp T6(MMActivity context, String username, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        return new wg(context, username, z16, j16, this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI
    public void W6() {
        ArrayList arrayList;
        gp gpVar = this.f103729r;
        if (gpVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        FinderProfileFeedLoader finderProfileFeedLoaderN = gpVar.n();
        FinderProfileLiveUserPageTimeLineLoader finderProfileLiveUserPageTimeLineLoader = finderProfileFeedLoaderN instanceof FinderProfileLiveUserPageTimeLineLoader ? (FinderProfileLiveUserPageTimeLineLoader) finderProfileFeedLoaderN : null;
        if (finderProfileLiveUserPageTimeLineLoader == null || (arrayList = finderProfileLiveUserPageTimeLineLoader.f101717g) == null) {
            return;
        }
        Intent intent = getIntent();
        gp gpVar2 = this.f103729r;
        if (gpVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        j42.z.b(intent, 0, arrayList, gpVar2.n().getLastBuffer(), null);
        setResult(-1, getIntent());
    }
}
