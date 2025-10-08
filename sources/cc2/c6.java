package cc2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c6 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public tw4.g4 f22136d;

    /* renamed from: e, reason: collision with root package name */
    public tw4.t4 f22137e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i6 f22138f;

    public c6(i6 i6Var) {
        this.f22138f = i6Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        tw4.g4 g4Var = this.f22136d;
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
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r23, int r24) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.c6.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f22138f.f22319a).inflate(R.layout.aor, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new d6(viewInflate);
    }
}
