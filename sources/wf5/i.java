package wf5;

import android.content.DialogInterface;
import com.tencent.xweb.debug.FragmentPlugin;
import gg5.b1;

/* loaded from: classes6.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FragmentPlugin f391798d;

    public i(FragmentPlugin fragmentPlugin) {
        this.f391798d = fragmentPlugin;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        b1.b(this.f391798d.getContext(), "xweb_debug_info", u.e());
    }
}
