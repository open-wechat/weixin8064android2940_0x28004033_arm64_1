package sz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.friend.ui.FindMContactAddUI;

/* loaded from: classes10.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FindMContactAddUI f359720d;

    public d(FindMContactAddUI findMContactAddUI) {
        this.f359720d = findMContactAddUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        FindMContactAddUI findMContactAddUI = this.f359720d;
        findMContactAddUI.f68900y = true;
        findMContactAddUI.finish();
    }
}
