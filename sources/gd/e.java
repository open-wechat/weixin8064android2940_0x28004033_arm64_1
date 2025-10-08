package gd;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.u4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ t8 f237488d;

    /* renamed from: e */
    public final /* synthetic */ int[] f237489e;

    /* renamed from: f */
    public final /* synthetic */ boolean[] f237490f;

    /* renamed from: g */
    public final /* synthetic */ int f237491g;

    /* renamed from: h */
    public final /* synthetic */ View f237492h;

    /* renamed from: i */
    public final /* synthetic */ d f237493i;

    public e(d dVar, t8 t8Var, int[] iArr, boolean[] zArr, int i16, View view) {
        this.f237493i = dVar;
        this.f237488d = t8Var;
        this.f237489e = iArr;
        this.f237490f = zArr;
        this.f237491g = i16;
        this.f237492h = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        t8 t8Var = this.f237488d;
        int[] iArrA = u4.a(t8Var);
        int i16 = iArrA[0];
        int[] iArr = this.f237489e;
        if (i16 == iArr[0] || iArrA[1] == iArr[1]) {
            return;
        }
        m2.j("MicroMsg.JsApiSetDeviceOrientation", "setDeviceOrientation layout done width[%d]  height[%d]", Integer.valueOf(i16), Integer.valueOf(iArrA[1]));
        this.f237490f[0] = true;
        t8Var.a(this.f237491g, this.f237493i.o("ok"));
        this.f237492h.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
