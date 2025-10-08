package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.ShareImageSelectorUI;

/* loaded from: classes9.dex */
public class h7 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareImageSelectorUI f12129d;

    public h7(ShareImageSelectorUI shareImageSelectorUI) {
        this.f12129d = shareImageSelectorUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        int i16 = ShareImageSelectorUI.f197674n;
        this.f12129d.N6();
    }
}
