package dp0;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class f extends ro0.b {

    /* renamed from: h */
    public g f215262h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(p onItemClickListener) {
        super(null, onItemClickListener, 0L, 5, null);
        o.g(onItemClickListener, "onItemClickListener");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dfu, parent, false);
        o.f(viewInflate, "inflate(...)");
        g gVar = this.f215262h;
        if (gVar != null) {
            return new e(this, viewInflate, gVar);
        }
        o.o("getCoverThumbnailCallback");
        throw null;
    }
}
