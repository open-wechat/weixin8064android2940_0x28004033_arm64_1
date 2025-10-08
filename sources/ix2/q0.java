package ix2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class q0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s0 f274962d;

    public q0(s0 s0Var) {
        this.f274962d = s0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "group solitatire repeat dialog ok", null);
        GroupSolitatireEditUI.M6(this.f274962d.f274965d);
    }
}
