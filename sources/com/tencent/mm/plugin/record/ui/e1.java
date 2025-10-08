package com.tencent.mm.plugin.record.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.ArrayList;
import wq4.zk0;

/* loaded from: classes7.dex */
public class e1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecordMsgFileUI f146157d;

    public e1(RecordMsgFileUI recordMsgFileUI) {
        this.f146157d = recordMsgFileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/RecordMsgFileUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RecordMsgFileUI.I;
        RecordMsgFileUI recordMsgFileUI = this.f146157d;
        recordMsgFileUI.P6();
        zk0 zk0Var = recordMsgFileUI.f146080w;
        String str = recordMsgFileUI.f146078u;
        long j16 = recordMsgFileUI.f146077t;
        rj.j jVar = oh3.g2.f319701a;
        if (zk0Var == null) {
            m2.s("MicroMsg.RecordMsgLogic", "try pause download data fail, dataitem is null", null);
        } else {
            mh3.y yVarO0 = ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).O0(oh3.g2.y(zk0Var.T, str, j16, true));
            oh3.p1 p1Var = (oh3.p1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Fa();
            p1Var.getClass();
            if (yVarO0 == null) {
                m2.s("MicroMsg.RecordMsgCDNService", "cancelJob info null", null);
            } else {
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(yVarO0.field_mediaId);
                boolean zDelete = ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).delete(yVarO0, d4.COL_LOCALID);
                p1Var.f319731e.remove(yVarO0);
                p1Var.f319730d.remove(yVarO0.getKey());
                p1Var.a();
                m2.j("MicroMsg.RecordMsgCDNService", "cancelJob result:%s, mediaId:%s", Boolean.valueOf(zDelete), yVarO0.field_mediaId);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
