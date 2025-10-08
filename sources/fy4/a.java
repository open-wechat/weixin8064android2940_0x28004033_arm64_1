package fy4;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l1;
import com.tencent.mm.pluginsdk.ui.tools.q3;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a extends l1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f234248n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f234249o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z16, RecyclerView recyclerView, Context context) {
        super(context);
        this.f234248n = z16;
        this.f234249o = recyclerView;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void d() {
        super.d();
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        o.g(displayMetrics, "displayMetrics");
        return 25.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.l1
    public int l(int i16) {
        if (!this.f234248n) {
            return 50;
        }
        ViewParent viewParent = this.f234249o;
        return (viewParent instanceof q3 ? ((q3) viewParent).getF181002h() : 0) > 0 ? 110 : 50;
    }

    @Override // androidx.recyclerview.widget.l1
    public int m() {
        return super.m();
    }

    @Override // androidx.recyclerview.widget.l1
    public int n() {
        int iN = super.n();
        if (this.f234248n) {
            return 1;
        }
        return iN;
    }
}
