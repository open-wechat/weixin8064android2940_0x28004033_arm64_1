package ni3;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import ki3.r2;
import kotlin.jvm.internal.o;
import ph5.c0;
import ui3.y;
import ui3.z;

/* loaded from: classes7.dex */
public final class f implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f311590d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f311591e;

    /* renamed from: f, reason: collision with root package name */
    public z f311592f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f311593g;

    /* renamed from: h, reason: collision with root package name */
    public GridView f311594h;

    /* renamed from: i, reason: collision with root package name */
    public int f311595i;

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f311596m;

    public f(boolean z16, RelativeLayout mRootView) {
        o.g(mRootView, "mRootView");
        this.f311590d = 32;
        this.f311591e = new ArrayList();
        this.f311595i = 2;
        b(z16, mRootView);
    }

    public final void a(int i16) {
        if (i16 == 99) {
            z zVar = this.f311592f;
            if (zVar != null) {
                z.p(zVar, y.G1, null, 2, null);
                return;
            }
            return;
        }
        if (i16 == 100) {
            z zVar2 = this.f311592f;
            if (zVar2 != null) {
                z.p(zVar2, y.H1, null, 2, null);
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("EDIT_PHOTO_DOODLE_PENCIL_INDEX_INT", i16);
        z zVar3 = this.f311592f;
        if (zVar3 != null) {
            zVar3.l(y.I1, bundle);
        }
    }

    public final void b(boolean z16, RelativeLayout rootView) {
        o.g(rootView, "rootView");
        View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(z16 ? R.layout.ci7 : R.layout.ci6, rootView);
        o.e(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
        this.f311596m = relativeLayout;
        ImageView imageView = (ImageView) relativeLayout.findViewById(R.id.llb);
        this.f311593g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(gk.e(rootView.getContext(), R.raw.icons_filled_previous, -1));
        }
        ImageView imageView2 = this.f311593g;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new d(this));
        }
        GridView gridView = (GridView) rootView.findViewById(R.id.f40478c61);
        this.f311594h = gridView;
        if (z16 && gridView != null) {
            Context context = rootView.getContext();
            o.f(context, "getContext(...)");
            int i16 = nk.b(context).x;
            int i17 = nk.b(context).y;
            if (i16 > i17) {
                i16 = i17;
            }
            gridView.setVerticalSpacing((i16 - lk.a(context, 314)) / 7);
        }
        ArrayList arrayList = this.f311591e;
        if (z16) {
            arrayList.clear();
            b bVar = new b();
            bVar.f311584a = -7054596;
            bVar.f311585b = 6;
            arrayList.add(bVar);
            b bVar2 = new b();
            bVar2.f311584a = -15172610;
            bVar2.f311585b = 5;
            arrayList.add(bVar2);
            b bVar3 = new b();
            bVar3.f311584a = -16535286;
            bVar3.f311585b = 4;
            arrayList.add(bVar3);
            b bVar4 = new b();
            bVar4.f311584a = -17592;
            bVar4.f311585b = 3;
            arrayList.add(bVar4);
            b bVar5 = new b();
            bVar5.f311584a = -707825;
            bVar5.f311585b = 2;
            arrayList.add(bVar5);
            b bVar6 = new b();
            bVar6.f311584a = -16777216;
            bVar6.f311585b = 1;
            arrayList.add(bVar6);
            b bVar7 = new b();
            bVar7.f311584a = -855310;
            bVar7.f311585b = 0;
            arrayList.add(bVar7);
        } else {
            arrayList.clear();
            b bVar8 = new b();
            bVar8.f311584a = -855310;
            bVar8.f311585b = 0;
            arrayList.add(bVar8);
            b bVar9 = new b();
            bVar9.f311584a = -16777216;
            bVar9.f311585b = 1;
            arrayList.add(bVar9);
            b bVar10 = new b();
            bVar10.f311584a = -707825;
            bVar10.f311585b = 2;
            arrayList.add(bVar10);
            b bVar11 = new b();
            bVar11.f311584a = -17592;
            bVar11.f311585b = 3;
            arrayList.add(bVar11);
            b bVar12 = new b();
            bVar12.f311584a = -16535286;
            bVar12.f311585b = 4;
            arrayList.add(bVar12);
            b bVar13 = new b();
            bVar13.f311584a = -15172610;
            bVar13.f311585b = 5;
            arrayList.add(bVar13);
            b bVar14 = new b();
            bVar14.f311584a = -7054596;
            bVar14.f311585b = 6;
            arrayList.add(bVar14);
        }
        GridView gridView2 = this.f311594h;
        if (gridView2 != null) {
            gridView2.setAdapter((ListAdapter) new c(this, arrayList));
        }
        GridView gridView3 = this.f311594h;
        if (gridView3 == null) {
            return;
        }
        gridView3.setOnItemClickListener(new e(this));
    }

    public final void c(Integer num) {
        View childAt;
        RelativeLayout relativeLayout;
        if (num != null && (relativeLayout = this.f311596m) != null) {
            relativeLayout.setVisibility(num.intValue());
        }
        if (num != null && num.intValue() == 0) {
            int i16 = 0;
            for (Object obj : this.f311591e) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                GridView gridView = this.f311594h;
                if ((gridView != null ? gridView.getChildAt(i16) : null) != null) {
                    GridView gridView2 = this.f311594h;
                    View childAt2 = gridView2 != null ? gridView2.getChildAt(i16) : null;
                    o.e(childAt2, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
                    if (((a) childAt2).getType() != this.f311595i) {
                        GridView gridView3 = this.f311594h;
                        childAt = gridView3 != null ? gridView3.getChildAt(i16) : null;
                        o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
                        ((a) childAt).setHasSelected(false);
                    } else {
                        GridView gridView4 = this.f311594h;
                        childAt = gridView4 != null ? gridView4.getChildAt(i16) : null;
                        o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
                        ((a) childAt).setHasSelected(true);
                    }
                }
                i16 = i17;
            }
            a(this.f311595i);
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        RelativeLayout relativeLayout = this.f311596m;
        Integer numValueOf = relativeLayout != null ? Integer.valueOf(relativeLayout.getVisibility()) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            return false;
        }
        c(4);
        return true;
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        View childAt;
        if (i16 == 0) {
            int i17 = 0;
            for (Object obj : this.f311591e) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                GridView gridView = this.f311594h;
                if ((gridView != null ? gridView.getChildAt(i17) : null) != null) {
                    GridView gridView2 = this.f311594h;
                    View childAt2 = gridView2 != null ? gridView2.getChildAt(i17) : null;
                    o.e(childAt2, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
                    if (((a) childAt2).getType() != this.f311595i) {
                        GridView gridView3 = this.f311594h;
                        childAt = gridView3 != null ? gridView3.getChildAt(i17) : null;
                        o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
                        ((a) childAt).setHasSelected(false);
                    } else {
                        GridView gridView4 = this.f311594h;
                        childAt = gridView4 != null ? gridView4.getChildAt(i17) : null;
                        o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
                        ((a) childAt).setHasSelected(true);
                    }
                }
                i17 = i18;
            }
            a(this.f311595i);
        }
        GridView gridView5 = this.f311594h;
        if (gridView5 != null) {
            gridView5.setVisibility(i16);
        }
        ImageView imageView = this.f311593g;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(i16);
    }
}
