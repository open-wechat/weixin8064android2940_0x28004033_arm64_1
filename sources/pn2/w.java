package pn2;

import android.graphics.Rect;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import c75.s0;
import java.util.List;

/* loaded from: classes2.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f329055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f329056e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f329057f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(List list, ViewGroup viewGroup, s0 s0Var) {
        super(0);
        this.f329055d = list;
        this.f329056e = viewGroup;
        this.f329057f = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        List list = this.f329055d;
        View view = (View) list.get(2);
        f0 f0Var = f0.f329013a;
        if (view != null) {
            this.f329056e.getGlobalVisibleRect(new Rect());
            f0Var.d(view);
        }
        View view2 = (View) list.get(1);
        if (view2 != null) {
            f0Var.b(view2, (4 & 2) != 0 ? 150L : 150L, (4 & 4) != 0 ? 150L : 0L);
        }
        View view3 = (View) list.get(0);
        if (view3 != null) {
            f0Var.b(view3, 170L, 170L);
        }
        Object systemService = this.f329057f.f20431e.getSystemService("vibrator");
        if (systemService instanceof Vibrator) {
            if (Build.VERSION.SDK_INT >= 26) {
                ((Vibrator) systemService).vibrate(VibrationEffect.createOneShot(10L, 255));
            } else {
                ((Vibrator) systemService).vibrate(10L);
            }
        }
        return oh5.f0.f319900a;
    }
}
