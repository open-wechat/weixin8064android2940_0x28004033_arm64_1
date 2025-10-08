package wd2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import qb2.nc;
import wq4.a02;
import wq4.al2;

/* loaded from: classes2.dex */
public final class u5 extends UIComponent {

    /* renamed from: d */
    public final String f391122d;

    /* renamed from: e */
    public final sf2.s2 f391123e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f391122d = "FinderLiveVisitorEndDataUIC";
        this.f391123e = new sf2.s2();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar == null) {
            getActivity().finish();
            return;
        }
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("nearby_live_jump_live_end_page_report_obj_key");
        al2 al2Var = new al2();
        if (byteArrayExtra == null) {
            al2Var = null;
        } else {
            try {
                al2Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        String str = this.f391122d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onCreateBefore, reportObj = " + al2Var, null);
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("nearby_live_jump_live_end_page_base_report_info_key");
        a02 a02Var = new a02();
        if (byteArrayExtra2 == null) {
            a02Var = null;
        } else {
            try {
                a02Var.parseFrom(byteArrayExtra2);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "onCreateBefore, reportBaseInfo = " + a02Var, null);
        nc ncVar2 = nc.f334681a;
        this.f391123e.a(eVar, nc.D, al2Var, a02Var);
    }
}
