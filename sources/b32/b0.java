package b32;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import dz0.w6;
import pp2.f5;
import wq4.kl2;
import wq4.kt0;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Context f11533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context) {
        super(1);
        this.f11533d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kl2 resp = (kl2) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderRouterApi", "type " + resp.getInteger(1) + " qrcode_generator_version " + resp.getInteger(2), null);
        int integer = resp.getInteger(1);
        Context context = this.f11533d;
        if (integer == 1) {
            Intent intent = new Intent();
            kt0 kt0Var = (kt0) resp.getCustom(3);
            intent.putExtra("feed_object_id", kt0Var != null ? Long.valueOf(kt0Var.getLong(0)) : null);
            kt0 kt0Var2 = (kt0) resp.getCustom(3);
            intent.putExtra("key_share_open_image_source_ref_comment_id", kt0Var2 != null ? Long.valueOf(kt0Var2.getLong(1)) : null);
            intent.putExtra("key_need_related_list", false);
            intent.putExtra("business_type", 0);
            ((w6) ((f5) bv4.n0.c(f5.class))).Rb(55, 45, 25, intent);
            ((f5) bv4.n0.c(f5.class)).getClass();
            a1.f11528a.w(context, intent, false);
        } else {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(R.string.giz);
            b4Var.c();
        }
        return oh5.f0.f319900a;
    }
}
