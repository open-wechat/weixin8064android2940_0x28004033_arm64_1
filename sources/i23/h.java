package i23;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.luckymoney.model.r4;
import com.tencent.mm.plugin.luckymoney.ui.jo;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceLayout;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dw0.f1;
import ho4.h0;
import ho4.k0;
import ht.o0;
import java.util.ArrayList;
import jt.c1;
import pp4.u;

/* loaded from: classes13.dex */
public class h implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyVoiceLayout f266358d;

    public h(LuckyMoneyVoiceLayout luckyMoneyVoiceLayout) {
        this.f266358d = luckyMoneyVoiceLayout;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceLayout$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        LuckyMoneyVoiceLayout luckyMoneyVoiceLayout = this.f266358d;
        if (action == 0) {
            luckyMoneyVoiceLayout.getClass();
            if (gp.b.C(luckyMoneyVoiceLayout.getContext()) || gp.b.v(luckyMoneyVoiceLayout.getContext()) || gp.b.e(luckyMoneyVoiceLayout.getContext())) {
                m2.j("MicroMsg.LuckyMoneyVoiceLayout", "voip is running, cann't record voice", null);
                luckyMoneyVoiceLayout.b(new i(luckyMoneyVoiceLayout));
            } else {
                h70.j jVar = (h70.j) n0.c(h70.j.class);
                Context context = luckyMoneyVoiceLayout.getContext();
                ((g70.f) jVar).getClass();
                if (u.d(context, "android.permission.RECORD_AUDIO", true)) {
                    luckyMoneyVoiceLayout.f138947h = r4.f();
                    m2.j("MicroMsg.LuckyMoneyVoiceLayout", "doStart currentState:%s filePath:%s", Integer.valueOf(luckyMoneyVoiceLayout.f138950n), luckyMoneyVoiceLayout.f138947h);
                    if (luckyMoneyVoiceLayout.f138950n == 1) {
                        luckyMoneyVoiceLayout.f138950n = 2;
                        boolean z16 = x8.f182599a;
                        luckyMoneyVoiceLayout.f138948i = System.currentTimeMillis();
                        luckyMoneyVoiceLayout.f138954r.c(25L, 25L);
                        luckyMoneyVoiceLayout.f138955s.c(5000L, 5000L);
                        luckyMoneyVoiceLayout.f138946g = ((k0) n0.c(k0.class)).ig(h0.f263798c, null);
                        c1 c1Var = (c1) n0.c(c1.class);
                        sn.c cVar = sn.c.SILK;
                        ((o0) c1Var).getClass();
                        f1 f1Var = new f1(cVar);
                        luckyMoneyVoiceLayout.f138945f = f1Var;
                        f1Var.f216609c = luckyMoneyVoiceLayout.f138952p;
                        f1Var.startRecord(luckyMoneyVoiceLayout.f138947h);
                        jo joVar = luckyMoneyVoiceLayout.f138944e;
                        joVar.f138462m = 6;
                        joVar.invalidateSelf();
                        luckyMoneyVoiceLayout.b(new j(luckyMoneyVoiceLayout, true));
                    }
                } else {
                    Activity activity = (Activity) luckyMoneyVoiceLayout.getContext();
                    if (activity != null) {
                        ((g70.f) ((h70.j) n0.c(h70.j.class))).ga(activity, new String[]{"android.permission.RECORD_AUDIO"}, 80, null, null);
                    }
                    m2.j("MicroMsg.LuckyMoneyVoiceLayout", "context = " + activity, null);
                }
            }
        } else if (action == 1) {
            int i16 = luckyMoneyVoiceLayout.f138950n;
            luckyMoneyVoiceLayout.getClass();
            if (i16 == 2) {
                e4 e4Var = luckyMoneyVoiceLayout.f138954r;
                if (e4Var != null) {
                    e4Var.d();
                }
                e4 e4Var2 = luckyMoneyVoiceLayout.f138955s;
                if (e4Var2 != null) {
                    e4Var2.d();
                }
                ((f1) luckyMoneyVoiceLayout.f138945f).stopRecord();
                m2.j("MicroMsg.LuckyMoneyVoiceLayout", "abandonFocus: ", null);
                if (luckyMoneyVoiceLayout.f138946g != null) {
                    ((k0) n0.c(k0.class)).nh(luckyMoneyVoiceLayout.f138946g);
                    luckyMoneyVoiceLayout.f138946g = null;
                }
                luckyMoneyVoiceLayout.f138950n = 1;
                jo joVar2 = luckyMoneyVoiceLayout.f138944e;
                joVar2.f138462m = 2;
                joVar2.invalidateSelf();
                long j16 = luckyMoneyVoiceLayout.f138948i;
                boolean z17 = x8.f182599a;
                luckyMoneyVoiceLayout.f138949m = System.currentTimeMillis() - j16;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceLayout$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
