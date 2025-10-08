package tw4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMLimitedClearEditTextWithPhoto;

/* loaded from: classes.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MMLimitedClearEditTextWithPhoto f367800d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(MMLimitedClearEditTextWithPhoto mMLimitedClearEditTextWithPhoto) {
        super(0);
        this.f367800d = mMLimitedClearEditTextWithPhoto;
    }

    @Override // di5.a
    public Object invoke() {
        MMLimitedClearEditTextWithPhoto mMLimitedClearEditTextWithPhoto = this.f367800d;
        View viewFindViewById = mMLimitedClearEditTextWithPhoto.findViewById(R.id.to8);
        viewFindViewById.setOnClickListener(new s3(mMLimitedClearEditTextWithPhoto));
        return viewFindViewById;
    }
}
