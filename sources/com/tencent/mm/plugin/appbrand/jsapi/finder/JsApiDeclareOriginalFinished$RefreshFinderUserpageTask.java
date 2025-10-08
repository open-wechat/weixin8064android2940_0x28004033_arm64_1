package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import dz0.w6;
import pp2.f5;

/* loaded from: classes.dex */
class JsApiDeclareOriginalFinished$RefreshFinderUserpageTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiDeclareOriginalFinished$RefreshFinderUserpageTask> CREATOR = new e();

    public JsApiDeclareOriginalFinished$RefreshFinderUserpageTask(t8 t8Var, int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        f5 f5Var = (f5) bv4.n0.c(f5.class);
        w6 w6Var = (w6) f5Var;
        rg0.j1.d().g(w6Var.Ba(((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(a3.f181960a), 0L, null, 0, null, 0, 0L, true, 0, 0L));
        c();
    }

    public JsApiDeclareOriginalFinished$RefreshFinderUserpageTask(Parcel parcel) {
        q(parcel);
    }
}
