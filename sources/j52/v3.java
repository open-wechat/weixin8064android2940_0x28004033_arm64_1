package j52;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper;
import dz0.pa;

/* loaded from: classes.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.t {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f277274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(x3 x3Var) {
        super(6);
        this.f277274d = x3Var;
    }

    @Override // di5.t
    public Object I(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Activity context = (Activity) obj;
        kotlin.jvm.internal.o.g(context, "context");
        pa paVar = (pa) bv4.n0.c(pa.class);
        int i16 = this.f277274d.f277297e;
        ((dz0.d2) paVar).getClass();
        FinderBottomCustomDialogHelper.INSTANCE.showCreateFinderUserDialogOnLiveWithCallback(context, i16, (Intent) obj2, ((Number) obj3).intValue(), (DialogInterface.OnClickListener) obj4, (DialogInterface.OnClickListener) obj5, (DialogInterface.OnDismissListener) obj6);
        return oh5.f0.f319900a;
    }
}
