package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Iterator;
import java.util.List;
import wq4.th1;

/* loaded from: classes3.dex */
public final class in implements da2.a {

    /* renamed from: d */
    public final /* synthetic */ mn f112108d;

    public in(mn mnVar) {
        this.f112108d = mnVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x00b2  */
    @Override // da2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(int r46, wq4.th1 r47) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.in.d(int, wq4.th1):void");
    }

    @Override // da2.a
    public void h(int i16, th1 th1Var) {
        List list;
        Object username;
        FinderContact finderContact;
        tb2.e eVar = this.f112108d.f112513d;
        if (eVar != null && (list = ((zd2.d4) eVar.a(zd2.d4.class)).f443699p) != null) {
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    username = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str = ((xd2.p) next).f422721c;
                    if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                        username = finderContact.getUsername();
                    }
                    if (kotlin.jvm.internal.o.b(str, username)) {
                        username = next;
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) username;
            if (pVar != null) {
                pVar.f422730l = 6;
            }
        }
        androidx.recyclerview.widget.c2 adapter = this.f112108d.f112515f.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        com.tencent.mm.plugin.finder.live.view.a2 a2Var = this.f112108d.f112526t;
        if (a2Var != null) {
            ((com.tencent.mm.plugin.finder.live.plugin.i7) a2Var).d(th1Var);
        }
    }
}
