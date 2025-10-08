package fy0;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public static int f234026b;

    /* renamed from: a, reason: collision with root package name */
    public j f234027a;

    public a(ViewGroup viewGroup) throws Resources.NotFoundException {
        if (f234026b == 0) {
            Resources resources = viewGroup.getResources();
            f234026b = resources.getDimensionPixelSize(R.dimen.f37076ss);
            resources.getDimensionPixelOffset(R.dimen.f37081sx);
            resources.getDimensionPixelOffset(R.dimen.f37080sw);
            resources.getDimensionPixelOffset(R.dimen.f37079sv);
            resources.getDimensionPixelOffset(R.dimen.f37082sy);
            resources.getDimensionPixelOffset(R.dimen.f37077st);
        }
    }

    public static a a(ViewGroup viewGroup, f fVar) {
        a aVar = new a(viewGroup);
        j jVar = new j(viewGroup.getContext(), fVar, new k(viewGroup.getWidth() / 2, viewGroup.getHeight() + 400), new hy0.b(viewGroup));
        jVar.f234053p = 0.0f;
        jVar.f234054q = 0.8f;
        jVar.f234055r = -2.0f;
        jVar.f234056s = 1.25f;
        jVar.f234059v = 0.002f;
        jVar.f234060w = 0.0f;
        jVar.E = 3000.0f;
        jVar.F = 500.0f;
        jVar.f234061x = 180;
        jVar.f234062y = 180;
        if (o.f234068a == null) {
            o.f234068a = new n();
        }
        jVar.f234051n = o.f234068a;
        jVar.f234063z = 3.6E-4f;
        jVar.A = 1.8E-4f;
        jVar.e(360.0f);
        aVar.f234027a = jVar;
        return aVar;
    }

    public static a b(ViewGroup viewGroup, f fVar) {
        a aVar = new a(viewGroup);
        j jVar = new j(viewGroup.getContext(), fVar, new k(-100, viewGroup.getHeight() / 2), new hy0.b(viewGroup));
        jVar.f234053p = 0.6f;
        jVar.f234054q = 0.15f;
        jVar.f234055r = -1.0f;
        jVar.f234056s = 0.25f;
        jVar.f234057t = -2.0E-4f;
        jVar.f234058u = 0.0f;
        jVar.f234059v = 0.0015f;
        jVar.f234060w = 0.0f;
        jVar.E = 600.0f;
        jVar.F = 300.0f;
        jVar.f234061x = 180;
        jVar.f234062y = 180;
        if (o.f234068a == null) {
            o.f234068a = new n();
        }
        jVar.f234051n = o.f234068a;
        jVar.f234063z = 3.6E-4f;
        jVar.A = 1.8E-4f;
        jVar.e(360.0f);
        aVar.f234027a = jVar;
        return aVar;
    }

    public static a c(ViewGroup viewGroup, f fVar) {
        a aVar = new a(viewGroup);
        j jVar = new j(viewGroup.getContext(), fVar, new k(viewGroup.getWidth() + 100, viewGroup.getHeight() / 2), new hy0.b(viewGroup));
        jVar.f234053p = -0.6f;
        jVar.f234054q = 0.15f;
        jVar.f234055r = -1.0f;
        jVar.f234056s = 0.25f;
        jVar.f234057t = 2.0E-4f;
        jVar.f234058u = 0.0f;
        jVar.f234059v = 0.0015f;
        jVar.f234060w = 0.0f;
        jVar.E = 600.0f;
        jVar.F = 300.0f;
        jVar.f234061x = 180;
        jVar.f234062y = 180;
        if (o.f234068a == null) {
            o.f234068a = new n();
        }
        jVar.f234051n = o.f234068a;
        jVar.f234063z = 3.6E-4f;
        jVar.A = 1.8E-4f;
        jVar.e(360.0f);
        aVar.f234027a = jVar;
        return aVar;
    }

    public j d(int i16, long j16) {
        j jVar = this.f234027a;
        jVar.f234047j = 0;
        jVar.f234048k = j16;
        float f16 = i16 / 1000.0f;
        jVar.f234049l = f16;
        jVar.f234050m = 1.0f / f16;
        jVar.d();
        jVar.f();
        return jVar;
    }
}
