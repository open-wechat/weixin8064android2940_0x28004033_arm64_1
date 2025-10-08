package com.tencent.mm.pluginsdk.ui.span;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.chat.w4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import nt0.g9;
import nt0.w1;
import xp4.l3;

/* loaded from: classes7.dex */
public class y {

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedList f180846d = new LinkedList();

    /* renamed from: a, reason: collision with root package name */
    public Context f180847a;

    /* renamed from: b, reason: collision with root package name */
    public String f180848b;

    /* renamed from: c, reason: collision with root package name */
    public long f180849c = 0;

    public void a(View view, l3 l3Var) {
        x xVar;
        String userName;
        i8 i8Var;
        i8 i8Var2;
        i8 i8Var3;
        i8 i8Var4;
        i8 i8Var5;
        if (System.currentTimeMillis() - this.f180849c <= 500) {
            m2.e("MicroMsg.MMSpanClickListener", "process pass", null);
            return;
        }
        this.f180849c = System.currentTimeMillis();
        if (l3Var == null) {
            m2.e("MicroMsg.MMSpanClickListener", "onClick error, hrefInfo is null!", null);
            return;
        }
        if (this.f180847a == null) {
            m2.e("MicroMsg.MMSpanClickListener", "onClick error, context is null!", null);
            return;
        }
        LinkedList linkedList = f180846d;
        if (linkedList == null || linkedList.size() <= 0) {
            xVar = null;
        } else {
            linkedList.size();
            xVar = (x) linkedList.getLast();
        }
        if (view == null || !(view.getTag() instanceof w4) || (i8Var5 = ((w4) view.getTag()).f180291a) == null) {
            userName = (view == null || !(view.getTag() instanceof gq4.a)) ? null : ((gq4.a) view.getTag()).getUserName();
        } else {
            userName = i8Var5.V0();
            if (d3.E4(userName)) {
                userName = g9.s(i8Var5.j());
            }
        }
        l3Var.f426041f = userName;
        l3Var.f426042g = (view == null || !(view.getTag() instanceof w4) || (i8Var4 = ((w4) view.getTag()).f180291a) == null || i8Var4.J0() != 1) ? null : w1.s();
        l3Var.f426043h = (view == null || !(view.getTag() instanceof w4) || (i8Var3 = ((w4) view.getTag()).f180291a) == null) ? null : i8Var3.j();
        l3Var.f426044i = (view == null || !(view.getTag() instanceof w4) || (i8Var2 = ((w4) view.getTag()).f180291a) == null) ? null : i8Var2.V0();
        int i16 = 0;
        l3Var.f426045j = (view == null || !(view.getTag() instanceof w4) || (i8Var = ((w4) view.getTag()).f180291a) == null || i8Var.getType() != 10000) ? 0 : i8Var.X;
        l3Var.f426050o = (view == null || !(view.getTag() instanceof w4)) ? null : ((w4) view.getTag()).f180291a;
        l3Var.f426051p = (view == null || !(view.getTag() instanceof gq4.a)) ? 1 : ((gq4.a) view.getTag()).b();
        l3Var.f426052q = (view == null || !(view.getTag() instanceof gq4.a)) ? null : ((gq4.a) view.getTag()).a();
        if (l3Var.f426049n == 0) {
            if (view != null && (view.getTag() instanceof w4)) {
                i16 = 1;
            } else if (view != null && (view.getTag() instanceof gq4.a)) {
                i16 = 2;
            }
            if (i16 != 0) {
                l3Var.f426049n = i16;
            }
        }
        if (!TextUtils.isEmpty(this.f180848b)) {
            l3Var.f426048m = this.f180848b;
        }
        ((ww.j) ((x90.q) bv4.n0.c(x90.q.class))).getClass();
        com.tencent.mm.app.plugin.s.l().n(this.f180847a, view, l3Var, xVar);
        if (view != null && (view.getTag() instanceof w4)) {
            ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(l3Var.f426041f, 1);
        }
        l3Var.f426048m = null;
    }
}
