package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes6.dex */
public class m1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp4.d f178738d;

    public m1(pp4.d dVar) {
        this.f178738d = dVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        pp4.d dVar = this.f178738d;
        if (dVar != null) {
            if (iPCBoolean.f64400d) {
                dVar.a(true);
            } else {
                dVar.a(false);
            }
        }
    }
}
