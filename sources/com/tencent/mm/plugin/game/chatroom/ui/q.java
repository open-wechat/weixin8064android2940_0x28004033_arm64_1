package com.tencent.mm.plugin.game.chatroom.ui;

import androidx.recyclerview.widget.h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes9.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f130453a = new q();

    public static final void a(q qVar, fu2.b bVar, t tVar, boolean z16) {
        qVar.getClass();
        ArrayList arrayList = new ArrayList();
        if (!bVar.f233642a.isEmpty()) {
            arrayList.addAll(bVar.f233642a);
        }
        oh5.l lVar = bVar.f233643b;
        if (((Boolean) lVar.f319907d).booleanValue()) {
            arrayList.addAll((Collection) lVar.f319908e);
        }
        oh5.l lVar2 = bVar.f233644c;
        if (((Boolean) lVar2.f319907d).booleanValue()) {
            arrayList.addAll((Collection) lVar2.f319908e);
        }
        oh5.l lVar3 = bVar.f233645d;
        if (((Boolean) lVar3.f319907d).booleanValue()) {
            arrayList.addAll((Collection) lVar3.f319908e);
        }
        if (!z16) {
            tVar.v(arrayList);
            return;
        }
        tVar.getClass();
        List listA = nu2.e.f314753a.a(arrayList);
        List list = tVar.f130459g;
        h0.a(new r(list, listA), true).b(tVar);
        ArrayList arrayList2 = (ArrayList) list;
        arrayList2.clear();
        arrayList2.addAll(listA);
    }
}
