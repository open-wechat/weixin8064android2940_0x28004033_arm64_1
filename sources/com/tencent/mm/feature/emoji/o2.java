package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public final class o2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f62547a;

    public o2(Context context) {
        this.f62547a = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra("key_emoji_panel_type", 1);
            oq4.l.j(this.f62547a, "emoji", ".ui.EmojiCustomUI", intent, null);
        }
    }
}
