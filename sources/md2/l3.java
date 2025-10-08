package md2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f304113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f304114e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(boolean z16, Context context) {
        super(0);
        this.f304113d = z16;
        this.f304114e = context;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        if (this.f304113d) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = k4.f304097f;
            if (r3Var2 == null) {
                Context context = this.f304114e;
                k4.f304097f = com.tencent.mm.ui.widget.dialog.r3.g(context, is4.a.r(context, R.string.f9y), false, 2, null);
            } else {
                if ((r3Var2.isShowing() ? false : true) && (r3Var = k4.f304097f) != null) {
                    r3Var.show();
                }
            }
        } else {
            com.tencent.mm.ui.widget.dialog.r3 r3Var3 = k4.f304097f;
            if (r3Var3 != null) {
                r3Var3.dismiss();
            }
            k4.f304097f = null;
        }
        return oh5.f0.f319900a;
    }
}
