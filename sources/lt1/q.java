package lt1;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public final class q implements xu0.k {

    /* renamed from: a */
    public final /* synthetic */ SpringLuckyEggActivity f300379a;

    public q(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300379a = springLuckyEggActivity;
    }

    @Override // xu0.k
    public final void a(String str, View view, Bitmap bitmap, Object[] objArr) {
        if (bitmap == null) {
            int i16 = SpringLuckyEggActivity.f92061o;
            SpringLuckyEggActivity springLuckyEggActivity = this.f300379a;
            mv0.d0 d0Var = (mv0.d0) springLuckyEggActivity.P6().f300337r.getValue();
            if (d0Var != null) {
                String str2 = d0Var.f307198w;
                if (str2 == null || str2.length() == 0) {
                    return;
                }
                String str3 = (cu1.j.c() + "/egg/") + '/' + d0Var.f307198w;
                if (w6.k(str3)) {
                    z zVar = springLuckyEggActivity.f92064g;
                    if (zVar != null) {
                        zVar.f300404q.post(new p(springLuckyEggActivity, str3));
                    } else {
                        kotlin.jvm.internal.o.o("viewBinding");
                        throw null;
                    }
                }
            }
        }
    }
}
