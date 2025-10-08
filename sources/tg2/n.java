package tg2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.RecentWatchItemConvertFactory;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class n extends WxRecyclerAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(RecentWatchItemConvertFactory itemConvertFactory, ArrayList data) {
        super(itemConvertFactory, data, false);
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
        kotlin.jvm.internal.o.g(data, "data");
    }
}
