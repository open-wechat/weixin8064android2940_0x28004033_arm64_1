package com.tencent.mm.ui.transmit.recent;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.contact.h5;
import java.util.ArrayList;
import java.util.HashSet;
import nt0.b2;

/* loaded from: classes7.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f197692a;

    public i() {
        ArrayList arrayList = new ArrayList();
        this.f197692a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (a3.q()) {
            arrayList2.clear();
            arrayList.clear();
            HashSet hashSet = new HashSet();
            hashSet.addAll(h5.b());
            HashSet hashSetG = b2.g();
            hashSetG.remove("filehelper");
            hashSet.addAll(hashSetG);
            arrayList.addAll(hashSet);
            arrayList.addAll(qp4.c.a());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0100 A[LOOP:0: B:5:0x004e->B:18:0x0100, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0103 A[EDGE_INSN: B:34:0x0103->B:19:0x0103 BREAK  A[LOOP:0: B:5:0x004e->B:18:0x0100], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList a() {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.recent.i.a():java.util.ArrayList");
    }

    public final ArrayList b() {
        ArrayList parcelableArrayList;
        Bundle bundle = (Bundle) df0.a.d(IPCVoid.f64407d, h.f197691a);
        if (bundle != null) {
            bundle.setClassLoader(ForwardConversationInfo.class.getClassLoader());
            parcelableArrayList = bundle.getParcelableArrayList("list");
        } else {
            parcelableArrayList = null;
        }
        return parcelableArrayList == null ? new ArrayList() : parcelableArrayList;
    }
}
