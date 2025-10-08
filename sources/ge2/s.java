package ge2;

import c75.r;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import ge2.q;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s extends WxRecyclerAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ArrayList dataList) {
        super(new c75.s() { // from class: com.tencent.mm.plugin.finder.live.widget.adapters.LiveMemberOptionAdapter$1
            @Override // c75.s
            public r getItemConvert(int type) {
                return new q();
            }
        }, dataList, false);
        kotlin.jvm.internal.o.g(dataList, "dataList");
    }
}
