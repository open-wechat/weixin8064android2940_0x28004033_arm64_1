package iq4;

import android.content.DialogInterface;
import android.view.View;
import com.tencent.mm.ui.widget.MMNumberCheckbox;

/* loaded from: classes10.dex */
public final class o implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f272045d;

    public o(View view) {
        this.f272045d = view;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int i16) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        View view = this.f272045d;
        if (view instanceof MMNumberCheckbox) {
            ((MMNumberCheckbox) view).setChecked(false);
        }
    }
}
