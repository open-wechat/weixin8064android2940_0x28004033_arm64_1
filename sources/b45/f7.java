package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.ShareImageSelectorUI;

/* loaded from: classes9.dex */
public class f7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareImageSelectorUI f12096d;

    public f7(ShareImageSelectorUI shareImageSelectorUI) {
        this.f12096d = shareImageSelectorUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (ShareImageSelectorUI.f197674n == 1) {
            this.f12096d.O6();
        }
    }
}
