package ko1;

import android.app.ProgressDialog;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingOldUI;
import com.tencent.mm.vfs.w6;
import nt0.n9;
import nt0.p9;
import tw4.u7;

/* loaded from: classes7.dex */
public class r4 implements jo1.k, p9, n9 {

    /* renamed from: f, reason: collision with root package name */
    public final long f292413f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f292414g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f292415h;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f292417m;

    /* renamed from: n, reason: collision with root package name */
    public volatile int f292418n;

    /* renamed from: o, reason: collision with root package name */
    public volatile int f292419o;

    /* renamed from: p, reason: collision with root package name */
    public final int f292420p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f292421q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ CleanChattingOldUI f292422r;

    /* renamed from: d, reason: collision with root package name */
    public volatile int f292411d = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public volatile long f292412e = -1;

    /* renamed from: i, reason: collision with root package name */
    public final long f292416i = System.currentTimeMillis();

    public r4(CleanChattingOldUI cleanChattingOldUI, long j16, boolean z16, boolean z17, int i16, boolean z18) {
        this.f292422r = cleanChattingOldUI;
        this.f292413f = j16;
        this.f292414g = z16;
        this.f292415h = z17;
        this.f292420p = i16;
        this.f292417m = z18;
    }

    @Override // jo1.k
    public void D2(int i16, int i17) {
        this.f292418n = i16;
        ((rd5.t0) rd5.t0.f344539d).B(new r4$$b(this));
    }

    @Override // jo1.k
    public void W4() {
    }

    @Override // nt0.n9
    public boolean a() {
        return false;
    }

    @Override // nt0.p9
    public void b(int i16, int i17) {
        this.f292419o = i16;
        ((rd5.t0) rd5.t0.f344539d).B(new r4$$b(this));
    }

    @Override // nt0.n9
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingUI", "Triggered async delete messages", null);
        this.f292411d = -1;
        if (this.f292412e >= 0) {
            e();
        }
    }

    @Override // nt0.p9
    public void d(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingUI", "Done delete messages, cancelled: " + z16 + ", count: " + i16, null);
        if (!z16) {
            io1.l1.f271585d.a();
        }
        this.f292421q = z16 | this.f292421q;
        this.f292411d = i16;
        if (this.f292412e >= 0) {
            e();
        }
    }

    public final void e() {
        CleanChattingOldUI cleanChattingOldUI = this.f292422r;
        cleanChattingOldUI.A += this.f292413f;
        ho1.j0 j0Var = ho1.k0.f263672p;
        ((n4$$r) cleanChattingOldUI.B).run();
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: ko1.r4$$a
            @Override // java.lang.Runnable
            public final void run() {
                r4 r4Var = this.f292423d;
                CleanChattingOldUI cleanChattingOldUI2 = r4Var.f292422r;
                ProgressDialog progressDialog = cleanChattingOldUI2.f90353q;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                }
                u7.h(cleanChattingOldUI2, r4Var.f292421q ? cleanChattingOldUI2.getString(R.string.a_3) : cleanChattingOldUI2.getString(R.string.b8q, ho1.l0.b(r4Var.f292413f)));
                cleanChattingOldUI2.setResult(-1, new Intent().putExtra("tds", cleanChattingOldUI2.A));
            }
        });
        long j16 = this.f292422r.f90361y ? this.f292422r.f90357u == -2 ? 0L : this.f292422r.f90357u == -1 ? -2L : this.f292422r.f90357u / 86400000 : -1L;
        if (this.f292421q) {
            vl1.x.q(13, System.currentTimeMillis() - this.f292416i, Long.valueOf(this.f292411d));
        } else {
            int i16 = this.f292414g ? 6 : 7;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f292416i;
            Long[] lArr = new Long[6];
            lArr[0] = Long.valueOf(this.f292413f);
            lArr[1] = Long.valueOf(this.f292415h ? 1L : 0L);
            lArr[2] = Long.valueOf(this.f292422r.f90360x ? this.f292422r.f90356t : -1);
            lArr[3] = Long.valueOf(j16);
            lArr[4] = Long.valueOf(this.f292422r.f90362z ? this.f292422r.f90359w : -1);
            lArr[5] = Long.valueOf(this.f292411d);
            vl1.x.q(i16, jCurrentTimeMillis, lArr);
        }
        vl1.x.f384288j = true;
    }

    @Override // jo1.k
    public void e6(boolean z16, long j16) {
        Object[] objArr = new Object[2];
        objArr[0] = z16 ? "cancelled" : oa.b.SUCCESS;
        objArr[1] = Long.valueOf(j16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingUI", "onDeleteEnd [%s, %d] ", objArr);
        if (!z16 && this.f292417m) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingUI", "Delete all messages, clear C2C directories.", null);
            w6.f("wcf://image2/");
            w6.f("wcf://video/");
            w6.f("wcf://voice2/");
            w6.f("wcf://attachment/");
            w6.f("wcf://record/");
        }
        this.f292421q = z16 | this.f292421q;
        this.f292412e = j16;
        if (this.f292411d >= -1) {
            e();
        }
    }
}
