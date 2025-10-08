package gq;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes.dex */
public final class k implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f255226a;

    public k(Context context) {
        this.f255226a = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra("key_emoji_panel_type", 1);
            oq4.l.j(this.f255226a, "emoji", ".ui.EmojiCustomUI", intent, null);
        }
    }
}
