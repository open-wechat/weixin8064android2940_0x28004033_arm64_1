package j52;

import android.app.Activity;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f277132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f277133e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(Activity activity, di5.l lVar) {
        super(1);
        this.f277132d = activity;
        this.f277133e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        di5.l lVar = this.f277133e;
        if (zBooleanValue) {
            Activity activity = this.f277132d;
            u7.h(activity, activity.getResources().getString(R.string.mao));
            lVar.invoke(Boolean.TRUE);
        } else {
            lVar.invoke(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
