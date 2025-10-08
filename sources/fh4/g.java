package fh4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class g extends b {
    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(11016);
        arrayList.add(11017);
        arrayList.add(11018);
        return arrayList;
    }

    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) {
        String str;
        try {
            str = new String(bArr, "utf8");
        } catch (UnsupportedEncodingException unused) {
            str = "";
        }
        if (x8.K0(str)) {
            m2.j("MicroMsg.Wear.HttpFriendServer", "error to get username", null);
            return null;
        }
        m2.j("MicroMsg.Wear.HttpFriendServer", "handle friend request %s", str);
        if (i16 == 11016) {
            Intent intent = new Intent();
            intent.setClassName(a3.f181961b, "com.tencent.mm.plugin.subapp.ui.friend.FMessageTransferUI");
            intent.putExtra("friend_message_transfer_username", str);
            intent.setAction("friend_message_accept_".concat(str));
            intent.setFlags(335544320);
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/wear/model/server/HttpFriendServer", "handleData", "(I[B)[B", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/wear/model/server/HttpFriendServer", "handleData", "(I[B)[B", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (i16 == 11017) {
            Intent intent2 = new Intent();
            intent2.setClassName(a3.f181961b, "com.tencent.mm.plugin.subapp.ui.friend.FMessageTransferUI");
            intent2.putExtra("friend_message_transfer_username", str);
            intent2.setAction("friend_message_ignore_".concat(str));
            intent2.setFlags(335544320);
            Context context2 = a3.f181960a;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/wear/model/server/HttpFriendServer", "handleData", "(I[B)[B", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/wear/model/server/HttpFriendServer", "handleData", "(I[B)[B", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (i16 == 11018) {
            Intent intent3 = new Intent();
            intent3.setClassName(a3.f181961b, "com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI");
            intent3.setFlags(335544320);
            Context context3 = a3.f181960a;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent3);
            Collections.reverse(arrayList3);
            ie0.a.d(context3, arrayList3.toArray(), "com/tencent/mm/plugin/wear/model/server/HttpFriendServer", "handleData", "(I[B)[B", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(context3, "com/tencent/mm/plugin/wear/model/server/HttpFriendServer", "handleData", "(I[B)[B", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return null;
    }
}
