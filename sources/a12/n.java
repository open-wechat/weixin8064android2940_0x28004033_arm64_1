package a12;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class n extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f477d;

    /* renamed from: e, reason: collision with root package name */
    public View f478e;

    /* renamed from: f, reason: collision with root package name */
    public View f479f;

    /* renamed from: g, reason: collision with root package name */
    public m f480g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f481h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f482i;

    /* renamed from: m, reason: collision with root package name */
    public final r4 f483m;

    /* renamed from: n, reason: collision with root package name */
    public int f484n;

    public n(Context context) {
        super(context);
        this.f481h = false;
        this.f482i = false;
        this.f483m = r4.H("fav_header_mmkv");
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        this.f477d = View.inflate(getContext(), R.layout.abt, null);
        View viewInflate = View.inflate(getContext(), R.layout.f44854ab5, null);
        viewInflate.findViewById(R.id.khx).setOnClickListener(new k(this));
        this.f478e = viewInflate;
        View viewInflate2 = View.inflate(getContext(), R.layout.abr, null);
        viewInflate2.findViewById(R.id.dx9).setOnClickListener(new l(this));
        this.f479f = viewInflate2;
        addView(this.f477d, new LinearLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams));
        addView(this.f478e, new LinearLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams));
        addView(this.f479f, new LinearLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams));
    }

    public void a(boolean z16) {
        View view = this.f477d;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "enableOldVersionBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "enableOldVersionBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void b() {
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            if (i16 >= getChildCount()) {
                break;
            }
            if (getChildAt(i16).getId() == R.id.dul) {
                z16 = true;
                break;
            }
            i16++;
        }
        if (z16) {
            return;
        }
        View view = new View(getContext());
        view.setId(R.id.dul);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, is4.a.f(getContext(), R.dimen.f36550dv)));
        addView(view);
    }

    public final void c(int i16) {
        this.f484n = i16;
        m2.j("MicroMsg.FavHeaderView", "showStatusBar status:" + i16, null);
        if (i16 == 0) {
            View view = this.f479f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f478e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            for (int i17 = 0; i17 < getChildCount(); i17++) {
                View childAt = getChildAt(i17);
                if (childAt.getId() == R.id.dul) {
                    removeView(childAt);
                }
            }
            return;
        }
        if (i16 == 1) {
            if (!this.f481h) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14109, 1);
            }
            this.f481h = true;
            View view3 = this.f479f;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f478e;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById = this.f478e.findViewById(R.id.f42528ki1);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = this.f478e.findViewById(R.id.f42529ki2);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            b();
            return;
        }
        if (i16 == 2) {
            View view5 = this.f479f;
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view5, arrayList7.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f478e;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view6, arrayList8.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            b();
            return;
        }
        if (i16 == 3) {
            if (!this.f482i) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14109, 0);
            }
            this.f482i = true;
            View view7 = this.f479f;
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view7, arrayList9.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = this.f478e;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view8, arrayList10.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = this.f478e.findViewById(R.id.f42528ki1);
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(viewFindViewById3, arrayList11.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById4 = this.f478e.findViewById(R.id.f42529ki2);
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(0);
            Collections.reverse(arrayList12);
            ie0.a.d(viewFindViewById4, arrayList12.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "showStatusBar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a12.n.d():void");
    }

    public void setCleanFavSpace(m mVar) {
        this.f480g = mVar;
    }
}
