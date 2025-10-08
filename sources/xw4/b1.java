package xw4;

import android.content.DialogInterface;
import com.tencent.mm.ui.bizchat.BizChatroomInfoUI;

/* loaded from: classes7.dex */
public class b1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatroomInfoUI f428017d;

    public b1(BizChatroomInfoUI bizChatroomInfoUI) {
        this.f428017d = bizChatroomInfoUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f428017d.G = true;
    }
}
