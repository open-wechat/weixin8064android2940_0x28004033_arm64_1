package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.l8;
import wq4.m8;

/* loaded from: classes13.dex */
public final class q5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f177342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f177343e;

    public q5(y5 y5Var, com.tencent.mm.modelbase.o oVar) {
        this.f177342d = y5Var;
        this.f177343e = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y5 y5Var = this.f177342d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = y5Var.getWebView().I2;
        if (r3Var != null && r3Var.isShowing()) {
            r3Var.dismiss();
        }
        if (y5Var.getWeakThis$plugin_webview_release().get() != null) {
            y5 y5Var2 = y5Var.getWeakThis$plugin_webview_release().get();
            kotlin.jvm.internal.o.e(y5Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.widget.MPWriteCommentLayout");
            y5 y5Var3 = y5Var2;
            com.tencent.mm.modelbase.o rr5 = this.f177343e;
            kotlin.jvm.internal.o.f(rr5, "$rr");
            com.tencent.mm.protobuf.f fVar = rr5.f66620a.f66594a;
            if (fVar instanceof l8) {
                com.tencent.mm.modelbase.n nVar = rr5.f66621b;
                if (nVar.f66604a instanceof m8) {
                    kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AppMsgCommentListReq");
                    l8 l8Var = (l8) fVar;
                    com.tencent.mm.protobuf.f fVar2 = nVar.f66604a;
                    kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AppMsgCommentListResp");
                    m8 m8Var = (m8) fVar2;
                    StringBuilder sb6 = new StringBuilder("url_info size is ");
                    LinkedList linkedList = m8Var.f404746d;
                    sb6.append(linkedList != null ? linkedList.size() : 0);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MPWriteCommentLayout", sb6.toString(), null);
                    if (l8Var.f403832f == 2) {
                        int i16 = y5Var3.f177449x0;
                        y5Var3.f177449x0 = m8Var.f404750h;
                        boolean z16 = i16 == 0;
                        boolean z17 = y5Var3.f177442J;
                        LinkedList comment = m8Var.f404746d;
                        if (!z17) {
                            if (x8.L0(comment)) {
                                y5Var3.u();
                            } else {
                                y5Var3.D.setBackgroundColor(y5Var3.getResources().getColor(R.color.BW_97));
                                y5Var3.E.setVisibility(0);
                                k5 k5Var = y5Var3.H;
                                if (k5Var == null) {
                                    Context context = y5Var3.getContext();
                                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                                    kotlin.jvm.internal.o.f(comment, "comment");
                                    k5 k5Var2 = new k5(context, comment, y5Var3, y5Var3.f177446v);
                                    y5Var3.H = k5Var2;
                                    y5Var3.B.setAdapter((ListAdapter) k5Var2);
                                } else {
                                    kotlin.jvm.internal.o.f(comment, "comment");
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MPMyCommentItemAdapter", "update: " + comment.size(), null);
                                    LinkedList linkedList2 = k5Var.f177205e;
                                    if (z16) {
                                        linkedList2.clear();
                                        linkedList2.addAll(comment);
                                    } else {
                                        linkedList2.addAll(comment);
                                    }
                                    k5Var.notifyDataSetChanged();
                                }
                            }
                        }
                        if (comment == null || comment.size() <= 0 || y5Var3.L != 0) {
                            y5Var3.postDelayed(new w5(y5Var3), 10L);
                        }
                    }
                }
            }
        }
    }
}
