package cv1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI;

/* loaded from: classes3.dex */
public final class j implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiCaptureUI f206406d;

    public j(EmojiCaptureUI emojiCaptureUI) {
        this.f206406d = emojiCaptureUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog, int i16) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        dialog.dismiss();
        this.f206406d.finish();
    }
}
