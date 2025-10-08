package rg3;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import i50.u;
import j50.x;
import java.util.ArrayList;
import java.util.LinkedList;
import r61.i;
import rt.a0;
import wq4.qk0;
import wq4.rk0;
import wq4.sk0;

/* loaded from: classes4.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f345903d;

    /* renamed from: e, reason: collision with root package name */
    public final o f345904e;

    /* renamed from: f, reason: collision with root package name */
    public final int f345905f;

    public a(int i16, String str, String str2, float f16, float f17, int i17, int i18, String str3, String str4) {
        l lVar = new l();
        lVar.f66574a = new qk0();
        lVar.f66575b = new rk0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmfacingcreatechatroom";
        lVar.f66577d = i.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f345904e = oVarA;
        qk0 qk0Var = (qk0) oVarA.f66620a.f66594a;
        this.f345905f = i16;
        qk0Var.f408345d = i16;
        qk0Var.f408346e = str;
        qk0Var.f408353o = str2;
        qk0Var.f408347f = f17;
        qk0Var.f408348g = f16;
        qk0Var.f408349h = i17;
        if (!x8.K0(str3)) {
            qk0Var.f408350i = str3;
        }
        if (!x8.K0(str4)) {
            qk0Var.f408351m = str4;
        }
        qk0Var.f408352n = i18;
        ((u) ((x) n0.c(x.class))).aa(TXLiveConstants.PLAY_EVT_PLAY_LOADING, f17, f16, i17);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f345903d = u0Var;
        return dispatch(sVar, this.f345904e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return i.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        rk0 rk0Var;
        LinkedList linkedList;
        if (this.f345905f == 0 && (rk0Var = (rk0) this.f345904e.f66621b.f66604a) != null && (linkedList = rk0Var.f409111f) != null) {
            System.currentTimeMillis();
            int size = linkedList.size();
            ArrayList arrayList = new ArrayList();
            for (int i19 = 0; i19 < size; i19++) {
                sk0 sk0Var = (sk0) linkedList.get(i19);
                q0 q0Var = new q0();
                if (x8.K0(sk0Var.f409943d)) {
                    q0Var.f66410a = sk0Var.f409944e;
                } else {
                    q0Var.f66410a = sk0Var.f409943d;
                }
                q0Var.f66413d = sk0Var.f409946g;
                q0Var.f66415f = 1;
                arrayList.add(q0Var);
            }
            ((w) ((a0) n0.c(a0.class))).getClass();
            b1.ma().e0(arrayList);
            System.currentTimeMillis();
        }
        this.f345903d.onSceneEnd(i17, i18, str, this);
    }
}
