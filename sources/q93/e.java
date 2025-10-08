package q93;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import rd5.t0;
import wq4.yf4;

/* loaded from: classes9.dex */
public final class e implements c93.d {

    /* renamed from: a */
    public final /* synthetic */ i f333992a;

    /* renamed from: b */
    public final /* synthetic */ MultiTaskInfo f333993b;

    /* renamed from: c */
    public final /* synthetic */ yf4 f333994c;

    /* renamed from: d */
    public final /* synthetic */ View f333995d;

    public e(i iVar, MultiTaskInfo multiTaskInfo, yf4 yf4Var, View view) {
        this.f333992a = iVar;
        this.f333993b = multiTaskInfo;
        this.f333994c = yf4Var;
        this.f333995d = view;
    }

    @Override // c93.d
    public void c(Bitmap bitmap, int i16) {
        ((t0) t0.f344539d).B(new d(this.f333992a, this.f333993b, this.f333994c, this.f333995d));
    }

    @Override // c93.d
    public void e(Bitmap bitmap, boolean z16, int i16) {
    }

    @Override // c93.d
    public void f(int i16) {
        ((t0) t0.f344539d).B(new c(this.f333992a, this.f333993b, this.f333994c, this.f333995d));
    }
}
