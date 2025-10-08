package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class u4 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12379d;

    public u4(SendAppMessageWrapperUI sendAppMessageWrapperUI, String str) {
        this.f12379d = str;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        String str = this.f12379d;
        if (str.isEmpty()) {
            return;
        }
        com.tencent.mm.vfs.w6.h(str);
    }
}
