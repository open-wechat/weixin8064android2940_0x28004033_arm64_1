package com.tencent.mm.ui.matrix;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import t15.d0;
import t15.s;
import u15.l;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/ui/matrix/MatrixOpenGLLeakResultUI;", "Lcom/tencent/mm/ui/matrix/MatrixBaseLeakResultUI;", "<init>", "()V", "t15/s", "t15/c0", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MatrixOpenGLLeakResultUI extends MatrixBaseLeakResultUI {

    /* renamed from: h */
    public final g f195970h = h.a(new d0(this));

    public int getLayoutId() {
        return R.layout.bxa;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("OpenGL Leak");
        l lVar = (l) l.f368980g.remove(Integer.valueOf(getIntent().getIntExtra("KEY_COUNTER", 0)));
        m2.j("MicroMsg.MatrixOpenGLLeakResultUI", "helper = " + lVar, null);
        g gVar = this.f195970h;
        Object value = ((n) gVar).getValue();
        o.f(value, "getValue(...)");
        ((RecyclerView) value).setLayoutManager(new LinearLayoutManager(getContext()));
        if (lVar != null) {
            m2.j("MicroMsg.MatrixOpenGLLeakResultUI", "list = " + lVar.d(), null);
            Object value2 = ((n) gVar).getValue();
            o.f(value2, "getValue(...)");
            ((RecyclerView) value2).setAdapter(new s(lVar.d()));
        }
    }
}
