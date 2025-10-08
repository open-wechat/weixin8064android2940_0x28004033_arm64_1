package be3;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.palm.ui.PalmPrintFrontUI;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes13.dex */
public final class c0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PalmPrintFrontUI f14723d;

    public c0(PalmPrintFrontUI palmPrintFrontUI) {
        this.f14723d = palmPrintFrontUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog, int i16) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        dialog.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        PalmPrintFrontUI palmPrintFrontUI = this.f14723d;
        AppCompatActivity context = palmPrintFrontUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        ae3.g gVar = ae3.g.f2712a;
        AppCompatActivity context2 = palmPrintFrontUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        gVar.i(context2, CodecError.RESET_CODECEXCEPTION, "ERR_PALM_CAMERA_PERSSION_CHECK", (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
    }
}
