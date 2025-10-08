package tp0;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import di5.p;
import ij0.f;
import ij0.i;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class c extends ro0.b {

    /* renamed from: h */
    public final boolean f366454h;

    /* renamed from: i */
    public final i f366455i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z16, p onItemClickListener) {
        super(null, onItemClickListener, 0L, 5, null);
        o.g(onItemClickListener, "onItemClickListener");
        this.f366454h = z16;
        f fVar = new f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f366455i = fVar.a();
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dg6, parent, false);
        o.d(viewInflate);
        return new b(this, viewInflate);
    }
}
