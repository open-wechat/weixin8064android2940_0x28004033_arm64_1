package com.tencent.mm.plugin.finder.member.preview;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.profile.uic.j2;
import com.tencent.mm.plugin.finder.profile.widget.s1;
import java.util.Iterator;
import java.util.List;
import pp2.ya;
import wq4.nv1;
import wq4.rv1;
import wq4.sv1;

/* loaded from: classes2.dex */
public final class m implements ya {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f114332a;

    public m(b0 b0Var) {
        this.f114332a = b0Var;
    }

    @Override // pp2.ya
    public void a(List noticeList, int i16, nv1 nv1Var, boolean z16) throws Resources.NotFoundException {
        String string;
        sv1 sv1Var;
        rv1 rv1Var;
        j2 j2Var;
        kotlin.jvm.internal.o.g(noticeList, "noticeList");
        b0 b0Var = this.f114332a;
        j2 j2Var2 = (j2) b0Var.f114262p1.get(b0Var.U);
        rj.l lVar = b0Var.f114262p1;
        if (j2Var2 != null && (rv1Var = j2Var2.f116962e) != null) {
            Iterator it = noticeList.iterator();
            while (it.hasNext()) {
                rv1 rv1Var2 = (rv1) it.next();
                if (kotlin.jvm.internal.o.b(rv1Var.getString(4), rv1Var2.getString(4)) && (j2Var = (j2) lVar.get(b0Var.U)) != null) {
                    j2Var.f116962e = rv1Var2;
                }
            }
        }
        s1 s1Var = b0Var.L;
        if (s1Var == null) {
            kotlin.jvm.internal.o.o("headerLiveWidget");
            throw null;
        }
        String str = b0Var.U;
        b32.s1 s1VarB = b32.h.f11556a.b(str);
        j2 j2Var3 = (j2) lVar.get(b0Var.U);
        if (j2Var3 == null || (sv1Var = j2Var3.f116969l) == null || (string = sv1Var.getString(5)) == null) {
            string = b0Var.f114266r1;
        }
        String str2 = string;
        kotlin.jvm.internal.o.d(str2);
        s1Var.e("moreLiveListWidget-onDismiss", str, false, false, false, s1VarB, (128 & 64) != 0 ? "" : str2, (128 & 128) != 0 ? "" : null);
        View view = b0Var.D;
        if (view == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        if (view.getVisibility() == 0) {
            s1 s1Var2 = b0Var.L;
            if (s1Var2 != null) {
                s1Var2.j(b0Var.U);
            } else {
                kotlin.jvm.internal.o.o("headerLiveWidget");
                throw null;
            }
        }
    }
}
