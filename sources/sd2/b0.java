package sd2;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.iz3;

/* loaded from: classes3.dex */
public final class b0 extends b75.c {

    /* renamed from: b, reason: collision with root package name */
    public final int f354849b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f354851d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f354852e;

    /* renamed from: f, reason: collision with root package name */
    public iz3 f354853f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f354854g;

    /* renamed from: k, reason: collision with root package name */
    public int f354858k;

    /* renamed from: m, reason: collision with root package name */
    public tb2.e f354860m;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f354850c = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public be2.a f354855h = be2.a.f14702f;

    /* renamed from: i, reason: collision with root package name */
    public String f354856i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f354857j = "";

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f354859l = new ArrayList();

    public b0(int i16) {
        this.f354849b = i16;
    }

    @Override // b75.c
    public int a() {
        if (this.f354851d) {
            return 0;
        }
        return this.f354850c.size();
    }

    @Override // b75.c
    public Object b(int i16) {
        Object obj = this.f354850c.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (l92.a) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x029b  */
    /* JADX WARN: Type inference failed for: r1v19, types: [android.view.View, hb2.n] */
    /* JADX WARN: Type inference failed for: r1v20, types: [android.view.View, hb2.i, hb2.n] */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.view.View, gb2.w] */
    @Override // b75.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View c(int r32, java.lang.Object r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1744
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sd2.b0.c(int, java.lang.Object):android.view.View");
    }

    @Override // b75.c
    public b75.b e(int i16) {
        return ((l92.a) this.f354850c.get(i16)).f296807b;
    }

    public final View h() {
        View viewInflate = LayoutInflater.from(d().getContext()).inflate(R.layout.atd, (ViewGroup) d(), false);
        View viewFindViewById = viewInflate.findViewById(R.id.agn);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/mini/FinderMiniWindowFloatLayoutRatioAdapter", "createEmptyItemView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/view/mini/FinderMiniWindowFloatLayoutRatioAdapter", "createEmptyItemView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = viewInflate.findViewById(R.id.f40021a75);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/mini/FinderMiniWindowFloatLayoutRatioAdapter", "createEmptyItemView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/mini/FinderMiniWindowFloatLayoutRatioAdapter", "createEmptyItemView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = viewInflate.findViewById(R.id.ozb);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/mini/FinderMiniWindowFloatLayoutRatioAdapter", "createEmptyItemView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/mini/FinderMiniWindowFloatLayoutRatioAdapter", "createEmptyItemView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return viewInflate;
    }
}
