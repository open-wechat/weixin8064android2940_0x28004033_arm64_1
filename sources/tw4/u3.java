package tw4;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMLimitedClearEditTextWithPhoto;

/* loaded from: classes.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMLimitedClearEditTextWithPhoto f367810d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(MMLimitedClearEditTextWithPhoto mMLimitedClearEditTextWithPhoto) {
        super(0);
        this.f367810d = mMLimitedClearEditTextWithPhoto;
    }

    @Override // di5.a
    public Object invoke() {
        MMLimitedClearEditTextWithPhoto mMLimitedClearEditTextWithPhoto = this.f367810d;
        mMLimitedClearEditTextWithPhoto.getPreviewPhotoCloseBtn();
        return (ImageView) mMLimitedClearEditTextWithPhoto.findViewById(R.id.to9);
    }
}
