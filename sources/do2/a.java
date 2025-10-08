package do2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import gq.a1;
import gq.r0;
import gq.y;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a extends y {
    public a() {
        super(null, 1, null);
    }

    @Override // gq.y, androidx.recyclerview.widget.c2
    /* renamed from: y */
    public r0 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i16 == 1) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.agh, parent, false);
            o.d(viewInflate);
            return new a1(viewInflate, this.f255293f);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.agh, parent, false);
        o.d(viewInflate2);
        return new a1(viewInflate2, this.f255293f);
    }
}
