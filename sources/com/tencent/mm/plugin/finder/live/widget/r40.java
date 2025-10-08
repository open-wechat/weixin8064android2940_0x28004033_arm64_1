package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import java.util.LinkedList;
import wq4.s62;

/* loaded from: classes.dex */
public final class r40 implements com.tencent.mm.ui.rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s62 f113007a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g50 f113008b;

    public r40(s62 s62Var, g50 g50Var) {
        this.f113007a = s62Var;
        this.f113008b = g50Var;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        byte[] byteArrayExtra;
        if (intent == null || (byteArrayExtra = intent.getByteArrayExtra("KEY_PARAMS_WHITE_LIST")) == null) {
            return;
        }
        s62 s62Var = new s62();
        s62Var.parseFrom(byteArrayExtra);
        s62 s62Var2 = this.f113007a;
        if (s62Var2 != null) {
            LinkedList list = s62Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getChatroom_id_list(...)");
            ah0.v.c0(list, new o40(s62Var2));
            LinkedList list2 = s62Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getUsername_list(...)");
            ah0.v.c0(list2, new p40(s62Var2));
            LinkedList list3 = s62Var.getList(2);
            kotlin.jvm.internal.o.f(list3, "getContact_list(...)");
            ah0.v.c0(list3, new q40(s62Var2));
        }
        g50 g50Var = this.f113008b;
        String str = g50Var.I;
        StringBuilder sb6 = new StringBuilder("add white-list, chatroom_id_list = ");
        LinkedList list4 = s62Var.getList(0);
        kotlin.jvm.internal.o.f(list4, "getChatroom_id_list(...)");
        sb6.append(ph5.n0.e0(list4, "|", null, null, 0, null, null, 62, null));
        sb6.append(", username_list = ");
        LinkedList list5 = s62Var.getList(1);
        kotlin.jvm.internal.o.f(list5, "getUsername_list(...)");
        sb6.append(ph5.n0.e0(list5, "|", null, null, 0, null, null, 62, null));
        sb6.append(", contact_list = ");
        LinkedList list6 = s62Var.getList(2);
        kotlin.jvm.internal.o.f(list6, "getContact_list(...)");
        sb6.append(ph5.n0.e0(list6, "|", null, null, 0, null, null, 62, null));
        sb6.append(", ");
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        s62 s62Var3 = g50Var.Z;
        if (s62Var3 == null) {
            g50Var.Z = s62Var;
        } else {
            if (s62Var3 != null) {
                s62Var3.set(0, s62Var.getList(0));
            }
            s62 s62Var4 = g50Var.Z;
            if (s62Var4 != null) {
                s62Var4.set(1, s62Var.getList(1));
            }
            s62 s62Var5 = g50Var.Z;
            if (s62Var5 != null) {
                s62Var5.set(2, s62Var.getList(2));
            }
        }
        g50Var.S();
    }
}
