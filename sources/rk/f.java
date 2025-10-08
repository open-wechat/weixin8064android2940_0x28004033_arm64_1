package rk;

import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.g0;
import java.util.ArrayList;
import ok.q;
import v93.p;

/* loaded from: classes13.dex */
public class f implements q {

    /* renamed from: a */
    public final /* synthetic */ h f346686a;

    public f(h hVar) {
        this.f346686a = hVar;
    }

    public void a(AudioPlayerEvent audioPlayerEvent) {
        long jC;
        int i16 = audioPlayerEvent.f51336g.f212877a;
        if (!(i16 == 12 || i16 == 11 || i16 == 10 || i16 == 6)) {
            if (this.f346686a.f346704p.containsKey(audioPlayerEvent.f51336g.f212879c)) {
                i iVar = (i) this.f346686a.f346704p.get(audioPlayerEvent.f51336g.f212879c);
                if (iVar != null && iVar.a(Integer.valueOf(i16))) {
                    int i17 = uk.b.f373543a;
                    m2.e("MicroMsg.Mix.AudioMixPlayerImpl", "don't callback again", null);
                    return;
                }
                if (iVar != null) {
                    Integer numValueOf = Integer.valueOf(i16);
                    synchronized (iVar) {
                        Object obj = iVar.f346715a;
                        iVar.f346715a = numValueOf;
                        String str = obj.toString() + " -> " + iVar.f346715a.toString();
                        int i18 = uk.b.f373543a;
                        m2.j("StateRunner", str, null);
                    }
                    this.f346686a.f346704p.put(audioPlayerEvent.f51336g.f212879c, iVar);
                }
            } else {
                synchronized (this.f346686a.f346695g) {
                    this.f346686a.f346704p.put(audioPlayerEvent.f51336g.f212879c, new i(Integer.valueOf(i16)));
                }
            }
        }
        if (this.f346686a.f346698j == null) {
            return;
        }
        g0 g0Var = audioPlayerEvent.f51336g;
        Object[] objArr = {g0Var.f212879c, g0Var.f212880d};
        int i19 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "onEventChange audioId:%s, state:%s", objArr);
        if (i16 == 9) {
            ((p) this.f346686a.f346698j).getClass();
            audioPlayerEvent.b(Looper.getMainLooper());
            return;
        }
        if (i16 == 7) {
            v93.i iVar2 = ((p) this.f346686a.f346698j).f380422a;
            if (!iVar2.f380399k.contains(audioPlayerEvent.f51336g.f212879c)) {
                audioPlayerEvent.b(Looper.getMainLooper());
            }
            iVar2.f380399k.remove(audioPlayerEvent.f51336g.f212879c);
            return;
        }
        if (i16 == 0) {
            ((p) this.f346686a.f346698j).getClass();
            audioPlayerEvent.b(Looper.getMainLooper());
            return;
        }
        if (i16 == 1) {
            ((p) this.f346686a.f346698j).getClass();
            audioPlayerEvent.b(Looper.getMainLooper());
            return;
        }
        if (i16 == 2) {
            ((p) this.f346686a.f346698j).getClass();
            audioPlayerEvent.b(Looper.getMainLooper());
            return;
        }
        if (i16 == 3) {
            this.f346686a.f346703o.put(audioPlayerEvent.f51336g.f212879c, Boolean.FALSE);
            p pVar = (p) this.f346686a.f346698j;
            pVar.getClass();
            audioPlayerEvent.b(Looper.getMainLooper());
            v93.i.b(pVar.f380422a, audioPlayerEvent.f51336g.f212879c);
            return;
        }
        if (i16 == 5) {
            this.f346686a.f346703o.put(audioPlayerEvent.f51336g.f212879c, Boolean.FALSE);
            ((p) this.f346686a.f346698j).getClass();
            audioPlayerEvent.b(Looper.getMainLooper());
            return;
        }
        if (i16 == 4) {
            this.f346686a.f346703o.put(audioPlayerEvent.f51336g.f212879c, Boolean.FALSE);
            p pVar2 = (p) this.f346686a.f346698j;
            pVar2.getClass();
            int i26 = audioPlayerEvent.f51336g.f212882f;
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "onError errCode:%d", Integer.valueOf(i26));
            if (i26 == 709 || i26 == 702 || i26 == 703 || i26 == 705 || i26 == 706) {
                m2.e("MicroMsg.Audio.AudioPlayerMgr", "decode mix cache errors, don't callback to JS", null);
            } else {
                audioPlayerEvent.b(Looper.getMainLooper());
            }
            v93.i iVar3 = pVar2.f380422a;
            w93.i iVar4 = iVar3.f380409u;
            g0 g0Var2 = audioPlayerEvent.f51336g;
            if (iVar4 != null) {
                yt0.b bVar = (yt0.b) iVar3.f380397i.get(g0Var2.f212879c);
                if (bVar == null) {
                    return;
                }
                w93.i iVar5 = iVar3.f380409u;
                int i27 = g0Var2.f212882f;
                ((w93.h) iVar5).getClass();
                IDKey iDKey = new IDKey();
                iDKey.SetID(j31.e.CTRL_INDEX);
                iDKey.SetKey(91);
                iDKey.SetValue(1L);
                IDKey iDKey2 = new IDKey();
                iDKey2.SetID(j31.e.CTRL_INDEX);
                iDKey2.SetKey(w93.a.a(i27));
                iDKey2.SetValue(1L);
                ArrayList arrayList = new ArrayList();
                arrayList.add(iDKey);
                arrayList.add(iDKey2);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, true, false);
                w93.a.b(arrayList);
                if (!iVar3.B.e(bVar.f439315c)) {
                    if (iVar3.A.containsKey(bVar.f439315c)) {
                        iVar3.A.put(bVar.f439315c, Integer.valueOf(((Integer) iVar3.A.get(bVar.f439315c)).intValue() + 1));
                    } else {
                        iVar3.A.put(bVar.f439315c, 1);
                    }
                }
            }
            v93.i.b(iVar3, g0Var2.f212879c);
            return;
        }
        if (i16 == 10) {
            ((p) this.f346686a.f346698j).getClass();
            audioPlayerEvent.b(Looper.getMainLooper());
            return;
        }
        if (i16 == 6) {
            ((p) this.f346686a.f346698j).getClass();
            audioPlayerEvent.b(Looper.getMainLooper());
            return;
        }
        if (i16 != 11) {
            if (i16 == 12) {
                this.f346686a.f346698j.getClass();
                return;
            } else {
                if (i16 == 13) {
                    p pVar3 = (p) this.f346686a.f346698j;
                    pVar3.getClass();
                    v93.i.b(pVar3.f380422a, audioPlayerEvent.f51336g.f212879c);
                    return;
                }
                return;
            }
        }
        p pVar4 = (p) this.f346686a.f346698j;
        v93.i iVar6 = pVar4.f380422a;
        if (iVar6.f380409u == null) {
            audioPlayerEvent.b(Looper.getMainLooper());
        } else {
            yt0.b bVar2 = (yt0.b) iVar6.f380397i.get(audioPlayerEvent.f51336g.f212879c);
            if (bVar2 != null) {
                long j16 = bVar2.f439329q;
                if (j16 > 1000000) {
                    m2.e("MicroMsg.Audio.AudioPlayerMgr", "onRealPlay: %s, invokeCallTime:%d", bVar2.f439313a, Long.valueOf(j16));
                }
                String str2 = audioPlayerEvent.f51336g.f212884h;
                if (TextUtils.isEmpty(str2)) {
                    str2 = bVar2.f439314b;
                }
                String str3 = str2;
                w93.i iVar7 = pVar4.f380422a.f380409u;
                String str4 = bVar2.f439313a;
                long jCurrentTimeMillis = System.currentTimeMillis() - bVar2.f439327o;
                long j17 = bVar2.f439328p;
                long j18 = bVar2.f439329q;
                String str5 = bVar2.f439315c;
                long jD = pVar4.f380422a.B.f346676a.d(bVar2.f439313a);
                long j19 = bVar2.f439336x;
                c cVar = pVar4.f380422a.B;
                String str6 = bVar2.f439315c;
                cVar.getClass();
                lk.j jVarA = lk.j.a();
                synchronized (jVarA.f298526c) {
                    if (jVarA.f298524a.contains(str6)) {
                        kk.d dVar = (kk.d) jVarA.f298525b.get(str6);
                        if (dVar != null && dVar.f290806b) {
                            jC = dVar.c();
                        }
                    }
                    jC = 0;
                }
                ((w93.h) iVar7).E(str4, str3, jCurrentTimeMillis, j17, j18, false, str5, jD, j19, jC);
                if (pVar4.f380422a.A.containsKey(bVar2.f439315c)) {
                    pVar4.f380422a.A.remove(bVar2.f439315c);
                }
                audioPlayerEvent.b(Looper.getMainLooper());
            }
        }
    }
}
