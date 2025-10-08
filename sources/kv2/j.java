package kv2;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.game.luggage.ipc.AddShortcutTask;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;
import wq4.y94;

/* loaded from: classes6.dex */
public class j extends a {
    @Override // kv2.a
    public void a(Context context, e0 e0Var, g4 g4Var, y94 y94Var) {
        String strB = e0Var.K.b();
        Bundle bundle = e0Var.f443453n;
        String string = bundle.getString("shortcut_user_name");
        if (bundle.getBoolean("from_shortcut", false) || x8.K0(strB) || x8.K0(string)) {
            return;
        }
        g4Var.f(y94Var.f415014g, y94Var.f415012e + "__" + y94Var.f415013f);
    }

    @Override // kv2.a
    public void b(Context context, e0 e0Var, y94 y94Var) {
        String string = e0Var.f443453n.getString("shortcut_user_name");
        String strB = e0Var.K.b();
        if (x8.K0(string) || x8.K0(strB)) {
            return;
        }
        AddShortcutTask addShortcutTask = new AddShortcutTask();
        addShortcutTask.f131156f = string;
        addShortcutTask.f131157g = strB;
        addShortcutTask.f131159i = new i(this, addShortcutTask, e0Var, context);
        addShortcutTask.d();
    }
}
