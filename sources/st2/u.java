package st2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final LinearLayoutManager f358934d;

    /* renamed from: e */
    public final RecyclerView f358935e;

    /* renamed from: f */
    public final int f358936f;

    /* renamed from: g */
    public final String f358937g;

    /* renamed from: h */
    public boolean f358938h;

    /* renamed from: i */
    public boolean f358939i;

    /* renamed from: m */
    public ji5.k f358940m;

    /* renamed from: n */
    public ji5.k f358941n;

    /* renamed from: o */
    public final Set f358942o;

    public u(LinearLayoutManager layoutManager, RecyclerView recyclerView, int i16) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f358934d = layoutManager;
        this.f358935e = recyclerView;
        this.f358936f = i16;
        this.f358937g = "MicroMsg.AlbumScrollPerformanceUIC.ResumeGalleryVisibleBindHolderTask[" + hashCode() + ']';
        this.f358942o = new LinkedHashSet();
    }

    @Override // java.lang.Runnable
    public void run() {
        c2 adapter;
        LinearLayoutManager linearLayoutManager = this.f358934d;
        int iW = linearLayoutManager.w();
        int iY = linearLayoutManager.y();
        int i16 = iY - iW;
        int iMax = (Math.max(this.f358936f, i16) - i16) / 2;
        int iB = a4.a.b(iW - iMax, 0, iW);
        int iB2 = a4.a.b(iMax + iY, iY, linearLayoutManager.getItemCount() - 1);
        this.f358940m = new ji5.k(iB, iW - 1);
        this.f358941n = new ji5.k(iY + 1, iB2);
        this.f358942o.clear();
        m2.j(this.f358937g, "resumeAdapterBind: visible:[" + iW + ", " + iY + "], todo: [" + iB + ',' + iB2 + "], upRecheckPosRange=" + this.f358940m + ", downRecheckPosRange=" + this.f358941n, null);
        if (iW <= iY) {
            while (!this.f358938h) {
                RecyclerView recyclerView = this.f358935e;
                h3 h3VarO0 = recyclerView.o0(iW);
                if (h3VarO0 != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.onBindViewHolder(h3VarO0, iW);
                }
                if (iW == iY) {
                    break;
                } else {
                    iW++;
                }
            }
        }
        this.f358939i = true;
    }
}
