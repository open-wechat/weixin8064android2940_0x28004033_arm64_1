package com.tencent.mm.ipcinvoker.extension;

import android.os.Parcel;
import com.tencent.mm.ipcinvoker.v0;
import java.util.Map;

/* loaded from: classes10.dex */
public class n implements a {
    @Override // com.tencent.mm.ipcinvoker.extension.a
    public boolean a(Object obj) {
        return false;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public Object b(Parcel parcel) {
        String string = parcel.readString();
        Map map = v0.f64408a;
        s.e.a(ze0.c.d(string, m.class));
        return null;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public void c(Object obj, Parcel parcel) {
        s.e.a(obj);
        throw null;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public String getName() {
        return n.class.getName();
    }
}
