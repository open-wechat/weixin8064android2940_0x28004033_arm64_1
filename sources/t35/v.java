package t35;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;

/* loaded from: classes7.dex */
public final class v implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f360718d;

    public v(y yVar) {
        this.f360718d = yVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
        talkRoomServerEvent.f52222g.f213550b = true;
        talkRoomServerEvent.e();
        y yVar = this.f360718d;
        yVar.p(yVar.f360721e.v());
    }
}
