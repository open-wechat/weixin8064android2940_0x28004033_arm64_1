package com.tencent.mm.plugin.finder.profile;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.ht2;

/* loaded from: classes2.dex */
public final class u implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f116490a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f116491b;

    public u(w wVar, boolean z16) {
        this.f116490a = wVar;
        this.f116491b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        b0 b0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        boolean z16 = this.f116491b;
        w wVar = this.f116490a;
        if (i16 == 0 && fVar.f66521b == 0) {
            m2.j("Finder.UserPoiHandler", "[requestUserPoi] " + ((ht2) fVar.f66523d).getList(1).size(), null);
            wVar.f117590i = ((ht2) fVar.f66523d).getInteger(2);
            wVar.f117589h = ((ht2) fVar.f66523d).getByteString(3);
            if (z16) {
                LinkedList list = ((ht2) fVar.f66523d).getList(1);
                kotlin.jvm.internal.o.f(list, "getPoi_list(...)");
                b0 b0Var2 = wVar.f117587f;
                if (b0Var2 != null) {
                    MMProcessBar mMProcessBar = b0Var2.f116394g;
                    if (mMProcessBar != null) {
                        mMProcessBar.e();
                    }
                    if (!list.isEmpty()) {
                        LinkedList linkedList = b0Var2.f116395h;
                        linkedList.addAll(list);
                        b0Var2.c(linkedList.size());
                        z zVar = b0Var2.f116397m;
                        if (zVar == null) {
                            kotlin.jvm.internal.o.o("adapter");
                            throw null;
                        }
                        zVar.notifyDataSetChanged();
                    }
                }
                wVar.f(wVar.f117590i != 0);
            } else {
                w.h(this.f116490a, ((ht2) fVar.f66523d).getList(1), wVar.f117590i != 0, false, 4, null);
            }
        } else {
            m2.j("Finder.UserPoiHandler", "[requestUserPoi] errType=" + fVar.f66520a + " errCode=" + fVar.f66521b + " errMsg=" + fVar.f66522c, null);
        }
        if (z16 && (b0Var = wVar.f117587f) != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = b0Var.f116392e;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.N(((ht2) fVar.f66523d).getList(1).size());
        }
        return oh5.f0.f319900a;
    }
}
