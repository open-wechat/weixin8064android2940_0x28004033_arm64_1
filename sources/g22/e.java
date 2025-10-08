package g22;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import androidx.recyclerview.widget.v2;
import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.ui.MMActivity;
import di5.l;
import g22.f;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class e extends jd0 {
    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public s b(l lVar) {
        return new s() { // from class: com.tencent.mm.plugin.finder.activity.music.convert.FinderMusicMvGridConfig$getItemConvertFactory$1
            @Override // c75.s
            public r getItemConvert(int type) {
                return (type == 2 || type == 4 || type == 9 || type == 3001 || type == 3002) ? new f() : new l2();
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public m2 c() {
        return new d();
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        o.g(context, "context");
        return new GridLayoutManager(context, 2);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public v2 e(MMActivity context) {
        o.g(context, "context");
        return null;
    }
}
