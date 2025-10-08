package tg2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.LiveTabJumpersItemConvertFactory;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g extends WxRecyclerAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(LiveTabJumpersItemConvertFactory itemConvertFactory, ArrayList data) {
        super(itemConvertFactory, data, false);
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
        kotlin.jvm.internal.o.g(data, "data");
    }
}
