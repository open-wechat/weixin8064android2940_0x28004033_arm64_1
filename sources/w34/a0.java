package w34;

import android.content.DialogInterface;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;

/* loaded from: classes3.dex */
public class a0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TalkRoomUI f388814d;

    public a0(TalkRoomUI talkRoomUI) {
        this.f388814d = talkRoomUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        n8.b().q().w(144641, Integer.valueOf(x8.j1((Integer) n8.b().q().l(144641, null), 0) + 1));
        this.f388814d.onBackPressed();
    }
}
