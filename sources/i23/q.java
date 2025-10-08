package i23;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.modelvoiceaddr.SceneVoiceInputAddrProxy;
import com.tencent.mm.plugin.luckymoney.ui.ng;
import com.tencent.mm.plugin.luckymoney.ui.sg;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceTransLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gw0.v;
import java.util.ArrayList;
import pp4.u;

/* loaded from: classes10.dex */
public final class q implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyVoiceTransLayout f266368d;

    public q(LuckyMoneyVoiceTransLayout luckyMoneyVoiceTransLayout) {
        this.f266368d = luckyMoneyVoiceTransLayout;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        gw0.d sceneVoiceInputAddrProxy;
        n voiceListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceTransLayout$onTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        LuckyMoneyVoiceTransLayout luckyMoneyVoiceTransLayout = this.f266368d;
        if (action == 0) {
            luckyMoneyVoiceTransLayout.f138958s = false;
            luckyMoneyVoiceTransLayout.getCurrentState();
            luckyMoneyVoiceTransLayout.setCurrentState(1);
            if (!gp.b.C(luckyMoneyVoiceTransLayout.getContext()) && !gp.b.v(luckyMoneyVoiceTransLayout.getContext()) && !gp.b.e(luckyMoneyVoiceTransLayout.getContext())) {
                h70.j jVar = (h70.j) n0.c(h70.j.class);
                Context context = luckyMoneyVoiceTransLayout.getContext();
                ((g70.f) jVar).getClass();
                if (u.d(context, "android.permission.RECORD_AUDIO", true)) {
                    if (luckyMoneyVoiceTransLayout.currentState == 1) {
                        String str = luckyMoneyVoiceTransLayout.com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH java.lang.String;
                        if (w6.k(str)) {
                            m2.j("MicroMsg.LuckyMoneyVoiceInputLayout", "fileExists delete first", null);
                            w6.h(str);
                        }
                        luckyMoneyVoiceTransLayout.currentState = 2;
                        a aVar = luckyMoneyVoiceTransLayout.voiceDetectListener;
                        if (aVar != null && (voiceListener = ((o) aVar).f266366a.getVoiceListener()) != null) {
                            sg sgVar = (sg) voiceListener;
                            m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onDetectStart", null);
                            View view2 = sgVar.f138808a.f137736i;
                            if (view2 != null) {
                                view2.post(new ng(sgVar));
                            }
                        }
                        luckyMoneyVoiceTransLayout.f138942p.c(50L, 50L);
                        luckyMoneyVoiceTransLayout.k(true);
                        if (a3.q()) {
                            ((l50.o) ((m50.i) n0.c(m50.i.class))).getClass();
                            sceneVoiceInputAddrProxy = new v();
                        } else {
                            ((l50.o) ((m50.i) n0.c(m50.i.class))).getClass();
                            sceneVoiceInputAddrProxy = SceneVoiceInputAddrProxy.getInstance();
                        }
                        gw0.d dVar = sceneVoiceInputAddrProxy;
                        luckyMoneyVoiceTransLayout.f138935f = dVar;
                        if (dVar != null) {
                            dVar.init(luckyMoneyVoiceTransLayout.disableTrans, false, 1, 13, new d(luckyMoneyVoiceTransLayout));
                        }
                        gw0.d dVar2 = luckyMoneyVoiceTransLayout.f138935f;
                        if (dVar2 != null) {
                            dVar2.start(str);
                        }
                    }
                } else if (luckyMoneyVoiceTransLayout.getContext() instanceof Activity) {
                    h70.j jVar2 = (h70.j) n0.c(h70.j.class);
                    Context context2 = luckyMoneyVoiceTransLayout.getContext();
                    kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
                    ((g70.f) jVar2).ga((Activity) context2, new String[]{"android.permission.RECORD_AUDIO"}, 80, null, null);
                }
            }
        } else if (action == 1) {
            luckyMoneyVoiceTransLayout.getCurrentState();
            boolean z16 = luckyMoneyVoiceTransLayout.f138958s;
            luckyMoneyVoiceTransLayout.f138958s = false;
            luckyMoneyVoiceTransLayout.d();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceTransLayout$onTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
