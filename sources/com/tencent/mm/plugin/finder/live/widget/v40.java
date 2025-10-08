package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import wq4.s62;

/* loaded from: classes.dex */
public final class v40 implements com.tencent.mm.ui.rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedList f113386a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g50 f113387b;

    public v40(LinkedList linkedList, g50 g50Var) {
        this.f113386a = linkedList;
        this.f113387b = g50Var;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("KEY_PARAMS_CHOOSE_WHITE_LIST") : null;
        List list = serializableExtra instanceof List ? (List) serializableExtra : null;
        if (list != null) {
            LinkedList linkedListG2 = md2.k4.f304092a.G2(list, null);
            LinkedList linkedList = this.f113386a;
            if (linkedList != null) {
                ah0.v.c0(linkedListG2, new t40(linkedList));
            }
            g50 g50Var = this.f113387b;
            com.tencent.mm.sdk.platformtools.m2.j(g50Var.I, "add file list = ".concat(ph5.n0.e0(linkedListG2, "|", null, null, 0, null, u40.f113275d, 30, null)), null);
            s62 s62Var = g50Var.Z;
            if (s62Var == null) {
                s62 s62Var2 = new s62();
                s62Var2.set(3, linkedListG2);
                g50Var.Z = s62Var2;
            } else if (s62Var != null) {
                s62Var.set(3, linkedListG2);
            }
            g50Var.S();
        }
    }
}
