package lp3;

import android.content.Context;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.concurrent.atomic.AtomicBoolean;
import rg0.j1;
import tw4.e1;
import wq4.cj0;

/* loaded from: classes14.dex */
public class k implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final u f299111d;

    /* renamed from: e */
    public final Context f299112e;

    /* renamed from: f */
    public r3 f299113f;

    /* renamed from: g */
    public boolean f299114g;

    /* renamed from: h */
    public final int f299115h;

    /* renamed from: i */
    public Runnable f299116i;

    /* renamed from: m */
    public Runnable f299117m;

    /* renamed from: n */
    public final AtomicBoolean f299118n;

    /* renamed from: o */
    public final int f299119o;

    /* renamed from: p */
    public final long f299120p;

    /* renamed from: q */
    public final long f299121q;

    /* renamed from: r */
    public final long f299122r;

    /* renamed from: s */
    public final long f299123s;

    /* renamed from: t */
    public final boolean f299124t;

    public k(Context context, int i16, int i17, long j16, long j17, u uVar) {
        this.f299118n = new AtomicBoolean(false);
        this.f299124t = false;
        this.f299112e = context;
        this.f299111d = uVar;
        this.f299113f = null;
        this.f299115h = i16;
        this.f299119o = i17;
        this.f299121q = j16;
        this.f299120p = j17;
    }

    public final void a() {
        if (this.f299114g) {
            Runnable runnable = this.f299117m;
            if (runnable != null) {
                x3.l(runnable);
            }
            r3 r3Var = this.f299113f;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f299113f = null;
            }
        }
        x3.l(this.f299116i);
        j1.n().f345592b.s(4071, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.CheckFinderManagerSwithFun", "onSceneEnd, errType = " + i16 + ", errCode = " + i17 + "," + str, null);
        if (!(n1Var instanceof x) || n1Var.getType() != 4071) {
            m2.s("MicroMsg.CheckFinderManagerSwithFun", "not expected scene,  type = " + n1Var.getType(), null);
            return;
        }
        a();
        u uVar = this.f299111d;
        Context context = this.f299112e;
        if (i16 == 0 && i17 == 0) {
            cj0 cj0Var = (cj0) ((x) n1Var).f299173e.f66621b.f66604a;
            if (uVar != null) {
                uVar.a(context, true, cj0Var);
                return;
            }
            return;
        }
        if (!x8.K0(str)) {
            e1.r(context, str, "");
        }
        if (uVar != null) {
            uVar.a(context, false, null);
        }
    }

    public k(Context context, int i16, int i17, long j16, long j17, u uVar, boolean z16) {
        this.f299118n = new AtomicBoolean(false);
        this.f299124t = false;
        this.f299112e = context;
        this.f299111d = uVar;
        this.f299113f = null;
        this.f299115h = i16;
        this.f299119o = i17;
        this.f299123s = j16;
        this.f299122r = j17;
        this.f299124t = z16;
    }
}
