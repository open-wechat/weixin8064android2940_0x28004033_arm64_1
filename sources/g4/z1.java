package g4;

import android.view.ViewParent;

/* loaded from: classes6.dex */
public final /* synthetic */ class z1 extends kotlin.jvm.internal.m implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final z1 f235980d = new z1();

    public z1() {
        super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((ViewParent) obj).getParent();
    }
}
