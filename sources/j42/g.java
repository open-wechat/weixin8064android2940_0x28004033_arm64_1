package j42;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import wq4.xy0;

/* loaded from: classes2.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f276620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xy0 f276621e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Activity activity, xy0 xy0Var) {
        super(1);
        this.f276620d = activity;
        this.f276621e = xy0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("FinderExt", "jumpLiteApp result:" + zBooleanValue, null);
        Activity activity = this.f276620d;
        if (zBooleanValue) {
            x3.i(new ue.d(new f(activity)), 800L);
        } else {
            h.e(activity, this.f276621e.getString(3));
        }
        return oh5.f0.f319900a;
    }
}
