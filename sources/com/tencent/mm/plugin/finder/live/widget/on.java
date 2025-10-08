package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.th1;

/* loaded from: classes3.dex */
public final class on implements da2.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ un f112729d;

    public on(un unVar) {
        this.f112729d = unVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    @Override // da2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(int r46, wq4.th1 r47) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.on.d(int, wq4.th1):void");
    }

    @Override // da2.a
    public void h(int i16, th1 th1Var) throws JSONException {
        List list;
        Object username;
        FinderContact finderContact;
        tb2.e eVar = this.f112729d.f113324a;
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
        this.f112729d.f113326c.a();
        this.f112729d.f113326c.f112327f.C1();
        com.tencent.mm.plugin.finder.live.view.a2 a2Var = this.f112729d.f113331h;
        if (a2Var != null) {
            ((com.tencent.mm.plugin.finder.live.plugin.i7) a2Var).d(th1Var);
        }
    }
}
