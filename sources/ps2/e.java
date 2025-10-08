package ps2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import y45.g2;

/* loaded from: classes9.dex */
public final class e implements g2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f330529d;

    public e(m mVar) {
        this.f330529d = mVar;
    }

    @Override // y45.g2
    public final void B3(int i16, int i17, int i18, int i19) {
        AppCompatActivity activity = this.f330529d.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).hideVKB();
    }
}
