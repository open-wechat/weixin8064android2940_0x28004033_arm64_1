package pa0;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.R;
import vj.ca;

/* loaded from: classes2.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ca f325946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(ca caVar) {
        super(0);
        this.f325946d = caVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ca caVar = this.f325946d;
        Activity activity = caVar.f382986a;
        String string = activity.getResources().getString(R.string.lpk);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = activity.getResources().getString(R.string.lpj);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        com.tencent.mm.ui.widget.snackbar.j.b(string, string2, activity, new d2(caVar, activity), null);
        return oh5.f0.f319900a;
    }
}
