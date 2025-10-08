package cv1;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI;

/* loaded from: classes3.dex */
public final class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiCaptureUI f206405d;

    public i(EmojiCaptureUI emojiCaptureUI) {
        this.f206405d = emojiCaptureUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog, int i16) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        dialog.dismiss();
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        AppCompatActivity context = this.f206405d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
