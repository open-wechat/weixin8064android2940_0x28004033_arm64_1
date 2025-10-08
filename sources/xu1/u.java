package xu1;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes.dex */
public final class u implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f427666d;

    public u(Context context) {
        this.f427666d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.putExtra("key_emoji_panel_type", 1);
        oq4.l.j(this.f427666d, "emoji", ".ui.EmojiCustomUI", intent, null);
    }
}
