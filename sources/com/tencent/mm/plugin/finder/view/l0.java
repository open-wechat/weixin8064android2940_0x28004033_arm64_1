package com.tencent.mm.plugin.finder.view;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes12.dex */
public class l0 extends Handler {

    /* renamed from: a */
    public final /* synthetic */ r0 f124525a;

    public l0(r0 r0Var) {
        this.f124525a = r0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i16 = message.what;
        r0 r0Var = this.f124525a;
        boolean z16 = r0Var.f124881l;
        r0Var.getClass();
        int i17 = message.what;
        if (i17 == 1) {
            r0Var.f124878i.onShowPress(r0Var.f124886q);
            return;
        }
        if (i17 == 2) {
            r0Var.f124877h.removeMessages(3);
            r0Var.f124882m = false;
            r0Var.f124883n = true;
            r0Var.f124878i.onLongPress(r0Var.f124886q);
            return;
        }
        if (i17 != 3) {
            if (i17 == 4) {
                r0Var.f124890u = false;
                return;
            } else {
                throw new RuntimeException("Unknown message " + message);
            }
        }
        o0 o0Var = r0Var.f124880k;
        if (o0Var != null) {
            if (r0Var.f124881l) {
                r0Var.f124882m = true;
            } else {
                o0Var.onSingleTapConfirmed(r0Var.f124886q);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(r0 r0Var, Handler handler) {
        super(handler.getLooper());
        this.f124525a = r0Var;
    }
}
