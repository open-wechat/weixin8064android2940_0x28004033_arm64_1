package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import android.database.Cursor;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class b50 implements id0 {
    @Override // com.tencent.mm.plugin.finder.storage.id0
    public boolean a() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public com.tencent.mm.modelbase.n1 b(List nameList) {
        kotlin.jvm.internal.o.g(nameList, "nameList");
        LinkedList linkedList = new LinkedList();
        nameList.size();
        linkedList.addAll(nameList);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            p((String) it.next(), true);
        }
        rg0.j1.n().f345592b.a(3990, new y40(nameList, this));
        dv0.j0 j0Var = new dv0.j0(linkedList, TPMediaCodecProfileLevel.HEVCHighTierLevel62, 1, ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMBatchModContactTypeMaxNumForServer", 30));
        rg0.j1.d().g(j0Var);
        return j0Var;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public boolean c() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public com.tencent.mm.modelbase.n1 d(FinderContact contact, hd0 hd0Var) {
        kotlin.jvm.internal.o.g(contact, "contact");
        LinkedList linkedList = new LinkedList();
        contact.getUsername();
        String username = contact.getUsername();
        if (username != null) {
            linkedList.add(username);
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMBatchModContactTypeMaxNumForServer", 30);
        rg0.j1.n().f345592b.a(3990, new a50(hd0Var));
        dv0.j0 j0Var = new dv0.j0(linkedList, TPMediaCodecProfileLevel.HEVCHighTierLevel62, 2, iB);
        rg0.j1.d().g(j0Var);
        return j0Var;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public CharSequence e(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        return o(context, z16);
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public CharSequence f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return o(context, false);
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public LinkedList g() {
        LinkedList linkedList = new LinkedList();
        Cursor cursorU = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().U(null, "", "@finder.block.his.liked.android", "", null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderNotSeeHimListConfig", "count = " + cursorU.getCount(), null);
        while (cursorU.moveToNext()) {
            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
            d3Var.convertFrom(cursorU);
            FinderContact finderContact = new FinderContact();
            finderContact.setUsername(d3Var.h1());
            linkedList.add(finderContact);
        }
        return linkedList;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public /* bridge */ /* synthetic */ yy0.h h() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public CharSequence i() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        int dimension = (int) context.getResources().getDimension(R.dimen.cs);
        String string = context.getString(R.string.erq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return j42.q0.i(string, context, '#', R.raw.icons_filled_channels_like_bold, R.color.FG_0, dimension, dimension);
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public Set j(List contacts, hd0 hd0Var) {
        kotlin.jvm.internal.o.g(contacts, "contacts");
        LinkedList linkedList = new LinkedList();
        Iterator it = contacts.iterator();
        while (it.hasNext()) {
            String username = ((FinderContact) it.next()).getUsername();
            if (username != null) {
                linkedList.add(username);
            }
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMBatchModContactTypeMaxNumForServer", 30);
        rg0.j1.n().f345592b.a(3990, new z40(hd0Var));
        HashSet hashSet = new HashSet();
        hashSet.clear();
        int i16 = 0;
        while (i16 < linkedList.size()) {
            LinkedList linkedList2 = new LinkedList();
            for (int i17 = 0; i16 < linkedList.size() && i17 < iB; i17++) {
                linkedList2.add(linkedList.get(i17));
                i16++;
            }
            dv0.j0 j0Var = new dv0.j0(linkedList, TPMediaCodecProfileLevel.HEVCHighTierLevel62, 2, iB);
            rg0.j1.d().g(j0Var);
            hashSet.add(j0Var);
        }
        return hashSet;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public CharSequence k(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return o(context, false);
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public void l(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Sa(context, null, "@finder.block.his.liked.android");
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public CharSequence m() {
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.exn);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public CharSequence n() {
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.exo);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final CharSequence o(Context context, boolean z16) {
        String string = context.getString(R.string.cn1);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = context.getString(R.string.d1j, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        spannableString.setSpan(new com.tencent.mm.plugin.finder.view.rj(string, context.getResources().getColor(R.color.Link_80), context.getResources().getColor(R.color.a9e), false, false, new x40(z16, context)), 0, string.length(), 17);
        return spannableString;
    }

    public final void p(String str, boolean z16) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN != null) {
            if (z16) {
                d3VarN.setType(d3VarN.getType() | TPMediaCodecProfileLevel.HEVCHighTierLevel62);
            } else {
                d3VarN.setType(d3VarN.getType() & (-33554433));
            }
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(d3VarN.h1(), d3VarN);
        }
    }
}
