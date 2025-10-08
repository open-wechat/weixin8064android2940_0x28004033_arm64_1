package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.ShareImageSelectorUI;

/* loaded from: classes3.dex */
public class e7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareImageSelectorUI f12070d;

    public e7(ShareImageSelectorUI shareImageSelectorUI) {
        this.f12070d = shareImageSelectorUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f12070d.finish();
    }
}
