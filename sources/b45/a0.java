package b45;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ui.rc;

/* loaded from: classes7.dex */
public final class a0 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ds2.t f11961a;

    public a0(ds2.t tVar) {
        this.f11961a = tVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("Retr_ForwardExtraText")) == null) {
            stringExtra = "";
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_group_to_do", intent != null ? intent.getBooleanExtra("KSendGroupToDo", false) : false);
        ds2.t tVar = this.f11961a;
        com.tencent.mm.ui.widget.dialog.g gVar = tVar.f215825a;
        if (gVar != null) {
            gVar.a(i16 == -1, stringExtra, 0);
        }
        ds2.x xVar = tVar.f215826b;
        if (xVar != null) {
            xVar.a(i16 == -1, stringExtra, bundle);
        }
        DialogInterface.OnDismissListener onDismissListener = tVar.f215828d;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(null);
        }
    }
}
