package tg2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.BigBannerItemConvertFactory;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class c extends WxRecyclerAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(BigBannerItemConvertFactory itemConvertFactory, ArrayList data) {
        super(itemConvertFactory, data, false);
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
        kotlin.jvm.internal.o.g(data, "data");
    }
}
