package com.tencent.mm.feature.avatar;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes4.dex */
public final class l implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f62063d;

    public l(di5.l lVar) {
        this.f62063d = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        String str = iPCString != null ? iPCString.f64406d : null;
        if (str == null) {
            str = "";
        }
        this.f62063d.invoke(str);
    }
}
