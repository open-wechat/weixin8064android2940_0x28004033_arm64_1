package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Pair;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.CleanService$SelectedItems;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.d3;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.support.CancellationSignal;
import ie0.a;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import je0.c;
import jo1.l;
import jo1.u;
import ko1.d4;
import ko1.g4$$a;
import ko1.h4;
import ko1.i4;
import ko1.p2;
import ko1.p3;
import ko1.w3;
import nt0.x1;
import oy1.e;
import p53.u0;
import p55.d;
import rd5.t0;
import rg0.a2;
import rg0.j1;
import vl1.x;
import xl1.h;

@a2
@d(0)
/* loaded from: classes10.dex */
public class CleanChattingDetailUI extends CleanChattingBaseUI {

    /* renamed from: p0 */
    public static final /* synthetic */ int f90343p0 = 0;
    public String N;
    public int[] Q;
    public int[] R;
    public long[] S;
    public d4 W;
    public p3 X;
    public long Z;
    public final boolean M = !"0".equals(((e) ((e0) n0.c(e0.class))).Ia("clicfg_clean_new_filters", "0"));
    public boolean P = true;
    public final long[] T = new long[4];
    public final int[] U = new int[4];
    public long V = 0;
    public long Y = 0;

    @Override // com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI
    public void L6(boolean z16, p2 p2Var, CancellationSignal cancellationSignal) {
        char c16;
        r4.E("LATEST_STORAGE_DATA", j1.b().h(), 1).putLong("latest_clean_chat_log_time", System.currentTimeMillis());
        x xVar = x.f384279a;
        x.f384288j = false;
        List listW = this.W.w();
        Iterator it = ((ArrayList) listW).iterator();
        long j16 = 0;
        while (it.hasNext()) {
            l lVar = (l) it.next();
            int i16 = lVar.f281571b;
            if (i16 != 1) {
                c16 = 3;
                if (i16 == 3) {
                    c16 = 1;
                } else if (i16 == 4) {
                    c16 = 2;
                }
            } else {
                c16 = 0;
            }
            long[] jArr = this.T;
            long j17 = jArr[c16];
            long j18 = lVar.f281570a;
            jArr[c16] = j17 + j18;
            j16 += j18;
            int[] iArr = this.U;
            iArr[c16] = iArr[c16] + 1;
        }
        ((t0) t0.f344539d).a(io1.n0.b(listW, h.M, Long.MIN_VALUE, Database.DictDefaultMatchValue, true, new i4(this, cancellationSignal, p2Var, System.currentTimeMillis(), j16), cancellationSignal));
    }

    @Override // com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI
    public void M6() {
        CleanService$SelectedItems cleanService$SelectedItemsZ6 = Z6();
        setResult(-1, new Intent().putExtra("u", this.N).putExtra("select", cleanService$SelectedItemsZ6));
        finish();
        x.q(31, 0L, Long.valueOf(cleanService$SelectedItemsZ6.b()), Long.valueOf(cleanService$SelectedItemsZ6.a()));
    }

    @Override // com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI
    public void U6(int[] iArr) {
        for (int i16 : iArr) {
            if (i16 == 1) {
                this.S = Q6();
            } else if (i16 == 2) {
                this.Q = P6(true);
            }
        }
        boolean zT6 = T6();
        CleanService$SelectedItems cleanService$SelectedItemsZ6 = zT6 ? Z6() : null;
        O6();
        this.W.C(this.N, this.Q, this.R, this.S, this.f90323y, this.f90324z, this.A, this.P, zT6, this.B, this.X, cleanService$SelectedItemsZ6);
        RecyclerView recyclerView = (RecyclerView) this.f90312n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailUI", "onFilterChanged", "([I)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        a.f(recyclerView, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailUI", "onFilterChanged", "([I)V", "Undefined", "scrollToPosition", "(I)V");
    }

    @Override // com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI
    public void V6(boolean z16) {
        d4 d4Var = this.W;
        if (z16) {
            d4Var.f291935h.set(0, d4Var.f291932e.size());
            d4Var.f291937m = d4Var.f291932e.size();
            d4Var.f291936i = 0L;
            Iterator it = d4Var.f291932e.iterator();
            while (it.hasNext()) {
                d4Var.f291936i += ((l) it.next()).f281570a;
            }
        } else {
            d4Var.f291935h.clear();
            d4Var.f291936i = 0L;
            d4Var.f291937m = 0;
            Iterator it5 = d4Var.f291934g.values().iterator();
            while (it5.hasNext()) {
                ((w3) it5.next()).getClass();
            }
        }
        d4Var.notifyItemRangeChanged(0, d4Var.getItemCount(), "");
        d4Var.f291931d.X6(d4Var.f291936i, d4Var.f291932e.size(), d4Var.f291937m);
    }

    public final CleanService$SelectedItems Z6() {
        CleanService$SelectedItems cleanService$SelectedItems = new CleanService$SelectedItems();
        Iterator it = ((ArrayList) this.W.w()).iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            int i16 = lVar.f281582m;
            if (i16 == 0) {
                i16 = 1;
            }
            long j16 = lVar.f281570a / i16;
            cleanService$SelectedItems.e(lVar.f281574e, lVar.f281575f, j16);
            List list = lVar.f281585p;
            if (list != null) {
                Iterator it5 = ((ArrayList) list).iterator();
                while (it5.hasNext()) {
                    Pair pair = (Pair) it5.next();
                    cleanService$SelectedItems.e((String) pair.first, ((Long) pair.second).longValue(), j16);
                }
            }
        }
        return cleanService$SelectedItems;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return this.M ? R.layout.e0o : R.layout.ys;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1) {
            x xVar = x.f384279a;
            if (x.f384289k > this.Z) {
                u uVarAa = u.aa();
                uVarAa.f281608f.d();
                uVarAa.f281609g.d();
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        CleanService$SelectedItems cleanService$SelectedItems;
        super.onCreate(bundle);
        boolean zT6 = T6();
        this.Y = System.currentTimeMillis();
        Intent intent = getIntent();
        this.N = intent.getStringExtra("u");
        this.f90324z = intent.hasExtra("isSent") ? Boolean.valueOf(intent.getBooleanExtra("isSent", false)) : null;
        this.B = intent.getBooleanExtra("onlyInSys", false);
        this.P = intent.getBooleanExtra("withOrigin", true);
        if (zT6) {
            CleanService$SelectedItems cleanService$SelectedItems2 = (CleanService$SelectedItems) intent.getParcelableExtra("select");
            this.R = h.N;
            this.X = new g4$$a();
            cleanService$SelectedItems = cleanService$SelectedItems2;
        } else {
            this.R = h.M;
            this.X = null;
            cleanService$SelectedItems = null;
        }
        String str = this.N;
        boolean z16 = this.M;
        if (str == null) {
            if (z16) {
                S6(true, this.f90324z == null, true);
            } else {
                R6(true, true);
            }
            this.Q = P6(true);
            this.S = Q6();
            if (zT6) {
                setMMTitle(this.f90324z == Boolean.TRUE ? R.string.n7c : R.string.n7b);
            } else {
                setMMTitle(R.string.a_5);
            }
        } else {
            if (z16) {
                S6(false, this.f90324z == null, false);
            } else {
                R6(false, false);
            }
            this.Q = intent.getIntArrayExtra("st");
            this.S = new long[]{intent.getLongExtra("min", Long.MIN_VALUE), intent.getLongExtra("max", Database.DictDefaultMatchValue)};
            if (d3.E4(this.N)) {
                u0 u0Var = (u0) n0.c(u0.class);
                String str2 = this.N;
                ((o53.a) u0Var).getClass();
                setMMTitle(x1.d(str2, str2));
            } else {
                u0 u0Var2 = (u0) n0.c(u0.class);
                String str3 = this.N;
                ((o53.a) u0Var2).getClass();
                setMMTitle(x1.c(str3));
            }
        }
        RecyclerView recyclerView = (RecyclerView) this.f90312n;
        this.W = new d4(this);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        gridLayoutManager.B = new h4(this);
        recyclerView.setAdapter(this.W);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.P(this.W.f291942r);
        O6();
        this.W.C(this.N, this.Q, this.R, this.S, this.f90323y, this.f90324z, this.A, this.P, zT6, this.B, this.X, cleanService$SelectedItems);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        d4 d4Var = this.W;
        if (d4Var != null) {
            CancellationSignal cancellationSignal = d4Var.f291938n;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
            d4Var.f291938n = null;
        }
        super.onDestroy();
    }
}
