package cl1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import tw4.g4;
import tw4.t4;

/* loaded from: classes6.dex */
public final class c extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public g4 f24616d;

    /* renamed from: e, reason: collision with root package name */
    public t4 f24617e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f24618f;

    public c(m mVar) {
        this.f24618f = mVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        g4 g4Var = this.f24616d;
        if (g4Var != null) {
            return g4Var.size();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r19, int r20) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cl1.c.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f24618f.f24632a).inflate(R.layout.dyd, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new e(viewInflate);
    }
}
