package ud1;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopDragView;
import i44.f0;
import java.util.List;
import td1.h;

/* loaded from: classes9.dex */
public class f extends b {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f372171a;

    /* renamed from: b, reason: collision with root package name */
    public View f372172b;

    /* renamed from: c, reason: collision with root package name */
    public final List f372173c;

    /* renamed from: d, reason: collision with root package name */
    public a f372174d;

    /* renamed from: e, reason: collision with root package name */
    public Object f372175e;

    /* renamed from: f, reason: collision with root package name */
    public final g f372176f;

    /* renamed from: g, reason: collision with root package name */
    public int f372177g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f372178h = 0;

    public f(FrameLayout frameLayout, List list, g gVar) {
        this.f372171a = frameLayout;
        this.f372173c = list;
        this.f372176f = gVar;
    }

    public void a(RecyclerView recyclerView, View view, float f16, float f17, h3 h3Var, int i16, float f18, float f19) {
        if (view == null) {
            return;
        }
        view.setTranslationX(view.getTranslationX() - f16);
        view.setTranslationY(view.getTranslationY() - f17);
        a aVar = this.f372174d;
        if (aVar != null) {
            AppBrandDesktopDragView appBrandDesktopDragView = ((h) aVar).f363647a;
            if (appBrandDesktopDragView.H != null) {
                view.getGlobalVisibleRect(appBrandDesktopDragView.M);
                appBrandDesktopDragView.H.a(f18, f19);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(androidx.recyclerview.widget.RecyclerView r19, androidx.recyclerview.widget.h3 r20, int r21, boolean r22, boolean r23, java.lang.Runnable r24) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ud1.f.b(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.h3, int, boolean, boolean, java.lang.Runnable):void");
    }

    public boolean c(RecyclerView recyclerView, h3 h3Var, h3 h3Var2, int i16, int i17) {
        a aVar = this.f372174d;
        if (aVar == null) {
            return true;
        }
        AppBrandDesktopDragView appBrandDesktopDragView = ((h) aVar).f363647a;
        if (appBrandDesktopDragView.I != null) {
            if (appBrandDesktopDragView.K) {
                if (h3Var2.getItemViewType() == 2 || h3Var2.getItemViewType() == 5) {
                    return true;
                }
                ((f0) appBrandDesktopDragView.I).getClass();
                if (recyclerView.getId() == R.id.f43423nz0) {
                    return true;
                }
            }
        } else if (appBrandDesktopDragView.K && (h3Var2.getItemViewType() == 2 || h3Var2.getItemViewType() == 5)) {
            return true;
        }
        return false;
    }
}
