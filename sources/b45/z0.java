package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.MMCreateChatroomUI;

/* loaded from: classes.dex */
public class z0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f12483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMCreateChatroomUI f12484e;

    public z0(MMCreateChatroomUI mMCreateChatroomUI, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f12484e = mMCreateChatroomUI;
        this.f12483d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f12484e.f197578J = false;
        this.f12483d.a();
    }
}
