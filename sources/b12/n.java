package b12;

import android.content.Context;
import com.tencent.mm.plugin.fav.ui.r2;
import vz1.d2;
import wq4.um2;

/* loaded from: classes4.dex */
public class n implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f10920a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f10921b;

    public n(d2 d2Var, Context context) {
        this.f10920a = d2Var;
        this.f10921b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        um2 um2Var = this.f10920a.field_favProto.M;
        if (um2Var != null) {
            r2.f95705a.a(this.f10921b, um2Var);
        }
    }
}
