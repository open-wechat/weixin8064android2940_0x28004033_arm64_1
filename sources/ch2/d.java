package ch2;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import fg2.i0;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import xh0.y;

/* loaded from: classes9.dex */
public final class d extends i0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context, RecyclerView recyclerView, List feedList, boolean z16, int i16, boolean z17, boolean z18, boolean z19, WxRecyclerAdapter wxRecyclerAdapter, y yVar, int i17, String commentScene, int i18, int i19, i iVar) {
        int i26 = (i19 & 16) != 0 ? 0 : i16;
        boolean z26 = (i19 & 32) != 0 ? false : z17;
        boolean z27 = (i19 & 64) != 0 ? true : z18;
        boolean z28 = (i19 & 128) != 0 ? false : z19;
        WxRecyclerAdapter wxRecyclerAdapter2 = (i19 & 256) != 0 ? null : wxRecyclerAdapter;
        y livePlayerScene = (i19 & 512) != 0 ? y.f423695e : yVar;
        int i27 = (i19 & 1024) != 0 ? 0 : i17;
        int i28 = (i19 & 4096) != 0 ? 2 : i18;
        o.g(context, "context");
        o.g(feedList, "feedList");
        o.g(livePlayerScene, "livePlayerScene");
        o.g(commentScene, "commentScene");
        super(context, recyclerView, feedList, z16, i26, z26, z27, z28, wxRecyclerAdapter2, livePlayerScene, i27, commentScene, i28, false, null, 24576, null);
    }

    @Override // fg2.i0
    public gg2.b n() {
        return new e(this.f229074c, this.f229080i, this.f229084m);
    }
}
