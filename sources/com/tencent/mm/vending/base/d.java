package com.tencent.mm.vending.base;

import android.content.res.Resources;
import android.os.Handler;
import com.tencent.mm.plugin.sns.model.b7;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.n2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import pw3.x0;
import wq4.mv5;
import wq4.sy5;

/* loaded from: classes4.dex */
public abstract class d extends Vending {

    /* renamed from: d, reason: collision with root package name */
    public int f199332d = 5;

    /* renamed from: e, reason: collision with root package name */
    public int f199333e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final c f199334f = new c(null);

    public Object a(int i16) {
        if (this.f199333e != 0) {
            return super.get(Integer.valueOf(i16));
        }
        d65.b.a("Vending.ForwardVending", "mCount is 0, why call get()?", new Object[0]);
        return null;
    }

    public final void b(int i16, int i17) {
        int[] iArrA;
        boolean z16 = i16 >= i17;
        int iMin = Math.min(i16, i17);
        int iMax = Math.max(i16, i17);
        synchronized (this.f199334f) {
            iArrA = this.f199334f.a(iMin, iMax);
        }
        if (iArrA == null) {
            return;
        }
        int length = z16 ? iArrA.length - 2 : 0;
        while (true) {
            if (z16) {
                if (length < 0) {
                    return;
                }
            } else if (length >= iArrA.length) {
                return;
            }
            int i18 = iArrA[length];
            int i19 = iArrA[length + 1];
            int iAbs = Math.abs(i18 - i19);
            for (int i26 = 0; i26 <= iAbs; i26++) {
                int i27 = z16 ? i19 - i26 : i18 + i26;
                u loader = getLoader();
                Integer numValueOf = Integer.valueOf(i27);
                if (!loader.f199350c.get()) {
                    synchronized (loader.f199351d) {
                        t tVar = (t) loader.f199348a.get(numValueOf);
                        if (tVar == null || tVar == t.NIL) {
                            loader.f199348a.put(numValueOf, t.PENDING);
                            Handler handler = loader.f199352e;
                            handler.sendMessage(handler.obtainMessage(0, numValueOf));
                        }
                    }
                }
            }
            length = z16 ? length - 2 : length + 2;
        }
    }

    @Override // com.tencent.mm.vending.base.Vending
    public boolean invalidIndex(Object obj) {
        return ((Integer) obj).intValue() < 0;
    }

    @Override // com.tencent.mm.vending.base.Vending
    public void loaderClear() {
        synchronized (this.f199334f) {
            c cVar = this.f199334f;
            cVar.f199329a = -1;
            cVar.f199330b = -1;
            cVar.f199331c = false;
        }
    }

    @Override // com.tencent.mm.vending.base.Vending
    public void requestIndexImpl(x xVar, Object obj) {
        Integer num = (Integer) obj;
        int i16 = this.f199333e;
        if (i16 > 0) {
            int i17 = i16 - 1;
            b(Math.min(i17, num.intValue()), Math.min(i17, num.intValue() + this.f199332d));
            b(Math.max(Math.min(0, num.intValue()), num.intValue()), Math.max(Math.min(0, num.intValue()), num.intValue() - this.f199332d));
        }
    }

    @Override // com.tencent.mm.vending.base.Vending
    public Object resolveAsynchronous(Object obj) throws Resources.NotFoundException {
        vs vsVar;
        SnsInfo snsInfo;
        sy5 sy5Var;
        int iIntValue = ((Integer) obj).intValue();
        hy3.a aVar = (hy3.a) this;
        SnsMethodCalculate.markStartTimeMs("resolveAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        SnsMethodCalculate.markStartTimeMs("resolveAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        if (iIntValue < 0) {
            SnsMethodCalculate.markEndTimeMs("resolveAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
            vsVar = null;
        } else {
            m2.j("MicroMsg.SnsTimeLineVendingSide", "resolveAsynchronous %s", Integer.valueOf(iIntValue));
            System.currentTimeMillis();
            SnsInfo snsInfo2 = (SnsInfo) aVar.g(iIntValue);
            if (snsInfo2 != null) {
                b7 b7VarNc = l4.Nc();
                long j16 = snsInfo2.field_snsId;
                b7VarNc.getClass();
                SnsMethodCalculate.markStartTimeMs("addCursorCacheSnsId", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                if (b7VarNc.f154294b) {
                    ((HashMap) b7VarNc.f154304l).put(Long.valueOf(j16), Integer.valueOf(iIntValue));
                }
                SnsMethodCalculate.markEndTimeMs("addCursorCacheSnsId", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
            }
            if (snsInfo2 != null) {
                SnsMethodCalculate.markStartTimeMs("matchKeywords", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                tw3.m.d(snsInfo2.getTimeLine().ContentDesc);
                SnsMethodCalculate.markEndTimeMs("matchKeywords", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
            }
            SnsObject snsObjectE = s5.e(snsInfo2);
            if (snsObjectE != null) {
                SnsMethodCalculate.markStartTimeMs("matchComment", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                Iterator<mv5> it = snsObjectE.CommentUserList.iterator();
                while (it.hasNext()) {
                    tw3.m.d(it.next().f405208h);
                }
                SnsMethodCalculate.markEndTimeMs("matchComment", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
            }
            vs vsVarC0 = x0.C0(snsInfo2, snsObjectE, aVar.f265695p, aVar.f265694o, iIntValue < aVar.f265694o.g(), aVar.f265698s, aVar.f265697r, aVar.B, aVar.C, aVar.D);
            n2 n2Var = vsVarC0.f160845b0;
            if (n2Var != null && (sy5Var = vsVarC0.f160847c0) != null) {
                l0.f155111l0.a(n2Var, sy5Var, vsVarC0.f160870x);
            }
            if (iIntValue == aVar.f199333e - 1 && (snsInfo = vsVarC0.f160842a) != null) {
                l0 l0Var = l0.f155111l0;
                x0.V(snsInfo);
                l0Var.getClass();
                l0Var.f155127h = vsVarC0.f160842a.getCreateTime();
            }
            System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("resolveAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
            vsVar = vsVarC0;
        }
        SnsMethodCalculate.markEndTimeMs("resolveAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        return vsVar;
    }

    @Override // com.tencent.mm.vending.base.Vending
    public void synchronizing(int i16, Object obj) {
        x55.c cVar = (x55.c) this;
        if (cVar.f420910n < 0) {
            cVar.f420910n = cVar.e().getCount();
        }
        int i17 = cVar.f420910n;
        this.f199333e = i17;
        d65.b.b("Vending.ForwardVending", "the count %s", Integer.valueOf(i17));
    }
}
