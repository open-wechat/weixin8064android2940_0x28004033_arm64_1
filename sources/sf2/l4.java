package sf2;

import android.os.SystemClock;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.kv;
import java.lang.ref.WeakReference;
import wq4.fh2;
import wq4.gh2;
import wq4.hh2;
import wq4.lk2;
import wq4.mq2;

/* loaded from: classes2.dex */
public final class l4 {

    /* renamed from: a */
    public final y1 f355449a;

    /* renamed from: b */
    public final RecyclerView f355450b;

    /* renamed from: c */
    public androidx.recyclerview.widget.t2 f355451c;

    /* renamed from: d */
    public u0 f355452d;

    /* renamed from: e */
    public int f355453e;

    /* renamed from: f */
    public long f355454f;

    public l4(y1 y1Var, RecyclerView recyclerView, androidx.recyclerview.widget.t2 t2Var, u0 u0Var, int i16, long j16, int i17, kotlin.jvm.internal.i iVar) {
        y1Var = (i17 & 1) != 0 ? null : y1Var;
        recyclerView = (i17 & 2) != 0 ? null : recyclerView;
        t2Var = (i17 & 4) != 0 ? null : t2Var;
        u0Var = (i17 & 8) != 0 ? null : u0Var;
        i16 = (i17 & 16) != 0 ? 0 : i16;
        j16 = (i17 & 32) != 0 ? 0L : j16;
        this.f355449a = y1Var;
        this.f355450b = recyclerView;
        this.f355451c = t2Var;
        this.f355452d = u0Var;
        this.f355453e = i16;
        this.f355454f = j16;
    }

    public final void a(int i16, kv uic, hh2 hh2Var) {
        long jIntValue;
        kotlin.jvm.internal.o.g(uic, "uic");
        androidx.recyclerview.widget.t2 t2Var = this.f355451c;
        RecyclerView recyclerView = this.f355450b;
        if (t2Var == null) {
            m4 m4Var = new m4(i16, new WeakReference(uic));
            this.f355451c = m4Var;
            if (recyclerView != null) {
                recyclerView.f(m4Var);
            }
        }
        if (this.f355452d == null && recyclerView != null && hh2Var != null) {
            if (hh2Var.f400795g != null) {
                jIntValue = r4.f399083f * 1000;
            } else {
                a20 a20Var = a20.f118939a;
                jIntValue = ((Number) ((o32.g) ((oh5.n) a20.W6).getValue()).p()).intValue();
            }
            long j16 = jIntValue;
            fh2 fh2Var = hh2Var.f400795g;
            u0 u0Var = new u0("Finder.FinderPopupLogic", new r0(j16, 0, fh2Var != null ? fh2Var.f399082e : -1, false, true, 10, null));
            this.f355452d = u0Var;
            u0Var.a(recyclerView, true, u0.f355616j);
            u0 u0Var2 = this.f355452d;
            if (u0Var2 != null) {
                u0Var2.f355624h = new k4(uic, i16);
            }
        }
        this.f355454f = SystemClock.elapsedRealtime();
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        this.f355453e = linearLayoutManager != null ? linearLayoutManager.x() : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l4)) {
            return false;
        }
        l4 l4Var = (l4) obj;
        return kotlin.jvm.internal.o.b(this.f355449a, l4Var.f355449a) && kotlin.jvm.internal.o.b(this.f355450b, l4Var.f355450b) && kotlin.jvm.internal.o.b(this.f355451c, l4Var.f355451c) && kotlin.jvm.internal.o.b(this.f355452d, l4Var.f355452d) && this.f355453e == l4Var.f355453e && this.f355454f == l4Var.f355454f;
    }

    public int hashCode() {
        y1 y1Var = this.f355449a;
        int iHashCode = (y1Var == null ? 0 : y1Var.hashCode()) * 31;
        RecyclerView recyclerView = this.f355450b;
        int iHashCode2 = (iHashCode + (recyclerView == null ? 0 : recyclerView.hashCode())) * 31;
        androidx.recyclerview.widget.t2 t2Var = this.f355451c;
        int iHashCode3 = (iHashCode2 + (t2Var == null ? 0 : t2Var.hashCode())) * 31;
        u0 u0Var = this.f355452d;
        return ((((iHashCode3 + (u0Var != null ? u0Var.hashCode() : 0)) * 31) + Integer.hashCode(this.f355453e)) * 31) + Long.hashCode(this.f355454f);
    }

    public String toString() {
        p4 p4Var;
        gh2 gh2Var;
        mq2 mq2Var;
        p4 p4Var2;
        StringBuilder sb6 = new StringBuilder("popup state:");
        lk2 lk2Var = null;
        y1 y1Var = this.f355449a;
        sb6.append((y1Var == null || (p4Var2 = y1Var.f355683h) == null) ? null : p4Var2.f355515a);
        sb6.append(",info:");
        if (y1Var != null && (p4Var = y1Var.f355683h) != null && (gh2Var = p4Var.f355516b) != null && (mq2Var = (mq2) gh2Var.getCustom(0)) != null) {
            lk2Var = (lk2) mq2Var.getCustom(0);
        }
        sb6.append(j42.n0.e(lk2Var));
        sb6.append(";\tcurRvPos=");
        sb6.append(this.f355453e);
        sb6.append(",lastScrollTime:");
        sb6.append(this.f355454f);
        sb6.append(";\trecyclerView:");
        RecyclerView recyclerView = this.f355450b;
        sb6.append(recyclerView != null ? recyclerView.hashCode() : 0);
        sb6.append(",listener:");
        androidx.recyclerview.widget.t2 t2Var = this.f355451c;
        sb6.append(t2Var != null ? t2Var.hashCode() : 0);
        return sb6.toString();
    }
}
