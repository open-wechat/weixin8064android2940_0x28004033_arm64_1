package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingImgMvvmView;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class l9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m9 f187732d;

    public l9(m9 m9Var) {
        this.f187732d = m9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m9 m9Var = this.f187732d;
        hx4.w wVar = m9Var.f187776b;
        long msgId = m9Var.f187777c.getMsgId();
        com.tencent.mm.storage.i8 i8Var = m9Var.f187777c;
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
        HashMap map = (HashMap) kVar.N;
        if (map.containsKey(Long.valueOf(msgId))) {
            if (((HashMap) kVar.P).containsKey(Long.valueOf(msgId))) {
                WeakReference weakReference = (WeakReference) map.get(Long.valueOf(msgId));
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null) {
                    Object tag = view.getTag();
                    if (tag instanceof vz4.h2) {
                        vz4.h2 h2Var = (vz4.h2) tag;
                        ChattingImgMvvmView chattingImgMvvmView = h2Var.f387673c;
                        Activity activityG = kVar.I.g();
                        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
                        String strI0 = i8Var != null ? i8Var.I0() : null;
                        String str = strI0 == null ? "" : strI0;
                        int i16 = !h2Var.chattingItem.I() ? 1 : 0;
                        chattingImgMvvmView.getClass();
                        on4.a aVarPa = ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Pa(i8Var);
                        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                        com.tencent.mm.modelimage.c2.ya().A6(i8Var, chattingImgMvvmView.getHolder().b(), str, is4.a.g(activityG), aVarPa.u(), aVarPa.r(), true, R.drawable.bzt, chattingImgMvvmView.getHolder().c(), R.drawable.f37950lw, i16, true, null);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingDataAdapterV3", "msg not display, " + msgId, null);
    }
}
