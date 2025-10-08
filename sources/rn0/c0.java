package rn0;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public final class c0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f347241a = new c0();

    @Override // a65.a
    public Object call(Object obj) {
        Boolean bool = (Boolean) obj;
        r3 r3Var = e0.f347253a;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        e0.f347253a = null;
        Boolean boolValueOf = Boolean.valueOf(bool.booleanValue() & e0.f347254b);
        e0.f347254b = false;
        return boolValueOf;
    }
}
