package fw4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public final class d extends f {
    /* JADX WARN: Illegal instructions before constructor call */
    public d(List dataList, int i16, List list, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 9 : i16;
        list = (i17 & 4) != 0 ? null : list;
        kotlin.jvm.internal.o.g(dataList, "dataList");
        super(dataList, i16, list);
    }

    @Override // fw4.f, androidx.recyclerview.widget.c2
    /* renamed from: v */
    public i onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44040c6, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new i(viewInflate);
    }
}
