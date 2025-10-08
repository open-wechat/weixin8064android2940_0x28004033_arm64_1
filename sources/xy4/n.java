package xy4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class n extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f428435d;

    /* renamed from: e, reason: collision with root package name */
    public final q f428436e;

    /* renamed from: f, reason: collision with root package name */
    public final p f428437f;

    /* renamed from: g, reason: collision with root package name */
    public String f428438g;

    public n(Context context, q resultDetail, p itemClickListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(resultDetail, "resultDetail");
        kotlin.jvm.internal.o.g(itemClickListener, "itemClickListener");
        this.f428435d = context;
        this.f428436e = resultDetail;
        this.f428437f = itemClickListener;
        this.f428438g = "";
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f428436e.getCount();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return this.f428436e.getItem(i16).f440590b;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0119  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r13, int r14) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xy4.n.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bcs, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new h(viewInflate, this.f428435d);
        }
        h3 h3VarC = this.f428436e.c(parent, i16);
        h3VarC.itemView.setOnLongClickListener(new l(this));
        h3VarC.itemView.setOnClickListener(new m(this));
        return h3VarC;
    }
}
