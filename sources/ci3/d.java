package ci3;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rd5.t0;
import rg0.j1;

/* loaded from: classes3.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f23905d;

    public d(f fVar) {
        this.f23905d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Boolean boolValueOf = Boolean.valueOf(j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, true));
        m2.j("MicroMsg.MMRecordUI", "save pic ,imageState : %s", boolValueOf);
        Boolean bool = (Boolean) this.f23905d.f23908e.a().b("KEY_PHOTO_IS_EDITED_BOOLEAN", Boolean.TRUE);
        if (!boolValueOf.booleanValue() || !bool.booleanValue()) {
            ((t0) t0.f344539d).g(new c(this));
        }
        co.a.makeText(a3.f181960a, this.f23905d.f23907d.getResources().getString(R.string.f47106c62, mt4.c.d()), 1).show();
        ((Activity) this.f23905d.f23907d).finish();
    }
}
