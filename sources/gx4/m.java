package gx4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.half.NotificationHalfScreenChattingUIC;
import com.tencent.mm.ui.chatting.ia;
import com.tencent.mm.ui.chatting.va;
import com.tencent.mm.ui.conversation.OpenImKefuServiceChattingUI;
import cy4.d0;
import cy4.g0;
import cy4.z;
import d05.j0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

@cv4.b
/* loaded from: classes7.dex */
public final class m extends w implements wm.o {
    public Class aa(int i16) {
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? ia.class : cy4.a.class : z.class : g0.class : d0.class : va.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Class da(Context context, String str, Intent intent, Intent intent2, Class cls) {
        Class cls2;
        if (d3.g4(str)) {
            intent2.setClass(context, OpenImKefuServiceChattingUI.class);
            Serializable serializableExtra = intent2.getSerializableExtra("KHalfScreenUIC");
            cls2 = serializableExtra instanceof Class ? (Class) serializableExtra : null;
            return cls2 == null ? va.class : cls2;
        }
        if (!intent.getBooleanExtra("key_is_expand_half_screen", false)) {
            m2.j("MicroMsg.ChattingCompactService", "startHalfScreenAct", null);
            intent2.setClass(context, ChattingUI.class);
            Serializable serializableExtra2 = intent2.getSerializableExtra("KHalfScreenUIC");
            cls2 = serializableExtra2 instanceof Class ? (Class) serializableExtra2 : null;
            return cls2 == null ? ia.class : cls2;
        }
        m2.j("MicroMsg.ChattingCompactService", "startHalfScreenAct isExpandHalfScreen: true", null);
        if (cls == null) {
            cls = ChattingUI.class;
        }
        intent2.setClass(context, cls);
        Serializable serializableExtra3 = intent2.getSerializableExtra("KHalfScreenUIC");
        cls2 = serializableExtra3 instanceof Class ? (Class) serializableExtra3 : null;
        return cls2 == null ? NotificationHalfScreenChattingUIC.class : cls2;
    }

    public final void fa(Intent intent, Intent intent2, Class cls, Context context) {
        if (kotlin.jvm.internal.o.b(cls, cy4.a.class)) {
            intent.addFlags(4194304);
        }
        if (intent2.getBooleanExtra("kHalfScreenClearTop", true)) {
            intent.addFlags(67108864);
        }
        if (context instanceof Activity) {
            return;
        }
        intent.addFlags(268435456);
    }

    public void ga(Context activity, String talkerName, Intent extraData) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(talkerName, "talkerName");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        Intent intent = new Intent();
        intent.putExtra("finish_direct", true);
        intent.putExtras(extraData);
        Class clsDa = da(activity, talkerName, extraData, intent, null);
        j0.a(intent, clsDa);
        fa(intent, extraData, clsDa, activity);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/compat/ChattingCompatService", "startHalfChatting", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/chatting/compat/ChattingCompatService", "startHalfChatting", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
