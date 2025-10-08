package ho1;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingChooseConvUI;
import com.tencent.mm.ui.halfscreen.MMHalfScreenMaxHeightDialogFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class w {
    public w(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, Bundle jumpChatArg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(jumpChatArg, "jumpChatArg");
        String[] stringArray = jumpChatArg.getStringArray("u");
        long[] longArray = jumpChatArg.getLongArray("m");
        int i16 = jumpChatArg.getInt("t");
        if (stringArray != null && longArray != null) {
            if (!(stringArray.length == 0) && stringArray.length == longArray.length) {
                if (stringArray.length == 1) {
                    Intent intentPutExtra = new Intent().setClassName(context, "com.tencent.mm.ui.chatting.ChattingUI").putExtra("msg_local_id", longArray[0]).putExtra("finish_direct", true).putExtra("show_search_chat_content_result", true).putExtra("need_hight_item", true).putExtra("Chat_User", stringArray[0]);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intentPutExtra);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/clean/CleanService$Companion", "jumpChat", "(Landroid/content/Context;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/clean/CleanService$Companion", "jumpChat", "(Landroid/content/Context;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    int i17 = CleanChattingChooseConvUI.f90325g;
                    j15.c cVar = new j15.c();
                    cVar.f276078a.f276079a = context;
                    cVar.a("com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingChooseConvUI");
                    cVar.d(new Intent().putExtra("u", stringArray).putExtra("m", longArray).putExtra("t", i16));
                    cVar.b(MMHalfScreenMaxHeightDialogFragment.class);
                    cVar.f();
                }
                vl1.x.q(27, 0L, 1L);
                return;
            }
        }
        throw new IllegalArgumentException(jumpChatArg.toString());
    }
}
