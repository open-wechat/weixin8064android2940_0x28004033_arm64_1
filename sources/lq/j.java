package lq;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f299206d;

    public j(n nVar) {
        this.f299206d = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        g0.INSTANCE.c(11596, 3);
        n nVar = this.f299206d;
        intent.setClassName(nVar.f299211a, "com.tencent.mm.plugin.emoji.ui.EmojiCustomUI");
        intent.putExtra("key_emoji_panel_type", 0);
        Activity activity = nVar.f299211a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/emoji/util/EmojiCustomHelper$showOverSizeDialog$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/emoji/util/EmojiCustomHelper$showOverSizeDialog$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
