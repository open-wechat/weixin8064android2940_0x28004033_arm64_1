package oi4;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320088d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f320088d.findViewById(R.id.ma_);
    }
}
