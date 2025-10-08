package de1;

import android.os.Looper;
import android.os.Message;
import android.text.Selection;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a */
    public final q3 f210311a = new a(this, Looper.getMainLooper());

    /* renamed from: b */
    public volatile d f210312b;

    public void a(CharSequence charSequence, boolean z16) {
        if (charSequence == null) {
            return;
        }
        q3 q3Var = this.f210311a;
        Message messageObtainMessage = q3Var.obtainMessage(1000, Selection.getSelectionEnd(charSequence), 0, charSequence.toString());
        q3Var.removeMessages(1000);
        q3Var.sendMessageDelayed(messageObtainMessage, z16 ? 150L : 0L);
    }
}
