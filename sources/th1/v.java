package th1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlinx.coroutines.q2;

/* loaded from: classes7.dex */
public final class v extends h0 {

    /* renamed from: i, reason: collision with root package name */
    public long f364542i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.wechat.aff.affroam.g f364543m;

    /* renamed from: n, reason: collision with root package name */
    public yg1.h f364544n;

    /* renamed from: o, reason: collision with root package name */
    public q2 f364545o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // th1.h0
    public void K3() {
        M3();
    }

    @Override // th1.h0
    public void L3(z item, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        t tVar = new t(this, item, i16);
        if (this.f364544n != null) {
            tVar.invoke();
        } else {
            d05.e.launchUI$default(this, null, null, new r(this, tVar, null), 3, null);
        }
    }

    public final void M3() {
        d05.e.launch$default(this, null, null, new l(this, r3.g(getActivity(), getString(R.string.mwe), true, 3, new m(this)), null), 3, null);
    }

    @Override // th1.h0, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        long longExtra = getIntent().getLongExtra("packageId", -1L);
        this.f364542i = longExtra;
        if (longExtra < 0) {
            m2.e(d05.o.TAG, "Invalid package id = " + this.f364542i, null);
            ft4.f fVarJ3 = J3();
            if (fVarJ3 != null) {
                fVarJ3.v(new c(null, 1, null));
                return;
            }
            return;
        }
        com.tencent.wechat.aff.affroam.g gVarK = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.k(longExtra);
        if (gVarK != null) {
            this.f364543m = gVarK;
            this.f364545o = d05.e.launch$default(this, null, null, new q(this, null), 3, null);
            super.onCreate(bundle);
            return;
        }
        m2.e(d05.o.TAG, "Fail to get package by id = " + this.f364542i, null);
        ft4.f fVarJ32 = J3();
        if (fVarJ32 != null) {
            fVarJ32.v(new c(null, 1, null));
        }
    }
}
