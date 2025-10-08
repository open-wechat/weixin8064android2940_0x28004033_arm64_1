package hf2;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import wq4.jn0;

/* loaded from: classes2.dex */
public final class e extends gf2.e {

    /* renamed from: g */
    public final /* synthetic */ g f261117g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, AppCompatActivity appCompatActivity, String str) {
        super(appCompatActivity, str);
        this.f261117g = gVar;
    }

    @Override // gf2.e
    public boolean w() {
        jn0 jn0Var = (jn0) this.f261117g.f11289d;
        return jn0Var != null && jn0Var.f402549g == 2;
    }

    @Override // gf2.e
    public boolean x() {
        g gVar = this.f261117g;
        jn0 jn0Var = (jn0) gVar.f11289d;
        if ((jn0Var != null ? Long.valueOf(jn0Var.f402565z) : null) == null) {
            return false;
        }
        com.tencent.mm.protobuf.f fVar = gVar.f11289d;
        jn0 jn0Var2 = (jn0) fVar;
        if (jn0Var2 != null && jn0Var2.f402565z == 0) {
            return false;
        }
        jn0 jn0Var3 = (jn0) fVar;
        return jn0Var3 != null && jn0Var3.f402549g == 1;
    }

    @Override // gf2.e
    public void y() {
        Intent intent = new Intent();
        intent.putExtra("key_member_preview_mode", 1);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).zf(this.f261117g.getContext(), intent, this.f237977f);
    }

    @Override // gf2.e
    public void z() {
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxaliteb80deceef4f3f04a8643952c529d5471");
        StringBuilder sb6 = new StringBuilder("pages/detail/main?resourceId=");
        g gVar = this.f261117g;
        jn0 jn0Var = (jn0) gVar.f11289d;
        sb6.append(ah0.v.t(jn0Var != null ? jn0Var.f402565z : 0L));
        sb6.append("&action=unsubscribe&scene=finder_member_topright");
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, sb6.toString());
        bundle.putBoolean("isHalfScreen", false);
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
        bundle.putDouble("heightPercent", 1.0d);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(gVar.getContext(), bundle, true, false, new d());
    }
}
