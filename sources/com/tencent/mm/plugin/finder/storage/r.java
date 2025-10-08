package com.tencent.mm.plugin.finder.storage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Vector;

/* loaded from: classes2.dex */
public final class r implements id0 {

    /* renamed from: a */
    public final cl2.p f120309a = new cl2.p("blockPoster.fp");

    /* renamed from: b */
    public final Vector f120310b = new Vector();

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public boolean a() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public com.tencent.mm.modelbase.n1 b(List nameList) {
        kotlin.jvm.internal.o.g(nameList, "nameList");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public boolean c() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public com.tencent.mm.modelbase.n1 d(FinderContact contact, hd0 hd0Var) {
        kotlin.jvm.internal.o.g(contact, "contact");
        String username = contact.getUsername();
        if (username == null) {
            return null;
        }
        q qVar = new q(this, hd0Var, contact);
        this.f120310b.add(qVar);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        pp2.g8.a(b32.r.f11603a, username, false, null, null, qVar, 12, null);
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public CharSequence e(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public CharSequence f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.eok);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public LinkedList g() {
        return this.f120309a.b();
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public yy0.h h() {
        return this.f120309a;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public CharSequence i() {
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.cha);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public Set j(List contacts, hd0 hd0Var) {
        kotlin.jvm.internal.o.g(contacts, "contacts");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public CharSequence k(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.cmn);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.storage.id0
    public void l(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent();
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        try {
            intent.putExtra("request_type", 8);
            intent.putExtra("need_history", false);
        } catch (Exception unused) {
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).hb(context, null, intent);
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
}
