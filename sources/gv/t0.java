package gv;

import android.app.Activity;
import android.widget.Toast;

/* loaded from: classes.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f256333d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(Activity activity) {
        super(0);
        this.f256333d = activity;
    }

    @Override // di5.a
    public Object invoke() {
        Toast.makeText(this.f256333d, "SCL PROCESS DEAD! RECREATION START! (Only show in debug env)", 1).show();
        return oh5.f0.f319900a;
    }
}
