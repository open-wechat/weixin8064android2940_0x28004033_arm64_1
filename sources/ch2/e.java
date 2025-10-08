package ch2;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.jvm.internal.o;
import sf2.f1;

/* loaded from: classes9.dex */
public final class e extends gg2.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(List feedList, WxRecyclerAdapter wxRecyclerAdapter, int i16) {
        super(feedList, wxRecyclerAdapter, i16);
        o.g(feedList, "feedList");
    }

    @Override // gg2.b
    public boolean f(StaggeredGridLayoutManager layoutManager, int i16) {
        o.g(layoutManager, "layoutManager");
        int i17 = i16 % 2;
        return i17 == 0 ? !(e(i16 + 1) instanceof f1) : i17 == 1 ? !(e(i16 - 1) instanceof f1) : super.f(layoutManager, i16);
    }
}
