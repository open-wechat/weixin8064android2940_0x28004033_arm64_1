package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;
import java.util.Map;

/* loaded from: classes10.dex */
public class d implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseEmojiStoreUI f92523d;

    public d(BaseEmojiStoreUI baseEmojiStoreUI) {
        this.f92523d = baseEmojiStoreUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        Map map = BaseEmojiStoreUI.I;
        this.f92523d.getClass();
        rg0.j1.n().f345592b.c(413);
    }
}
