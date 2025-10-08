package ko1;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheProgressUI;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class f1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CleanCacheProgressUI f291985d;

    /* renamed from: e */
    public final /* synthetic */ long f291986e;

    /* renamed from: f */
    public final /* synthetic */ long f291987f;

    /* renamed from: g */
    public final /* synthetic */ boolean f291988g;

    /* renamed from: h */
    public final /* synthetic */ boolean f291989h;

    public f1(CleanCacheProgressUI cleanCacheProgressUI, long j16, long j17, boolean z16, boolean z17) {
        this.f291985d = cleanCacheProgressUI;
        this.f291986e = j16;
        this.f291987f = j17;
        this.f291988g = z16;
        this.f291989h = z17;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        CleanCacheProgressUI cleanCacheProgressUI = this.f291985d;
        if (cleanCacheProgressUI.isDestroyed()) {
            return;
        }
        View view = cleanCacheProgressUI.f90287h;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        if (view.getVisibility() == 0) {
            long j16 = this.f291986e;
            cleanCacheProgressUI.f90289m = j16;
            long j17 = this.f291987f;
            cleanCacheProgressUI.f90290n = j17;
            ProgressBar progressBar = cleanCacheProgressUI.f90285f;
            if (progressBar == null) {
                kotlin.jvm.internal.o.o("progressBar");
                throw null;
            }
            progressBar.setProgress(j17 > 0 ? (int) ((100 * j16) / j17) : 0);
            TextView textView = cleanCacheProgressUI.f90286g;
            if (textView == null) {
                kotlin.jvm.internal.o.o("sizeTV");
                throw null;
            }
            textView.setText(cleanCacheProgressUI.getString(R.string.n7g, ho1.l0.b(j16), ho1.l0.b(j17)));
            if (this.f291988g) {
                cleanCacheProgressUI.setBackBtnVisible(false);
                View view2 = cleanCacheProgressUI.f90287h;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("loadingLayout");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheProgressUI$onProgress$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheProgressUI$onProgress$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById = cleanCacheProgressUI.findViewById(R.id.srt);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheProgressUI$onProgress$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheProgressUI$onProgress$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((TextView) cleanCacheProgressUI.findViewById(R.id.m9e)).setText(cleanCacheProgressUI.getString(R.string.n7j, ho1.l0.b(j16)));
                ((TextView) cleanCacheProgressUI.findViewById(R.id.srs)).setText(this.f291989h ? R.string.n7h : R.string.n7i);
                cleanCacheProgressUI.f90284e.sa();
                oh5.l lVarDa = cleanCacheProgressUI.f90284e.da();
                String str = (String) lVarDa.f319907d;
                String str2 = (String) lVarDa.f319908e;
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                qq1.c cVar = qq1.c.MainUI;
                ((kq1.a) vVar).qc(50162, "page_in", ph5.c1.j(new oh5.l("cache_remove_sessionid", cleanCacheProgressUI.f90288i), new oh5.l("cache_removed_size", Long.valueOf(j16)), new oh5.l("cache_remove_size", Long.valueOf(j17)), new oh5.l("cache_removed_content", str), new oh5.l("cache_remove_content", str2)), 32903);
            }
        }
    }
}
