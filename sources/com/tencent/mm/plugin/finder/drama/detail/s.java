package com.tencent.mm.plugin.finder.drama.detail;

import android.app.Activity;
import android.content.res.Resources;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.vas.VASCommonFragment;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import pp2.c8;

/* loaded from: classes2.dex */
public final class s extends UIComponent implements c8 {

    /* renamed from: n, reason: collision with root package name */
    public static int f99493n;

    /* renamed from: d, reason: collision with root package name */
    public long f99494d;

    /* renamed from: e, reason: collision with root package name */
    public long f99495e;

    /* renamed from: f, reason: collision with root package name */
    public VASCommonFragment f99496f;

    /* renamed from: g, reason: collision with root package name */
    public bo2.q f99497g;

    /* renamed from: h, reason: collision with root package name */
    public FrameLayout f99498h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f99499i;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList f99500m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f99499i = getActivity().getIntent().getBooleanExtra("native_drama_open_drawer", false);
        this.f99500m = new CopyOnWriteArrayList();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws Resources.NotFoundException {
        bo2.q qVar = this.f99497g;
        if (!(qVar != null ? qVar.isDrawerOpen : false)) {
            return super.onBackPressed();
        }
        if (qVar == null) {
            return true;
        }
        FinderDraggableLayout.b(qVar, false, null, false, null, 15, null);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        Map map = x.f99508a;
        int iHashCode = getContext().hashCode();
        m2.j("FinderNativeDramaPreloadCachev", "clearCache " + iHashCode, null);
        ah0.v.G(x.f99508a, new u(iHashCode));
        this.f99497g = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (f99493n != 0) {
            Activity context = getContext();
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = getContext().getString(R.string.npi, Integer.valueOf(f99493n));
            b4Var.c();
            f99493n = 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f99499i = getActivity().getIntent().getBooleanExtra("native_drama_open_drawer", false);
        this.f99500m = new CopyOnWriteArrayList();
    }
}
