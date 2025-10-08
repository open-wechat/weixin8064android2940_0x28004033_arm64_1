package i23;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearSendUIV2;
import com.tencent.mm.plugin.luckymoney.ui.sg;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceInputLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import ph5.n0;
import ph5.z;
import rd5.t0;
import rd5.u0;

/* loaded from: classes10.dex */
public final class d implements gw0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyVoiceInputLayout f266354a;

    public d(LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout) {
        this.f266354a = luckyMoneyVoiceInputLayout;
    }

    @Override // gw0.b
    public void a(String[] lst, List voiceIdSet) throws IOException {
        kotlin.jvm.internal.o.g(lst, "lst");
        kotlin.jvm.internal.o.g(voiceIdSet, "voiceIdSet");
        LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout = this.f266354a;
        if (luckyMoneyVoiceInputLayout.getVoiceDetectListener() != null) {
            n0.e0(voiceIdSet, "|", null, null, 0, null, null, 62, null);
            z.Y(lst, "|", null, null, 0, null, null, 62, null);
        }
        luckyMoneyVoiceInputLayout.f138940n.removeMessages(0);
        luckyMoneyVoiceInputLayout.f138940n.sendEmptyMessageDelayed(0, luckyMoneyVoiceInputLayout.f138938i);
    }

    @Override // gw0.b
    public void b(List list) {
        a voiceDetectListener = this.f266354a.getVoiceDetectListener();
        if (voiceDetectListener != null) {
            o oVar = (o) voiceDetectListener;
            if (list == null || !(!list.isEmpty())) {
                return;
            }
            StringBuilder sb6 = new StringBuilder();
            Iterator it = list.iterator();
            int i16 = 0;
            while (true) {
                String str = "";
                if (!it.hasNext()) {
                    break;
                }
                int i17 = i16 + 1;
                gw0.c cVar = (gw0.c) it.next();
                if (i16 != 0) {
                    str = "|";
                }
                sb6.append(str);
                sb6.append(cVar.f256472b + '-' + cVar.f256471a);
                i16 = i17;
            }
            m2.j("MicroMsg.LuckyMoneyVoiceTransLayout", "onDetectedKeyword, " + ((Object) sb6), null);
            n voiceListener = oVar.f266366a.getVoiceListener();
            if (voiceListener != null) {
                sg sgVar = (sg) voiceListener;
                LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = sgVar.f138808a;
                luckyMoneyNewYearSendUIV2.f137754q2 = list;
                if (luckyMoneyNewYearSendUIV2.f137757r2 == -1 || list.size() <= sgVar.f138808a.f137757r2) {
                    return;
                }
                m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onDetectKeywords size:%s index:%s words:%s", Integer.valueOf(list.size()), Integer.valueOf(sgVar.f138808a.f137757r2), h23.e.f258459q.a(sgVar.f138808a.f137754q2, 0));
                LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV22 = sgVar.f138808a;
                List list2 = luckyMoneyNewYearSendUIV22.f137754q2;
                List newWords = list2.subList(luckyMoneyNewYearSendUIV22.f137757r2, list2.size());
                LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV23 = sgVar.f138808a;
                luckyMoneyNewYearSendUIV23.f137757r2 = luckyMoneyNewYearSendUIV23.f137754q2.size();
                h23.e eVar = sgVar.f138808a.T;
                eVar.getClass();
                kotlin.jvm.internal.o.g(newWords, "newWords");
                try {
                    List<gw0.c> listQ0 = n0.Q0(newWords);
                    eVar.f258473k = true;
                    for (gw0.c cVar2 : listQ0) {
                        long j16 = eVar.f258471i;
                        boolean z16 = x8.f182599a;
                        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
                        long j17 = eVar.f258465c;
                        if (jCurrentTimeMillis > j17) {
                            String keyword = cVar2.f256471a;
                            kotlin.jvm.internal.o.f(keyword, "keyword");
                            eVar.d(keyword);
                        } else {
                            long j18 = j17 - jCurrentTimeMillis;
                            eVar.f258471i += j17;
                            String str2 = cVar2.f256471a;
                            u0 u0Var = t0.f344539d;
                            h23.c cVar3 = new h23.c(eVar, str2);
                            t0 t0Var = (t0) u0Var;
                            t0Var.getClass();
                            t0Var.z(cVar3, j18, false);
                        }
                    }
                } catch (Throwable th6) {
                    m2.n("MicroMsg.LuckyMoneyKeywordTextHelper", th6, "", new Object[0]);
                }
            }
        }
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) {
        LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout = this.f266354a;
        luckyMoneyVoiceInputLayout.f138940n.removeMessages(0);
        luckyMoneyVoiceInputLayout.f138940n.removeMessages(1);
        a voiceDetectListener = luckyMoneyVoiceInputLayout.getVoiceDetectListener();
        if (voiceDetectListener != null) {
            m2.j("MicroMsg.LuckyMoneyVoiceTransLayout", "onDetectFinish", null);
            n voiceListener = ((o) voiceDetectListener).f266366a.getVoiceListener();
            if (voiceListener != null) {
                m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onDetectTransFinish", null);
                LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = ((sg) voiceListener).f138808a;
                List list = luckyMoneyNewYearSendUIV2.f137754q2;
                if (list != null && list.size() > 0) {
                    h23.e eVar = luckyMoneyNewYearSendUIV2.T;
                    List keywords = luckyMoneyNewYearSendUIV2.f137754q2;
                    eVar.getClass();
                    kotlin.jvm.internal.o.g(keywords, "keywords");
                    List list2 = eVar.f258468f;
                    if (list2 == null || list2.size() <= 0) {
                        eVar.c(keywords);
                    } else {
                        int size = keywords.size();
                        List list3 = eVar.f258468f;
                        kotlin.jvm.internal.o.d(list3);
                        if (size > list3.size()) {
                            eVar.f258468f = keywords;
                        }
                    }
                }
            }
        }
        if (luckyMoneyVoiceInputLayout.currentState == 1) {
            return;
        }
        luckyMoneyVoiceInputLayout.currentState = 1;
        luckyMoneyVoiceInputLayout.j();
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout = this.f266354a;
        luckyMoneyVoiceInputLayout.f138940n.removeMessages(0);
        luckyMoneyVoiceInputLayout.f138940n.removeMessages(1);
        Message message = new Message();
        Bundle bundle = new Bundle();
        bundle.putInt("localCode", i16);
        bundle.putInt("errType", i17);
        bundle.putInt("errCode", i18);
        message.setData(bundle);
        message.what = 1;
        luckyMoneyVoiceInputLayout.f138941o.sendMessage(message);
    }

    @Override // gw0.b
    public void g() {
        LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout = this.f266354a;
        luckyMoneyVoiceInputLayout.getCurrentState();
        luckyMoneyVoiceInputLayout.f138942p.d();
        luckyMoneyVoiceInputLayout.f138941o.sendEmptyMessage(0);
    }
}
