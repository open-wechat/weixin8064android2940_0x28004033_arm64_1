package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class m4 implements DialogInterface.OnClickListener {
    public m4(SelectConversationUI selectConversationUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
