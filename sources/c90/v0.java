package c90;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import d35.d1;
import d35.f3;
import d35.j4;
import d35.l2;
import d35.l3;
import d35.v4;
import d35.w2;
import d90.g1;
import java.util.List;
import nt0.w1;

@cv4.b
/* loaded from: classes.dex */
public final class v0 extends bv4.w implements g1 {
    public Intent aa(Activity activity, String title, String chatroomName, List memberList, String quoteFromMember) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
        kotlin.jvm.internal.o.g(memberList, "memberList");
        kotlin.jvm.internal.o.g(quoteFromMember, "quoteFromMember");
        Intent intent = new Intent();
        intent.putExtra("titile", title);
        intent.putExtra("chatroomName", chatroomName);
        intent.putExtra("msgQuoteName", quoteFromMember);
        intent.putExtra("block_contact", w1.s());
        d05.j0.a(intent, c35.n.class);
        d05.j0.a(intent, c35.z.class);
        d05.j0.a(intent, e35.k.class);
        d05.j0.a(intent, j4.class);
        d05.j0.a(intent, c35.g0.class);
        d05.j0.a(intent, f3.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, l2.class);
        return intent;
    }

    public Intent da(Activity activity, String title, List memberList) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(memberList, "memberList");
        Intent intent = new Intent();
        intent.putExtra("titile", title);
        intent.putExtra("custom_contact", x8.c1(memberList, ","));
        intent.putExtra("already_select_contact", x8.c1(memberList, ","));
        intent.putExtra("need_show_all_selected", true);
        intent.putExtra("list_attr", 64);
        intent.putExtra("KEY_NEED_SEAR_HEADER", false);
        intent.putExtra("key_confirm_menu_name", activity.getResources().getString(R.string.df7));
        d05.j0.a(intent, d35.b.class);
        d05.j0.a(intent, d35.o0.class);
        d05.j0.a(intent, v4.class);
        d05.j0.a(intent, d1.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, l2.class);
        return intent;
    }
}
