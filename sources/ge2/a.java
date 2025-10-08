package ge2;

import com.tencent.mm.plugin.finder.live.widget.adapters.CustomGiftItemConvertFactory;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a extends WxRecyclerAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ArrayList dataList) {
        super(new CustomGiftItemConvertFactory(), dataList, false);
        kotlin.jvm.internal.o.g(dataList, "dataList");
    }
}
