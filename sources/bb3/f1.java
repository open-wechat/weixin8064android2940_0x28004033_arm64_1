package bb3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.mv.ui.MusicMvRouterUI;

/* loaded from: classes3.dex */
public final class f1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvRouterUI f14021d;

    public f1(MusicMvRouterUI musicMvRouterUI) {
        this.f14021d = musicMvRouterUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f14021d.finish();
    }
}
