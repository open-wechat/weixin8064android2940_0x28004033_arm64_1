package xu1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class k implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ l f427649d;

    public k(l lVar) {
        this.f427649d = lVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l lVar = this.f427649d;
        m2.j(lVar.f427653d, "startStickerPreview: cancel loading", null);
        lVar.f427654e = true;
        lVar.a(false);
    }
}
