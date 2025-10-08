package wl2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import pp2.f5;
import wq4.hd0;
import y42.i0;

/* loaded from: classes2.dex */
public final class b extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f393408d;

    /* renamed from: e, reason: collision with root package name */
    public hd0 f393409e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f393408d = "Finder.ShareEcSourceUIC";
    }

    public final void B3() {
        m2.j(this.f393408d, "registerInterceptor", null);
        ((i0) d05.u.f207372a.e(f5.class).a(i0.class)).f429563g = new a(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        long longExtra = getIntent().getLongExtra("feed_object_id", 0L);
        String stringExtra = getIntent().getStringExtra("key_ec_source");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (longExtra != 0) {
            if (stringExtra.length() == 0) {
                return;
            }
            hd0 hd0Var = new hd0();
            hd0Var.set(0, Long.valueOf(longExtra));
            hd0Var.set(1, stringExtra);
            this.f393409e = hd0Var;
            B3();
            StringBuilder sb6 = new StringBuilder("onCreate ecSourceReqStruct ");
            hd0 hd0Var2 = this.f393409e;
            sb6.append(ah0.v.t(hd0Var2 != null ? hd0Var2.getLong(0) : 0L));
            sb6.append(", ");
            hd0 hd0Var3 = this.f393409e;
            sb6.append(hd0Var3 != null ? hd0Var3.getString(1) : null);
            m2.j(this.f393408d, sb6.toString(), null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        m2.j(this.f393408d, "unregisterInterceptor", null);
        ((i0) d05.u.f207372a.e(f5.class).a(i0.class)).f429563g = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        B3();
    }
}
