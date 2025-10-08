package dz0;

import android.content.Context;
import android.provider.Settings;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.di;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z1 f217539d = new z1();

    public z1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        di.H = Settings.System.getInt(com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver(), "accelerometer_rotation", 1) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoOrientationUIC", "checkSysAllowRotate: systemEnableLandscape = " + di.H, null);
        wo.f fVar = wo.f.f394063a;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        new SparseArray();
        ArrayList arrayList = (ArrayList) fVar.a().get(0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            fVar.a().put(0, arrayList);
        }
        if (arrayList.size() == 0) {
            ArrayList arrayList2 = new ArrayList();
            for (int i16 = 0; i16 < 10; i16++) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.bxe, (ViewGroup) null);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                e32.b bVar = new e32.b(viewInflate);
                oj.o0(bVar.f218139f.getPaint(), 0.8f);
                com.tencent.mm.sdk.platformtools.m2.j("TextDanmakuRender", "onCreateViewHolder: cost = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                arrayList2.add(bVar);
            }
            com.tencent.mm.sdk.platformtools.m2.j("DanmakuHolderPool", "preloadTextDanmakuHolder: size = " + arrayList2.size(), null);
            zs4.b.g(new wo.d(arrayList2));
        }
        return oh5.f0.f319900a;
    }
}
