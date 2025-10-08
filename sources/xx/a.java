package xx;

import android.content.DialogInterface;
import com.tencent.mm.feature.ecs.gift.ui.EcsGiftExclusiveSelectContactUI;

/* loaded from: classes7.dex */
public final class a implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EcsGiftExclusiveSelectContactUI f428136d;

    /* renamed from: e */
    public final /* synthetic */ String f428137e;

    public a(EcsGiftExclusiveSelectContactUI ecsGiftExclusiveSelectContactUI, String str) {
        this.f428136d = ecsGiftExclusiveSelectContactUI;
        this.f428137e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = EcsGiftExclusiveSelectContactUI.G;
        this.f428136d.n7(this.f428137e);
    }
}
