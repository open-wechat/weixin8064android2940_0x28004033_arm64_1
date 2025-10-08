package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;

/* loaded from: classes9.dex */
public class e0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz0.a f340994d;

    public e0(BindLinkedInUI bindLinkedInUI, oz0.a aVar) {
        this.f340994d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f340994d);
    }
}
