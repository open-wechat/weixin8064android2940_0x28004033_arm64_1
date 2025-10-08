package i22;

import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;

/* loaded from: classes2.dex */
public final class f0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266310d;

    public f0(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC) {
        this.f266310d = finderMusicTopicHeaderUIC;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f266310d.f96051g = null;
    }
}
