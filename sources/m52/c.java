package m52;

import android.app.Activity;
import com.tencent.pigeon.live_multiplatform.LiveSelectNoticeAction;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.rv1;

/* loaded from: classes.dex */
public final class c extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f302681d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f302682e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(di5.a aVar, p pVar) {
        super(3);
        this.f302681d = aVar;
        this.f302682e = pVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        Activity activity = (Activity) obj;
        LiveSelectNoticeAction action = (LiveSelectNoticeAction) obj2;
        rv1 rv1Var = (rv1) obj3;
        o.g(activity, "activity");
        o.g(action, "action");
        activity.finish();
        if (action == LiveSelectNoticeAction.CREATE) {
            this.f302681d.invoke();
        } else {
            this.f302682e.invoke(action, rv1Var);
        }
        return f0.f319900a;
    }
}
