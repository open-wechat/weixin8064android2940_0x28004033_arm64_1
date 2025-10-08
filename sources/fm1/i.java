package fm1;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import rg0.j1;
import wq4.zq;

/* loaded from: classes13.dex */
public class i implements com.tencent.mm.modelbase.u0, e0, cm1.l {

    /* renamed from: d */
    public WeakReference f231683d;

    /* renamed from: e */
    public List f231684e = new ArrayList();

    /* renamed from: f */
    public HashMap f231685f = new HashMap();

    /* renamed from: g */
    public final HashMap f231686g = new HashMap();

    /* renamed from: h */
    public final HashMap f231687h = new HashMap();

    /* renamed from: i */
    public cm1.j f231688i = null;

    /* renamed from: m */
    public boolean f231689m = false;

    /* renamed from: n */
    public String f231690n;

    @Override // fm1.e0
    public void S4(gm1.k kVar) {
        String str;
        String str2;
        m2.j("MicroMsg.CardConsumedMgr", "onChange()", null);
        m2.j("MicroMsg.CardConsumedMgr", "card msg card id is " + kVar.field_card_id, null);
        if (this.f231688i == null) {
            m2.e("MicroMsg.CardConsumedMgr", "onChange(), do nothing, mCardInfo == null", null);
            a();
            return;
        }
        m2.j("MicroMsg.CardConsumedMgr", "card msg card id is " + kVar.field_card_id, null);
        if (this.f231688i.z() && (str2 = kVar.field_card_id) != null && str2.equals(this.f231688i.g()) && kVar.A1 == 3) {
            m2.j("MicroMsg.CardConsumedMgr", "it is card type, don't do NetSceneGetShareCardConsumedInfo! finish UI", null);
            a();
            return;
        }
        if (!this.f231688i.i()) {
            m2.j("MicroMsg.CardConsumedMgr", "it is not card type, don't update share card data!", null);
            a();
            return;
        }
        if (kVar.A1 == 3 || !((str = kVar.field_card_id) == null || !str.equals(this.f231688i.g()) || TextUtils.isEmpty(kVar.field_consumed_box_id))) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("MicroMsg.CardConsumedMgr", "consumed share card msg,  update share card data!", null);
            String str3 = kVar.field_card_id;
            if (str3 != null && str3.equals(this.f231688i.g())) {
                ShareCardInfo shareCardInfoX0 = gm1.t0.Sa().x0(this.f231688i.g());
                if (shareCardInfoX0 != null && shareCardInfoX0.q0() != null) {
                    int i16 = this.f231688i.q0().f416314d;
                    int i17 = shareCardInfoX0.q0().f416314d;
                    int i18 = ((ShareCardInfo) this.f231688i).field_status;
                    if (shareCardInfoX0.q0().f416314d != i16) {
                        c();
                    } else if (i16 != 1) {
                        m2.j("MicroMsg.CardConsumedMgr", "share card oldState status is " + i16, null);
                        zq zqVarQ0 = this.f231688i.q0();
                        zqVarQ0.f416314d = 1;
                        cm1.j jVar = this.f231688i;
                        ((ShareCardInfo) jVar).field_status = 1;
                        jVar.s0(zqVarQ0);
                        um1.a0.M(this.f231688i);
                    }
                }
            } else if (kVar.field_card_id != null) {
                ShareCardInfo shareCardInfoX02 = gm1.t0.Sa().x0(kVar.field_card_id);
                if (shareCardInfoX02 == null || shareCardInfoX02.q0() == null) {
                    m2.s("MicroMsg.CardConsumedMgr", "tempCard is null", null);
                } else {
                    int i19 = shareCardInfoX02.q0().f416314d;
                    if (shareCardInfoX02.q0().f416314d != 1) {
                        zq zqVarQ02 = shareCardInfoX02.q0();
                        zqVarQ02.f416314d = 1;
                        shareCardInfoX02.field_status = 1;
                        shareCardInfoX02.s0(zqVarQ02);
                        um1.a0.M(shareCardInfoX02);
                    }
                }
            }
            b(this.f231688i);
            HashMap map = this.f231686g;
            Boolean bool = (Boolean) map.get(this.f231688i.g());
            if (bool == null || !bool.booleanValue()) {
                Context context = (Context) this.f231683d.get();
                m2.j("MicroMsg.CardConsumedMgr", "consume share card, card id is " + this.f231688i.g(), null);
                nm1.f.p(context, this.f231688i);
                map.put(this.f231688i.g(), Boolean.TRUE);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                IDKey iDKey = new IDKey();
                iDKey.SetID(281);
                iDKey.SetKey(30);
                iDKey.SetValue(1L);
                IDKey iDKey2 = new IDKey();
                iDKey2.SetID(281);
                iDKey2.SetKey(31);
                iDKey2.SetValue((int) (jCurrentTimeMillis2 - jCurrentTimeMillis));
                arrayList.add(iDKey);
                arrayList.add(iDKey2);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, true, false);
            } else {
                m2.j("MicroMsg.CardConsumedMgr", "consumed:" + bool.booleanValue(), null);
            }
            d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x006d  */
    @Override // cm1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void X0() {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fm1.i.X0():void");
    }

    public final void a() {
        h hVar;
        m2.j("MicroMsg.CardConsumedMgr", "doFinishUI()", null);
        if (this.f231684e == null) {
            return;
        }
        for (int i16 = 0; i16 < ((ArrayList) this.f231684e).size(); i16++) {
            WeakReference weakReference = (WeakReference) ((ArrayList) this.f231684e).get(i16);
            if (weakReference != null && (hVar = (h) weakReference.get()) != null) {
                hVar.z4();
            }
        }
    }

    public final void b(cm1.j jVar) {
        h hVar;
        m2.j("MicroMsg.CardConsumedMgr", "doUpdateCardInfo()", null);
        if (this.f231684e == null) {
            return;
        }
        for (int i16 = 0; i16 < ((ArrayList) this.f231684e).size(); i16++) {
            WeakReference weakReference = (WeakReference) ((ArrayList) this.f231684e).get(i16);
            if (weakReference != null && (hVar = (h) weakReference.get()) != null) {
                hVar.L4(jVar);
            }
        }
    }

    public final void c() {
        h hVar;
        m2.j("MicroMsg.CardConsumedMgr", "doVibrate()", null);
        if (this.f231684e == null) {
            return;
        }
        for (int i16 = 0; i16 < ((ArrayList) this.f231684e).size(); i16++) {
            WeakReference weakReference = (WeakReference) ((ArrayList) this.f231684e).get(i16);
            if (weakReference != null && (hVar = (h) weakReference.get()) != null) {
                hVar.t3();
            }
        }
    }

    public final void d() {
        m2.j("MicroMsg.CardConsumedMgr", "needDoConsumedInfo(), need to do NetSceneGetShareCardConsumedInfo. ", null);
        synchronized (this) {
            if (this.f231689m) {
                m2.j("MicroMsg.CardConsumedMgr", "isDoingConsumedInfo is true, is doing NetSceneGetShareCardConsumedInfo. return", null);
                return;
            }
            m2.j("MicroMsg.CardConsumedMgr", "isDoingConsumedInfo is false, do NetSceneGetShareCardConsumedInfo. ", null);
            this.f231689m = true;
            j1.n().f345592b.g(new om1.c(this.f231688i.g(), 20, "", ""));
        }
    }

    public void e(h hVar, boolean z16) {
        if (this.f231685f == null) {
            this.f231685f = new HashMap();
        }
        this.f231685f.put(hVar, Boolean.valueOf(z16));
    }

    public void f(h hVar) {
        h hVar2;
        if (this.f231684e == null || hVar == null) {
            return;
        }
        for (int i16 = 0; i16 < this.f231684e.size(); i16++) {
            WeakReference weakReference = (WeakReference) this.f231684e.get(i16);
            if (weakReference != null && (hVar2 = (h) weakReference.get()) != null && hVar2.equals(hVar)) {
                this.f231684e.remove(weakReference);
                return;
            }
        }
    }

    @Override // fm1.e0
    public void onChange() {
        c();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.CardConsumedMgr", "onSceneEnd, errType = " + i16 + " errCode = " + i17, null);
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof om1.c) {
                this.f231689m = false;
                m2.e("MicroMsg.CardConsumedMgr", "do NetSceneGetShareCardConsumedInfo failed! finish UI!", null);
                a();
                return;
            }
            return;
        }
        if (n1Var instanceof om1.c) {
            om1.c cVar = (om1.c) n1Var;
            if (TextUtils.isEmpty(cVar.f320851f)) {
                m2.e("MicroMsg.CardConsumedMgr", "consumed return json is empty!", null);
            } else {
                String str2 = cVar.f320851f;
                m2.j("MicroMsg.CardConsumedMgr", "startConsumedSuccUI()", null);
                if (this.f231684e != null) {
                    boolean z16 = false;
                    for (int i18 = 0; i18 < ((ArrayList) this.f231684e).size(); i18++) {
                        WeakReference weakReference = (WeakReference) ((ArrayList) this.f231684e).get(i18);
                        if (weakReference != null) {
                            h hVar = (h) weakReference.get();
                            Boolean bool = (Boolean) this.f231685f.get(hVar);
                            if (hVar != null && bool != null && bool.booleanValue()) {
                                hVar.o5(str2);
                                z16 = true;
                            }
                        }
                    }
                    Boolean bool2 = (Boolean) this.f231686g.get(this.f231688i.g());
                    if (z16) {
                        m2.j("MicroMsg.CardConsumedMgr", "onStartConsumedSuccUI is handled!", null);
                        this.f231690n = "";
                    } else if (bool2 != null && bool2.booleanValue()) {
                        m2.j("MicroMsg.CardConsumedMgr", "add to launch pending list!", null);
                        this.f231690n = str2;
                        this.f231687h.put(this.f231688i.g(), Boolean.TRUE);
                    }
                }
            }
            this.f231689m = false;
            m2.e("MicroMsg.CardConsumedMgr", "do NetSceneGetShareCardConsumedInfo ok! finish UI!", null);
            a();
        }
    }
}
