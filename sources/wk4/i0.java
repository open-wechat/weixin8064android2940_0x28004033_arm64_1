package wk4;

import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import hu0.c3;
import p53.k1;

/* loaded from: classes7.dex */
public class i0 extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f393200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f393201e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelimage.e0 f393202f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f393203g;

    public i0(g0 g0Var, i8 i8Var, int i16, com.tencent.mm.modelimage.e0 e0Var) {
        this.f393203g = g0Var;
        this.f393200d = i8Var;
        this.f393201e = i16;
        this.f393202f = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8Var = this.f393200d;
        m2.j("MicroMsg.MultiTerminalSyncMgr", "autoDownload image, msgId=%d, totalLen:%d", Long.valueOf(i8Var.getMsgId()), Integer.valueOf(this.f393201e));
        c3.Ma().f265160u.add("image_" + i8Var.getMsgId());
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        c2.ga().c(this.f393202f.f66876a, k1.a(i8Var), 0, Long.valueOf(i8Var.P0()), R.drawable.bgs, new h0(this));
    }
}
