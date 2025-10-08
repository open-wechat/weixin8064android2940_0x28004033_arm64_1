package pa0;

import android.app.Activity;
import com.tencent.mm.plugin.ting.view.TingAddToListenEducationDialog;
import gf5.fz;

/* loaded from: classes2.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f326021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fz f326022e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Activity activity, fz fzVar) {
        super(0);
        this.f326021d = activity;
        this.f326022e = fzVar;
    }

    @Override // di5.a
    public Object invoke() {
        Activity activity = this.f326021d;
        try {
            if (!activity.isDestroyed() && !activity.isFinishing()) {
                TingAddToListenEducationDialog tingAddToListenEducationDialog = new TingAddToListenEducationDialog(activity, null);
                fz listenItem = this.f326022e;
                kotlin.jvm.internal.o.g(listenItem, "listenItem");
                tingAddToListenEducationDialog.show();
            }
        } catch (Throwable unused) {
        }
        return oh5.f0.f319900a;
    }
}
