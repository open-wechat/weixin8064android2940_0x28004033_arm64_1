package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.nv1;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class n9 implements pp2.ya {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.profile.widget.b4 f117165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lb f117166b;

    public n9(com.tencent.mm.plugin.finder.profile.widget.b4 b4Var, lb lbVar) {
        this.f117165a = b4Var;
        this.f117166b = lbVar;
    }

    @Override // pp2.ya
    public void a(List noticeList, int i16, nv1 nv1Var, boolean z16) throws JSONException, Resources.NotFoundException {
        rv1 rv1Var;
        j2 j2Var;
        kotlin.jvm.internal.o.g(noticeList, "noticeList");
        int size = noticeList.size();
        com.tencent.mm.plugin.finder.profile.widget.b4 b4Var = this.f117165a;
        lb lbVar = this.f117166b;
        if (size <= 0 || !z16) {
            j2 j2Var2 = (j2) b4Var.f117635h.get(lbVar.getUsername());
            if (j2Var2 != null && (rv1Var = j2Var2.f116962e) != null) {
                Iterator it = noticeList.iterator();
                while (it.hasNext()) {
                    rv1 rv1Var2 = (rv1) it.next();
                    if (kotlin.jvm.internal.o.b(rv1Var.getString(4), rv1Var2.getString(4)) && (j2Var = (j2) b4Var.f117635h.get(lbVar.getUsername())) != null) {
                        j2Var.f116962e = rv1Var2;
                    }
                }
            }
        } else {
            j2 j2Var3 = (j2) b4Var.f117635h.get(lbVar.getUsername());
            if (j2Var3 != null) {
                j2Var3.f116962e = (rv1) ph5.n0.V(noticeList);
            }
        }
        j2 j2Var4 = (j2) b4Var.f117635h.get(lbVar.getUsername());
        if (j2Var4 != null) {
            j2Var4.C = nv1Var;
        }
        lbVar.t4("moreLiveListWidget-onDismiss", "");
    }
}
