package i1;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class t extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public final int f266157d;

    /* renamed from: e, reason: collision with root package name */
    public final List f266158e;

    /* renamed from: f, reason: collision with root package name */
    public final List f266159f;

    /* renamed from: g, reason: collision with root package name */
    public final u f266160g;

    /* renamed from: h, reason: collision with root package name */
    public int f266161h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f266157d = 5;
        ArrayList arrayList = new ArrayList();
        this.f266158e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f266159f = arrayList2;
        this.f266160g = new u();
        setClipChildren(false);
        v vVar = new v(context);
        addView(vVar);
        arrayList.add(vVar);
        arrayList2.add(vVar);
        this.f266161h = 1;
        setTag(R.id.f41706h04, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        setMeasuredDimension(0, 0);
    }
}
