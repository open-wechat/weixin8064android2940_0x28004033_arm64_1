package com.tencent.mm.ui.contact.item;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import b45.y3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.contact.l6;
import com.tencent.mm.ui.contact.u8;
import com.tencent.mm.ui.contact.v8;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class k1 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f193965d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f193966e;

    public k1(ArrayList arrayList, q1 q1Var) {
        this.f193965d = arrayList;
        this.f193966e = q1Var;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f193965d;
        if (i16 >= arrayList.size() || i16 < 0) {
            m2.e("RecentForwardListDataItem", "??? position:" + i16 + ", size:" + arrayList.size(), null);
            return;
        }
        v8 v8Var = ((u8) arrayList.get(i16)).f194260d;
        int i17 = ((u8) arrayList.get(i16)).f194261e;
        q1 q1Var = this.f193966e;
        if (i17 == 1) {
            q1Var.i(!v8Var.f194274e);
            if (v8Var.f194274e) {
                com.tencent.mm.ui.mvvm.uic.conversation.recent.b.h();
                return;
            }
            return;
        }
        m2.j("RecentForwardListDataItem", "onItemClick() called with: adapter = " + adapter + ", view = " + view + ", position = " + i16 + ", holder = " + holder + ", isDelete=" + v8Var.f194274e + ", isMulti=" + q1Var.f193914e, null);
        boolean z17 = v8Var.f194274e;
        String str = v8Var.f194270a;
        if (z17) {
            q1.g(q1Var, str, i16);
            com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f(i16, str);
            return;
        }
        f1 f1Var = q1Var.C;
        if (f1Var != null) {
            SelectConversationUI selectConversationUI = ((y3) ((l6) f1Var).f194069a.C).f12476a;
            if (selectConversationUI.f197650y1) {
                m2.j("MicroMsg.SelectConversationUI", "ClickUser=%s", str);
                if (selectConversationUI.f197651z1.contains(str) || !selectConversationUI.U7(true)) {
                    selectConversationUI.N7(str, selectConversationUI.f193522e.getHeaderViewsCount());
                    selectConversationUI.W7();
                    selectConversationUI.S6().notifyDataSetChanged();
                } else {
                    selectConversationUI.P6();
                    z16 = false;
                }
            } else {
                selectConversationUI.O1 = selectConversationUI.f193522e.getHeaderViewsCount();
                selectConversationUI.x7(str);
            }
            if (selectConversationUI.B1) {
                com.tencent.mm.modelstat.b.b(selectConversationUI.M1, 4);
            }
            z16 = true;
        } else {
            z16 = true;
        }
        if (z16 && q1Var.f193914e) {
            v8Var.f194272c = !v8Var.f194272c;
        }
        adapter.notifyItemChanged(i16);
    }
}
