package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader;
import wq4.go2;
import wq4.j43;
import wq4.o41;
import wq4.u06;
import wq4.xj6;
import wq4.yq4;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104577d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        super(0);
        this.f104577d = finderAlbumTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        o41 o41Var;
        o41 o41Var2;
        o41 o41Var3;
        int i16 = FinderAlbumTimelineUI.I;
        FinderAlbumTimelineUI finderAlbumTimelineUI = this.f104577d;
        i iVarE7 = finderAlbumTimelineUI.e7();
        int integer = (iVarE7 == null || (o41Var3 = iVarE7.f104382b) == null) ? 11 : o41Var3.getInteger(9);
        i iVarE72 = finderAlbumTimelineUI.e7();
        j43 j43Var = (iVarE72 == null || (o41Var2 = iVarE72.f104382b) == null) ? null : (j43) o41Var2.getCustom(21);
        i iVarE73 = finderAlbumTimelineUI.e7();
        com.tencent.mm.protobuf.g byteString = (iVarE73 == null || (o41Var = iVarE73.f104382b) == null) ? null : o41Var.getByteString(2);
        long jC7 = finderAlbumTimelineUI.c7();
        u06 u06Var = new u06();
        u06Var.set(2, new xj6());
        u06Var.set(1, new wq4.gh());
        u06Var.set(3, new yq4());
        u06Var.set(0, Long.valueOf(jC7));
        u06Var.set(10, 51);
        go2 go2VarF7 = finderAlbumTimelineUI.f7();
        u06Var.set(8, go2VarF7 != null ? go2VarF7.getString(15) : null);
        AppCompatActivity context = finderAlbumTimelineUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        u06Var.set(5, np2.c.e(context));
        u06Var.set(6, Long.valueOf(nt0.kc.c()));
        u06Var.set(13, 11);
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = new FinderFeedRelTimelineLoader(integer, j43Var, byteString, u06Var, FinderAlbumTimelineUI.b7(finderAlbumTimelineUI)) { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderAlbumTimelineUI$feedLoader$2$1
            @Override // com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
            public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
                return new com.tencent.mm.plugin.finder.feed.model.o1(this);
            }
        };
        go2 go2VarF72 = finderAlbumTimelineUI.f7();
        finderFeedRelTimelineLoader.f101554i = go2VarF72 != null ? go2VarF72.getBoolean(10) : true;
        return finderFeedRelTimelineLoader;
    }
}
