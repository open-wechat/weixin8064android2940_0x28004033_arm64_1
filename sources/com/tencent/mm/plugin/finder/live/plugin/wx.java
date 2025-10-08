package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class wx implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fy f108927d;

    public wx(fy fyVar) {
        this.f108927d = fyVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            fy fyVar = this.f108927d;
            mx mxVar = (mx) fyVar.W0(mx.class);
            if (mxVar != null) {
                mxVar.v1();
            }
            fyVar.t1().u();
        }
    }
}
