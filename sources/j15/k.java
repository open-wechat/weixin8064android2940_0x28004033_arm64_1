package j15;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;

/* loaded from: classes9.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMHalfScreenDialogFragment f276089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(MMHalfScreenDialogFragment mMHalfScreenDialogFragment) {
        super(0);
        this.f276089d = mMHalfScreenDialogFragment;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = new Intent();
        Bundle bundle = this.f276089d.f195648e.f295155d;
        if (bundle == null) {
            bundle = new Bundle();
        }
        intent.putExtras(bundle);
        return intent;
    }
}
