package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import tw4.u7;
import wq4.l30;
import wq4.r8;
import wq4.wi;

/* loaded from: classes13.dex */
public final class o5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f177314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f177315e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f177316f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f177317g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f177318h;

    public o5(y5 y5Var, int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        this.f177314d = y5Var;
        this.f177315e = i16;
        this.f177316f = i17;
        this.f177317g = str;
        this.f177318h = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y5 y5Var = this.f177314d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = y5Var.getWebView().I2;
        if (r3Var != null && r3Var.isShowing()) {
            r3Var.dismiss();
        }
        if (y5Var.getWeakThis$plugin_webview_release().get() != null) {
            y5 y5Var2 = y5Var.getWeakThis$plugin_webview_release().get();
            kotlin.jvm.internal.o.e(y5Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.widget.MPWriteCommentLayout");
            y5 y5Var3 = y5Var2;
            com.tencent.mm.modelbase.o rr5 = this.f177318h;
            kotlin.jvm.internal.o.f(rr5, "$rr");
            int i16 = this.f177316f;
            String str = null;
            if (i16 != 0) {
                String str2 = this.f177317g;
                if (!x8.K0(str2)) {
                    tw4.e1.x(y5Var3.getContext(), str2, "", y5Var3.getContext().getString(R.string.f46478x1), null);
                    y5Var3.f177452z.setEnabled(i16 != 60005);
                    return;
                }
            }
            com.tencent.mm.protobuf.f fVar = rr5.f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AppMsgOperateCommentReq");
            r8 r8Var = (r8) fVar;
            int i17 = this.f177315e;
            if (i17 != 0 || i16 != 0) {
                if (r8Var.f408840g == 1) {
                    tw4.e1.S(y5Var3.getContext(), y5Var3.getContext().getString(R.string.ant, Integer.valueOf(i16)));
                    if (i17 == 2) {
                        vj4.a.c(11);
                        return;
                    } else {
                        vj4.a.c(12);
                        return;
                    }
                }
                tw4.e1.S(y5Var3.getContext(), y5Var3.getContext().getString(R.string.anm, Integer.valueOf(i16)));
                if (i17 == 2) {
                    vj4.a.c(14);
                    return;
                } else {
                    vj4.a.c(15);
                    return;
                }
            }
            int i18 = r8Var.f408840g;
            if (i18 == 1) {
                u7.h(y5Var3.getContext(), y5Var3.getContext().getString(R.string.anv));
                y5Var3.A.setText("");
                y5Var3.f177449x0 = 0;
                y5Var3.getAppMsgCommentList();
            } else if (i18 != 3) {
                WebViewUI webViewUI = y5Var3.f177445u;
                if (i18 != 4) {
                    k5 k5Var = y5Var3.H;
                    if (k5Var != null) {
                        LinkedList linkedList = k5Var.f177205e;
                        Iterator it = linkedList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            wi wiVar = (wi) it.next();
                            if (r8Var.f408841h == wiVar.f413425e) {
                                str = wiVar.f413426f;
                                linkedList.remove(wiVar);
                                k5Var.notifyDataSetChanged();
                                break;
                            }
                        }
                    }
                    String str3 = str;
                    k5 k5Var2 = y5Var3.H;
                    if (k5Var2 != null && k5Var2.getCount() == 0) {
                        z = true;
                    }
                    if (z) {
                        y5Var3.u();
                    }
                    gj4.m mVar = webViewUI.f173806x0;
                    if (mVar != null) {
                        mVar.Q("deleteComment", r8Var.f408841h, str3, 0, 0);
                    }
                    y5Var3.p(true);
                } else {
                    k5 k5Var3 = y5Var3.H;
                    if (k5Var3 != null) {
                        Iterator it5 = k5Var3.f177205e.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                break;
                            }
                            wi wiVar2 = (wi) it5.next();
                            if (r8Var.f408841h == wiVar2.f413425e) {
                                String str4 = wiVar2.f413426f;
                                LinkedList<l30> reply_list = wiVar2.f413434q.f404625d;
                                kotlin.jvm.internal.o.f(reply_list, "reply_list");
                                for (l30 l30Var : reply_list) {
                                    if (l30Var.f403708g == r8Var.f408849s) {
                                        l30Var.f403713o = 1;
                                    }
                                }
                                str = str4;
                            }
                        }
                        k5Var3.notifyDataSetChanged();
                    }
                    String str5 = str;
                    k5 k5Var4 = y5Var3.H;
                    if (k5Var4 != null && k5Var4.getCount() == 0) {
                        z = true;
                    }
                    if (z) {
                        y5Var3.u();
                    }
                    gj4.m mVar2 = webViewUI.f173806x0;
                    if (mVar2 != null) {
                        mVar2.Q("deleteCommentReply", r8Var.f408841h, str5, r8Var.f408849s, 0);
                    }
                    y5Var3.p(true);
                }
            } else {
                u7.h(y5Var3.getContext(), y5Var3.getContext().getString(R.string.anw));
                y5Var3.p(true);
                y5Var3.A.setText("");
                y5Var3.f177449x0 = 0;
                y5Var3.getAppMsgCommentList();
            }
            y5Var3.A.clearFocus();
        }
    }
}
