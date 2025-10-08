package com.tencent.mm.ui.matrix;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import rd5.t0;
import t15.l;
import t15.p;
import t15.q;
import u15.i;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/ui/matrix/MatrixMemoryHookResultUI;", "Lcom/tencent/mm/ui/matrix/MatrixBaseLeakResultUI;", "<init>", "()V", "t15/l", "t15/o", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MatrixMemoryHookResultUI extends MatrixBaseLeakResultUI {

    /* renamed from: h */
    public final g f195969h = h.a(new p(this));

    public int getLayoutId() {
        return R.layout.bx8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("Native Leak");
        Object value = ((n) this.f195969h).getValue();
        o.f(value, "getValue(...)");
        ((RecyclerView) value).setLayoutManager(new LinearLayoutManager(getContext()));
        Object value2 = ((n) this.f195969h).getValue();
        o.f(value2, "getValue(...)");
        i.f368973d.getClass();
        ((RecyclerView) value2).setAdapter(new l(i.f368974e));
        ((t0) t0.f344539d).p(q.f360276d);
    }
}
