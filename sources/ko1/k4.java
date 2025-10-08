package ko1;

import android.content.Intent;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingNewUI;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.support.CancellationSignal;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import nt0.n9;
import nt0.p9;

/* loaded from: classes7.dex */
public class k4 implements jo1.k, p9, n9 {

    /* renamed from: f */
    public final long f292171f;

    /* renamed from: g */
    public final boolean f292172g;

    /* renamed from: h */
    public final boolean f292173h;

    /* renamed from: m */
    public final boolean f292175m;

    /* renamed from: n */
    public volatile int f292176n;

    /* renamed from: o */
    public volatile int f292177o;

    /* renamed from: p */
    public final int f292178p;

    /* renamed from: q */
    public boolean f292179q;

    /* renamed from: r */
    public final p2 f292180r;

    /* renamed from: s */
    public final CancellationSignal f292181s;

    /* renamed from: t */
    public final /* synthetic */ CleanChattingNewUI f292182t;

    /* renamed from: d */
    public volatile int f292169d = Integer.MIN_VALUE;

    /* renamed from: e */
    public volatile long f292170e = -1;

    /* renamed from: i */
    public final long f292174i = System.currentTimeMillis();

    public k4(CleanChattingNewUI cleanChattingNewUI, boolean z16, boolean z17, int i16, boolean z18, long j16, p2 p2Var, CancellationSignal cancellationSignal) {
        this.f292182t = cleanChattingNewUI;
        this.f292172g = z16;
        this.f292173h = z17;
        this.f292178p = i16;
        this.f292175m = z18;
        this.f292171f = j16;
        this.f292180r = p2Var;
        this.f292181s = cancellationSignal;
    }

    @Override // jo1.k
    public void D2(int i16, int i17) throws InterruptedException {
        this.f292176n = i16;
        ho1.l0.f(2, this.f292181s);
        ((rd5.t0) rd5.t0.f344539d).B(new k4$$b(this));
    }

    @Override // jo1.k
    public void W4() throws InterruptedException {
        ho1.l0.f(1, this.f292181s);
    }

    @Override // nt0.n9
    public boolean a() {
        return false;
    }

    @Override // nt0.p9
    public void b(int i16, int i17) throws InterruptedException {
        this.f292177o = i16;
        ho1.l0.f(2, this.f292181s);
        ((rd5.t0) rd5.t0.f344539d).B(new k4$$b(this));
    }

    @Override // nt0.n9
    public void c() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingUI", "Triggered async delete messages", null);
        this.f292169d = -1;
        if (this.f292170e >= 0) {
            e();
        }
    }

    @Override // nt0.p9
    public void d(boolean z16, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingUI", "Done delete messages, cancelled: " + z16 + ", count: " + i16, null);
        if (!z16) {
            io1.l1.f271585d.a();
        }
        this.f292179q = z16 | this.f292179q;
        this.f292169d = i16;
        if (this.f292170e >= 0) {
            e();
        }
    }

    public final void e() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ho1.j0 j0Var = ho1.k0.f263672p;
        CleanChattingNewUI cleanChattingNewUI = this.f292182t;
        int i16 = CleanChattingNewUI.S;
        cleanChattingNewUI.Z6(null);
        final long jC = this.f292170e + (this.f292169d > 0 ? this.f292169d * io1.v.c() : 0L);
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: ko1.k4$$a
            @Override // java.lang.Runnable
            public final void run() {
                k4 k4Var = this.f292183d;
                CleanChattingNewUI cleanChattingNewUI2 = k4Var.f292182t;
                Runnable runnable = cleanChattingNewUI2.F;
                if (runnable != null) {
                    runnable.run();
                }
                cleanChattingNewUI2.R += ((o2) k4Var.f292180r).a(k4Var.f292179q, jC);
                cleanChattingNewUI2.setResult(-1, new Intent().putExtra("tds", cleanChattingNewUI2.R));
            }
        });
        CleanChattingNewUI cleanChattingNewUI2 = this.f292182t;
        long j16 = -1;
        if (cleanChattingNewUI2.D) {
            long j17 = cleanChattingNewUI2.f90321w;
            j16 = j17 == -2 ? 0L : j17 == -1 ? -2L : j17 / 86400000;
        }
        if (this.f292179q) {
            vl1.x.q(13, System.currentTimeMillis() - this.f292174i, Long.valueOf(this.f292169d));
        } else {
            int i17 = this.f292172g ? 23 : 24;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f292174i;
            Long[] lArr = new Long[6];
            lArr[0] = Long.valueOf(this.f292170e);
            lArr[1] = Long.valueOf(this.f292173h ? 1L : 0L);
            lArr[2] = Long.valueOf(this.f292182t.C ? r1.f90320v : -1);
            lArr[3] = Long.valueOf(j16);
            lArr[4] = Long.valueOf(this.f292182t.E ? r1.f90323y : -1);
            lArr[5] = Long.valueOf(this.f292169d);
            vl1.x.q(i17, jCurrentTimeMillis, lArr);
        }
        HashMap map = new HashMap();
        map.put("storage_manage_sessionid", this.f292182t.f90319u.f263675b);
        map.put("chat_history_remove_scene", 2);
        if (this.f292172g) {
            map.put("chat_history_media_remove_size", Long.valueOf(this.f292171f));
            map.put("chat_history_media_removed_size", Long.valueOf(jC));
        } else {
            map.put("chat_history_text_remove_size", Long.valueOf(this.f292171f));
            map.put("chat_history_text_removed_size", Long.valueOf(jC));
        }
        map.put("chat_history_remove_end_type", Integer.valueOf(this.f292179q ? 1 : 2));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("chat_history_remove_end", map, 32903);
        vl1.x xVar = vl1.x.f384279a;
        vl1.x.f384288j = true;
    }

    @Override // jo1.k
    public void e6(boolean z16, long j16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Object[] objArr = new Object[2];
        objArr[0] = z16 ? "cancelled" : oa.b.SUCCESS;
        objArr[1] = Long.valueOf(j16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingUI", "onDeleteEnd [%s, %d] ", objArr);
        if (!z16 && this.f292175m) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingUI", "Delete all messages, clear C2C directories.", null);
            w6.f("wcf://image2/");
            w6.f("wcf://video/");
            w6.f("wcf://voice2/");
            w6.f("wcf://attachment/");
            w6.f("wcf://record/");
        }
        this.f292179q = z16 | this.f292179q;
        this.f292170e = j16;
        if (this.f292169d >= -1) {
            e();
        }
    }
}
