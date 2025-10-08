package sf2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.wcdb.core.Database;

/* loaded from: classes2.dex */
public class z0 extends y0 {
    public final FinderItem E;
    public boolean F;
    public boolean G;
    public boolean H;

    public z0(FinderItem feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        ld0 ld0Var = new ld0();
        ld0Var.D0().setDisplayid(Database.DictDefaultMatchValue);
        super(ld0Var);
        this.E = feed;
        this.F = true;
    }

    @Override // sf2.y0, com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // sf2.y0, c75.c
    public long getItemId() {
        return this.E.field_id;
    }

    @Override // sf2.y0, c75.c
    public int h() {
        return 3;
    }

    @Override // sf2.y0
    public String i() {
        FinderObjectDesc objectDesc = this.E.getFeedObject().getObjectDesc();
        if (objectDesc != null) {
            return objectDesc.getDescription();
        }
        return null;
    }
}
