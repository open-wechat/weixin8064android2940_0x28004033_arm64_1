package td1;

import android.content.Context;
import androidx.recyclerview.widget.l1;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;

/* loaded from: classes9.dex */
public class o extends l1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ AppBrandDesktopView f363666n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppBrandDesktopView appBrandDesktopView, Context context) {
        super(context);
        this.f363666n = appBrandDesktopView;
    }

    @Override // androidx.recyclerview.widget.l1
    public int l(int i16) {
        return super.l(a4.a.b(i16, Math.round(this.f363666n.getContext().getResources().getDisplayMetrics().heightPixels * 0.75f), 3000));
    }
}
