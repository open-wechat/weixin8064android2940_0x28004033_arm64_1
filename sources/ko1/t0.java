package ko1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;

/* loaded from: classes10.dex */
public final class t0 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f292457d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(CleanCacheNewUI cleanCacheNewUI, View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        View viewFindViewById = root.findViewById(R.id.o3b);
        kotlin.jvm.internal.o.d(viewFindViewById);
        this.f292457d = (TextView) viewFindViewById;
    }
}
