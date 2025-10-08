package be3;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.palm.ui.PalmPrintFrontUI;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes13.dex */
public final class d0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PalmPrintFrontUI f14725d;

    public d0(PalmPrintFrontUI palmPrintFrontUI) {
        this.f14725d = palmPrintFrontUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog, int i16) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        dialog.dismiss();
        ae3.g gVar = ae3.g.f2712a;
        AppCompatActivity context = this.f14725d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gVar.i(context, CodecError.RESET_CODECEXCEPTION, "ERR_PALM_CAMERA_PERSSION_CHECK", (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
    }
}
