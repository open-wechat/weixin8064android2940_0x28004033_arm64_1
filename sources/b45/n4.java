package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class n4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12223d;

    public n4(SelectConversationUI selectConversationUI) {
        this.f12223d = selectConversationUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SelectConversationUI selectConversationUI = this.f12223d;
        super/*com.tencent.mm.ui.contact.MMBaseSelectContactUI*/.g7();
        selectConversationUI.hideVKB();
    }
}
