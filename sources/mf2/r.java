package mf2;

import android.content.Intent;
import android.view.MenuItem;
import b32.s1;
import com.tencent.mm.plugin.finder.assist.s6;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberPreviewUI;
import java.util.Arrays;
import kotlinx.coroutines.h2;
import tw4.t4;

/* loaded from: classes.dex */
public final class r implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMemberPreviewUI f304822d;

    public r(FinderMemberPreviewUI finderMemberPreviewUI) {
        this.f304822d = finderMemberPreviewUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        FinderMemberPreviewUI context = this.f304822d;
        if (itemId == 10002) {
            int i17 = FinderMemberPreviewUI.f114475s;
            context.getClass();
            s1 s1VarB = b32.h.f11556a.b(context.f114476q);
            if (s1VarB != null) {
                kotlin.jvm.internal.o.g(context, "context");
                if (xp2.d.f425846a.a(oa.a.SHARE)) {
                    return;
                }
                kotlinx.coroutines.l.d(h2.f293122d, null, null, new s6(s1VarB, context, null), 3, null);
                return;
            }
            return;
        }
        if (itemId != 10004) {
            return;
        }
        String username = context.f114476q;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        String str = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=%d&user_ID=%s", Arrays.copyOf(new Object[]{87, username}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
