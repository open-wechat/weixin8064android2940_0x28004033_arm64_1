package com.tencent.mm.ui.chatting.component;

import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import wq4.rt4;
import wq4.st4;

@ym.c(exportInterface = ed.class)
/* loaded from: classes7.dex */
public class h5 extends a implements ed {

    /* renamed from: e */
    public final Set f187474e = new HashSet();

    /* renamed from: f */
    public final Map f187475f = new HashMap();

    /* renamed from: g */
    public final Animation f187476g = AnimationUtils.loadAnimation(com.tencent.mm.sdk.platformtools.a3.f181960a, R.anim.u);

    /* renamed from: h */
    public final Vibrator f187477h = (Vibrator) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("vibrator");

    /* renamed from: i */
    public int f187478i = 0;

    /* renamed from: m */
    public int f187479m = 0;

    /* renamed from: n */
    public int f187480n = 0;

    /* renamed from: o */
    public int f187481o = 0;

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        this.f187478i = 0;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
    }

    @Override // ym.d
    public void X() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingPatMsgUpdateComponent", "onFinish", null);
        ((HashSet) this.f187474e).clear();
        ((HashMap) ((ce3.r) bv4.n0.c(ce3.r.class)).f23262d).clear();
        if (!((HashMap) this.f187475f).isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingPatMsgUpdateComponent", "updatedPatMsg id: %s", ((HashMap) this.f187475f).keySet());
            HashMap map = new HashMap(this.f187475f);
            ((HashMap) this.f187475f).clear();
            ((rd5.t0) rd5.t0.f344539d).h(new g5(this, map), "updatePatMsgWhenExitChatting");
        }
        this.f187479m = 0;
        this.f187480n = 0;
        this.f187481o = 0;
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        this.f187479m = i16;
        this.f187480n = i17;
        this.f187481o = i18;
        if (this.f187478i < 3) {
            i0(i16, i17, i18);
            this.f187478i++;
        }
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        if (i16 == 0) {
            i0(this.f187479m, this.f187480n, this.f187481o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i0(int r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.h5.i0(int, int, int):void");
    }

    public final rt4 j0(rt4 rt4Var, rt4 rt4Var2) {
        LinkedList linkedList;
        LinkedList linkedList2;
        LinkedList linkedList3;
        rt4 rt4Var3 = new rt4();
        int iMin = Math.min(rt4Var2.f409277e.size(), rt4Var.f409277e.size());
        if (TextUtils.isEmpty(rt4Var2.f409276d) || TextUtils.equals(rt4Var2.f409276d, rt4Var.f409276d)) {
            rt4Var3.f409276d = rt4Var.f409276d;
        } else {
            rt4Var3.f409276d = rt4Var2.f409276d;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingPatMsgUpdateComponent", "mergePatMsg err db:%s updatedPatMsg:%s", rt4Var2.f409276d, rt4Var.f409276d);
        }
        int i16 = 0;
        while (true) {
            linkedList = rt4Var3.f409277e;
            linkedList2 = rt4Var2.f409277e;
            linkedList3 = rt4Var.f409277e;
            if (i16 >= iMin) {
                break;
            }
            linkedList.add((st4) linkedList2.get(i16));
            ((st4) linkedList.get(i16)).f410157h = ((st4) linkedList3.get(i16)).f410157h;
            i16++;
        }
        if (linkedList2.size() >= linkedList3.size()) {
            while (iMin < linkedList2.size()) {
                linkedList.add((st4) linkedList2.get(iMin));
                iMin++;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingPatMsgUpdateComponent", "db record list %d, updated record list %d", Integer.valueOf(linkedList2.size()), Integer.valueOf(linkedList3.size()));
        }
        return rt4Var3;
    }
}
