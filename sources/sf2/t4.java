package sf2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import wq4.bb2;
import wq4.fb2;

/* loaded from: classes2.dex */
public class t4 extends BaseFinderFeed {

    /* renamed from: d, reason: collision with root package name */
    public final FinderItem f355606d;

    /* renamed from: e, reason: collision with root package name */
    public final bb2 f355607e;

    /* renamed from: f, reason: collision with root package name */
    public final fb2 f355608f;

    /* renamed from: g, reason: collision with root package name */
    public int f355609g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f355610h;

    /* renamed from: i, reason: collision with root package name */
    public gl.j3 f355611i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(FinderItem qqMusicItem) {
        super(qqMusicItem);
        kotlin.jvm.internal.o.g(qqMusicItem, "qqMusicItem");
        this.f355606d = qqMusicItem;
        FinderObjectDesc objectDesc = qqMusicItem.getFinderObject().getObjectDesc();
        this.f355607e = objectDesc != null ? objectDesc.getMusicInfo() : null;
        this.f355608f = qqMusicItem.getFinderObject().getMusic_realtime_info();
    }

    public final String K1() {
        bb2 musicInfo;
        FinderObjectDesc objectDesc = this.f355606d.getFeedObject().getObjectDesc();
        String string = (objectDesc == null || (musicInfo = objectDesc.getMusicInfo()) == null) ? null : musicInfo.getString(0);
        return string == null ? "" : string;
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        t4 t4Var = obj instanceof t4 ? (t4) obj : null;
        if (t4Var != null) {
            FinderItem finderItem = t4Var.f355606d;
            long id6 = finderItem.getFeedObject().getId();
            FinderItem finderItem2 = this.f355606d;
            if (id6 != 0 && finderItem2.getFeedObject().getId() != 0 && finderItem.getFeedObject().getId() == finderItem2.getFeedObject().getId()) {
                return 0;
            }
            if (finderItem2.getCreateTime() > finderItem.getCreateTime()) {
                return 1;
            }
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public long getItemId() {
        return this.f355606d.getId();
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return t4.class.getName().hashCode();
    }
}
