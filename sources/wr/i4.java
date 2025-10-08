package wr;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.NotifyNewFriendRequestEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.ul;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes9.dex */
public class i4 extends com.tencent.mm.sdk.event.n {
    public i4() {
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v25 */
    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
        ?? r26;
        String str;
        Notification notificationB;
        int i16;
        n7 n7Var = n7.f50963f;
        int iR0 = yv0.w.aa().R0();
        ul ulVar = ((NotifyNewFriendRequestEvent) iEvent).f51895g;
        int i17 = ulVar.f214261c;
        String str2 = ulVar.f214259a;
        String strC = com.tencent.mm.smiley.g.b().c(ulVar.f214260b);
        if (n7.f50968n == null) {
            n7.f50968n = new ql.z(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        n7.f50968n.getClass();
        Notification notification = new Notification();
        notification.icon = R.drawable.icon;
        notification.when = System.currentTimeMillis();
        notification.flags = 16;
        Intent intent = new Intent();
        intent.setClassName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI");
        intent.setFlags(335544320);
        PendingIntent activity = PendingIntent.getActivity(com.tencent.mm.sdk.platformtools.a3.f181960a, 0, intent, eo.g0.a(134217728));
        if (i17 == 1 || i17 == 2) {
            String string = i17 == 1 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hbd) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hbe);
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
            Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str2);
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hay);
            String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fbr);
            Intent intent2 = new Intent();
            intent2.setClassName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.plugin.subapp.ui.friend.FMessageTransferUI");
            intent2.putExtra("friend_message_transfer_username", str2);
            intent2.setAction("friend_message_ignore_" + str2);
            PendingIntent activity2 = PendingIntent.getActivity(com.tencent.mm.sdk.platformtools.a3.f181960a, 0, intent2, eo.g0.a(134217728));
            Intent intent3 = new Intent();
            intent3.setClassName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.plugin.subapp.ui.friend.FMessageTransferUI");
            intent3.putExtra("friend_message_transfer_username", str2);
            intent3.setAction("friend_message_accept_" + str2);
            PendingIntent activity3 = PendingIntent.getActivity(com.tencent.mm.sdk.platformtools.a3.f181960a, 0, intent3, eo.g0.a(134217728));
            ((com.tencent.mm.booter.notification.x) n8.f()).getClass();
            r26 = 0;
            str = str2;
            notificationB = com.tencent.mm.booter.notification.l0.f60595a.f60598a.f60592a.b(notification, R.drawable.c7v, 1, activity, strC, string, strC + string, bitmapA, R.drawable.ccb, string2, activity2, R.drawable.cca, string3, activity3, str);
            i16 = 2;
        } else {
            String string4 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hbc);
            if (iR0 > 2) {
                strC = strC + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hb_, Integer.valueOf(iR0));
            }
            Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(R.drawable.c7v));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/app/WorkerProfile", "callbackOfNotifyNewFriendRequestEvent", "(Lcom/tencent/mm/autogen/events/NotifyNewFriendRequestEvent;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/app/WorkerProfile", "callbackOfNotifyNewFriendRequestEvent", "(Lcom/tencent/mm/autogen/events/NotifyNewFriendRequestEvent;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            ((com.tencent.mm.booter.notification.x) n8.f()).getClass();
            notificationB = com.tencent.mm.booter.notification.l0.f60595a.f60598a.f60592a.c(notification, R.drawable.c7v, 1, activity, strC, string4, strC + string4, bitmapDecodeResource, str2);
            i16 = 2;
            r26 = 0;
            str = str2;
        }
        notificationB.priority = i16;
        if (str != null) {
            n7.f50966i = (str.hashCode() & 16777215) | 2130706432;
        } else {
            n7.f50966i = 2130706432;
        }
        ((com.tencent.mm.booter.notification.x) n8.f()).m(n7.f50966i, notificationB, r26);
        if (iR0 == 0) {
            return true;
        }
        StringBuilder sb6 = n7.f50967m;
        sb6.append(n7.f50966i + ",");
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("notify_newfriend_prep", r26).edit().putString("notify_newfriend_prep", sb6.toString()).commit();
        return true;
    }
}
