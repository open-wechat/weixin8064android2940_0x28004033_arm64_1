package ko2;

import android.app.Activity;
import com.tencent.mm.R;
import tw4.u7;
import wq4.xu4;

/* loaded from: classes3.dex */
public final class l implements e10.n {

    /* renamed from: a */
    public final /* synthetic */ s f292666a;

    /* renamed from: b */
    public final /* synthetic */ boolean f292667b;

    public l(s sVar, boolean z16) {
        this.f292666a = sVar;
        this.f292667b = z16;
    }

    @Override // e10.n
    public void a(boolean z16) {
        s sVar = this.f292666a;
        xu4 xu4Var = (xu4) sVar.f292694e.getCustom(10);
        boolean z17 = false;
        if (xu4Var != null && xu4Var.getBoolean(0)) {
            z17 = true;
        }
        if (this.f292667b) {
            Activity activity = sVar.f292692c;
            u7.m(activity, activity.getString(R.string.e0o));
        } else {
            String string = z17 ? sVar.f292692c.getString(R.string.e0k) : sVar.f292692c.getString(R.string.e0j);
            kotlin.jvm.internal.o.d(string);
            u7.m(sVar.f292692c, string);
        }
    }
}
