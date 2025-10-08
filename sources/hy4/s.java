package hy4;

import android.os.Bundle;
import android.util.Log;
import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ix4.c0;
import ix4.k0;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import rd5.t0;

/* loaded from: classes7.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final m f265756d;

    /* renamed from: e */
    public final boolean f265757e;

    /* renamed from: f */
    public final o f265758f;

    /* renamed from: g */
    public final AtomicBoolean f265759g;

    /* renamed from: h */
    public final /* synthetic */ u f265760h;

    public s(u uVar, m mVar, boolean z16, o oVar, AtomicBoolean atomicBoolean) {
        this.f265760h = uVar;
        this.f265756d = mVar;
        this.f265757e = z16;
        this.f265758f = oVar;
        this.f265759g = atomicBoolean;
    }

    public int a() {
        m mVar = this.f265756d;
        AtomicBoolean atomicBoolean = this.f265759g;
        u uVar = this.f265760h;
        p pVar = new p(mVar, atomicBoolean, uVar);
        hz4.a aVar = (hz4.a) this.f265758f;
        Bundle bundle = aVar.f265874a;
        pVar.f265744a = bundle;
        fz4.n nVarD = aVar.f265876c.d(aVar.f265875b, bundle, pVar);
        l lVar = uVar.f265768e;
        m mVar2 = this.f265756d;
        t tVar = new t(this, pVar);
        i iVar = (i) lVar;
        iVar.getClass();
        wy4.j jVar = wy4.j.f418170b;
        int iOrdinal = mVar.ordinal();
        int[] iArr = jVar.f418171a;
        if (iOrdinal == 0) {
            iArr[1] = iArr[1] + 1;
        } else if (iOrdinal == 1) {
            iArr[0] = iArr[0] + 1;
        } else if (iOrdinal == 2) {
            iArr[2] = iArr[2] + 1;
        } else if (iOrdinal == 4) {
            Bundle bundle2 = pVar.f265744a;
            if (bundle2 == null || bundle2.getInt("SCENE") != 1) {
                iArr[4] = iArr[4] + 1;
            } else {
                iArr[3] = iArr[3] + 1;
            }
        }
        if (nVarD == null) {
            m2.e("MicroMsg.ChattingLoader.ChattingDataCallbackV2", "[load] null == source!", null);
            tVar.next();
        } else {
            nVarD.b(new f(nVarD, pVar, iVar, mVar2, tVar));
        }
        return pVar.f265747d;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((c0) ((k0) this.f265760h.f265769f.f315255c.a(k0.class))).i0("loadTaskStart", this.f265756d);
        ((LinkedHashMap) qy4.k.f340946a).clear();
        System.currentTimeMillis();
        try {
            a();
        } catch (Throwable th6) {
            m2.n("MicroMsg.ChattingLoader.ListDataLoader", th6, "", new Object[0]);
            ((t0) t0.f344539d).g(new Runnable() { // from class: hy4.s$$a
                @Override // java.lang.Runnable
                public final void run() {
                    ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
                    errorMsgInfoStruct.r(Log.getStackTraceString(th6).replace(",", ";"));
                    errorMsgInfoStruct.s(z.f182620e);
                    errorMsgInfoStruct.f53339e = 1042L;
                    errorMsgInfoStruct.k();
                }
            });
        }
        System.currentTimeMillis();
    }
}
