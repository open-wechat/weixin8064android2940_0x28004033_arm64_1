package ko1;

import android.content.Intent;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailUI;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class i4 implements jo1.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f292052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f292053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f292054f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f292055g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CleanChattingDetailUI f292056h;

    public i4(CleanChattingDetailUI cleanChattingDetailUI, CancellationSignal cancellationSignal, p2 p2Var, long j16, long j17) {
        this.f292056h = cleanChattingDetailUI;
        this.f292052d = cancellationSignal;
        this.f292053e = p2Var;
        this.f292054f = j16;
        this.f292055g = j17;
    }

    @Override // jo1.k
    public void D2(final int i16, final int i17) throws InterruptedException {
        ho1.l0.f(2, this.f292052d);
        rd5.u0 u0Var = rd5.t0.f344539d;
        final p2 p2Var = this.f292053e;
        ((rd5.t0) u0Var).B(new Runnable() { // from class: ko1.i4$$a
            @Override // java.lang.Runnable
            public final void run() {
                ((o2) p2Var).b(i16, i17);
            }
        });
    }

    @Override // jo1.k
    public void W4() throws InterruptedException {
        ho1.l0.f(1, this.f292052d);
    }

    @Override // jo1.k
    public void e6(final boolean z16, final long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingDetailUI", "onDeleteEnd [%d] ", Long.valueOf(j16));
        rd5.u0 u0Var = rd5.t0.f344539d;
        final p2 p2Var = this.f292053e;
        ((rd5.t0) u0Var).B(new Runnable() { // from class: ko1.i4$$b
            @Override // java.lang.Runnable
            public final void run() {
                i4 i4Var = this.f292060d;
                i4Var.getClass();
                o2 o2Var = (o2) p2Var;
                boolean z17 = z16;
                long jA = o2Var.a(z17, j16);
                CleanChattingDetailUI cleanChattingDetailUI = i4Var.f292056h;
                cleanChattingDetailUI.V += jA;
                cleanChattingDetailUI.W.getClass();
                Iterator it = d4.f291930t.values().iterator();
                while (it.hasNext()) {
                    ((r3) it.next()).a(true);
                }
                if (z17) {
                    cleanChattingDetailUI.O6();
                    cleanChattingDetailUI.W.C(cleanChattingDetailUI.N, cleanChattingDetailUI.Q, cleanChattingDetailUI.R, cleanChattingDetailUI.S, cleanChattingDetailUI.f90323y, cleanChattingDetailUI.f90324z, cleanChattingDetailUI.A, cleanChattingDetailUI.P, false, cleanChattingDetailUI.B, cleanChattingDetailUI.X, null);
                } else {
                    d4 d4Var = cleanChattingDetailUI.W;
                    d4Var.getClass();
                    ArrayList arrayList = new ArrayList(d4Var.f291932e.size());
                    int size = d4Var.f291932e.size();
                    int iNextClearBit = -1;
                    while (true) {
                        iNextClearBit = d4Var.f291935h.nextClearBit(iNextClearBit + 1);
                        if (iNextClearBit >= size) {
                            break;
                        } else {
                            arrayList.add((jo1.l) d4Var.f291932e.get(iNextClearBit));
                        }
                    }
                    List listA = d4Var.f291933f.isEmpty() ? d4Var.f291933f : e4.a(arrayList);
                    d4Var.f291932e = arrayList;
                    d4Var.f291933f = listA;
                    d4Var.f291935h = new BitSet();
                    d4Var.notifyDataSetChanged();
                    d4Var.f291936i = 0L;
                    d4Var.f291937m = 0;
                    d4Var.f291931d.X6(0L, d4Var.f291932e.size(), d4Var.f291937m);
                }
                Intent intent = new Intent();
                intent.putExtra("u", cleanChattingDetailUI.N);
                intent.putExtra("ds", cleanChattingDetailUI.T);
                intent.putExtra("dc", cleanChattingDetailUI.U);
                intent.putExtra("tds", cleanChattingDetailUI.V);
                cleanChattingDetailUI.setResult(-1, intent);
                Runnable runnable = cleanChattingDetailUI.F;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        vl1.x xVar = vl1.x.f384279a;
        vl1.x.f384288j = true;
        if (!z16) {
            vl1.x.q(this.f292056h.N == null ? 26 : 9, System.currentTimeMillis() - this.f292054f, Long.valueOf(j16));
        }
        HashMap map = new HashMap();
        map.put("storage_manage_sessionid", this.f292056h.f90319u.f263675b);
        map.put("chat_history_remove_scene", Integer.valueOf(this.f292056h.N == null ? 1 : 3));
        map.put("chat_history_media_remove_size", Long.valueOf(this.f292055g));
        map.put("chat_history_media_removed_size", Long.valueOf(j16));
        map.put("chat_history_remove_end_type", Integer.valueOf(z16 ? 1 : 2));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("chat_history_remove_end", map, 32903);
    }
}
