package com.tencent.mm.ipcinvoker.extension;

import com.tencent.mm.ipcinvoker.r;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public class f implements r {

    /* renamed from: d */
    public final /* synthetic */ r f64351d;

    public f(boolean z16, r rVar) {
        this.f64351d = rVar;
        if (z16) {
            return;
        }
        Map map = l.f64354a;
        synchronized (map) {
            ((WeakHashMap) map).put(rVar, new WeakReference(this));
        }
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        XIPCInvoker$WrapperParcelable xIPCInvoker$WrapperParcelable = (XIPCInvoker$WrapperParcelable) obj;
        r rVar = this.f64351d;
        if (rVar != null) {
            if (xIPCInvoker$WrapperParcelable != null) {
                rVar.a(xIPCInvoker$WrapperParcelable.f64344e);
            } else {
                af0.c.c("IPC.XIPCInvoker", "async invoke callback error, wrapper parcelable data is null!", new Object[0]);
                rVar.a(null);
            }
        }
    }
}
