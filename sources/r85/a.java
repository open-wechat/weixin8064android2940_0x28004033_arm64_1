package r85;

import android.content.Context;
import android.content.Intent;
import b35.a0;
import b35.g1;
import b35.i;
import bv4.n0;
import c90.r0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d05.j0;
import d35.d1;
import d35.f3;
import d35.j4;
import d35.l2;
import d35.l3;
import d35.s;
import d35.s3;
import d35.w2;
import d90.e1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.p0;

/* loaded from: classes.dex */
public final class a extends e0.b {
    @Override // e0.b
    public Intent a(Context context, Object obj) {
        List input = (List) obj;
        o.g(context, "context");
        o.g(input, "input");
        ((r0) ((e1) n0.c(e1.class))).getClass();
        Intent intent = new Intent(context, (Class<?>) MvvmContactListUI.class);
        intent.putExtra("titile", context.getString(R.string.f49204ob3));
        intent.putExtra("list_type", 0);
        h5.e();
        intent.putExtra("list_attr", h5.g(h5.f193828d, 256, 512));
        String strC1 = x8.c1(input, ",");
        if (strC1 != null) {
            intent.putExtra("always_select_contact", strC1);
        }
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 7);
        intent.putExtra("menu_mode", 1);
        intent.putExtra("recommend_chatroom", true);
        intent.putExtra("too_many_member_tip_string", context.getString(R.string.lfn));
        intent.putExtra("too_many_member_tip_ok_string", context.getString(R.string.l_e));
        intent.putExtra("max_limit_num", 14 - input.size());
        intent.putExtra("block_contact", x8.J1(h5.c(), ","));
        j0.a(intent, d1.class);
        j0.a(intent, a0.class);
        j0.a(intent, g1.class);
        j0.a(intent, i.class);
        j0.a(intent, s3.class);
        j0.a(intent, j4.class);
        j0.a(intent, s.class);
        j0.a(intent, f3.class);
        j0.a(intent, l3.class);
        j0.a(intent, w2.class);
        j0.a(intent, l2.class);
        j0.a(intent, d.class);
        return intent;
    }

    @Override // e0.b
    public Object c(int i16, Intent intent) {
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("Select_Contact") : null;
        return (i16 != -1 || stringArrayListExtra == null) ? p0.f327427d : stringArrayListExtra;
    }
}
