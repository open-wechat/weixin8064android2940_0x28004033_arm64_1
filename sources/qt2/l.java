package qt2;

import android.content.DialogInterface;
import android.view.View;
import com.tencent.mm.ui.widget.MMNumberCheckbox;

/* loaded from: classes10.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f339916d;

    public l(a aVar, View view) {
        this.f339916d = view;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        View view = this.f339916d;
        if (view instanceof MMNumberCheckbox) {
            ((MMNumberCheckbox) view).setChecked(false);
        }
    }
}
