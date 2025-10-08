package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ui implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122166d;

    public ui(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f122166d = finderShareFeedRelUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem item) {
        String username;
        String username2;
        String username3;
        kotlin.jvm.internal.o.g(item, "item");
        FinderShareFeedRelUI finderShareFeedRelUI = this.f122166d;
        boolean zA7 = finderShareFeedRelUI.A7(finderShareFeedRelUI.G1);
        finderShareFeedRelUI.p7(zA7);
        sf2.x1 x1Var = sf2.x1.f355650a;
        String str = "";
        if (zA7) {
            FinderContact finderContact = finderShareFeedRelUI.G1;
            if (finderContact == null || (username3 = finderContact.getUsername()) == null) {
                username3 = "";
            }
            al2 al2VarJ3 = ((jz) d05.z.f207384a.a(finderShareFeedRelUI).a(jz.class)).J3();
            FinderObject finderObject = finderShareFeedRelUI.H1;
            sf2.x1.c(x1Var, al2VarJ3, username3, 2, finderObject != null ? finderObject.getId() : 0L, false, 0, null, null, 0L, com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX, null);
            b32.g gVar = b32.h.f11556a;
            ht4.e0 e0Var = b32.s1.E2;
            gVar.i(username3, 0);
            return true;
        }
        FinderContact finderContact2 = finderShareFeedRelUI.G1;
        if (finderContact2 == null || (username = finderContact2.getUsername()) == null) {
            username = "";
        }
        al2 al2VarJ32 = ((jz) d05.z.f207384a.a(finderShareFeedRelUI).a(jz.class)).J3();
        FinderContact finderContact3 = finderShareFeedRelUI.G1;
        if (finderContact3 != null && (username2 = finderContact3.getUsername()) != null) {
            str = username2;
        }
        int i16 = g32.g0.f235462v;
        FinderObject finderObject2 = finderShareFeedRelUI.H1;
        sf2.x1.c(x1Var, al2VarJ32, str, 1, finderObject2 != null ? finderObject2.getId() : 0L, false, 0, null, null, 0L, com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX, null);
        b32.h.f11556a.i(username, b32.s1.G2);
        return true;
    }
}
