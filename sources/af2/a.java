package af2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import kotlin.jvm.internal.o;
import sf2.r1;

/* loaded from: classes2.dex */
public final class a extends r1 {

    /* renamed from: i */
    public String f2892i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FinderItem feedObject) {
        super(feedObject);
        o.g(feedObject, "feedObject");
        this.f2892i = "";
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return 4;
    }
}
