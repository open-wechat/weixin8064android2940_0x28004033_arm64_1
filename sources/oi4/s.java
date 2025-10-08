package oi4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes9.dex */
public final class s implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320050d;

    public s(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        this.f320050d = mMFTSImageRecognitionUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f320050d.finish();
    }
}
