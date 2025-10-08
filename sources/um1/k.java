package um1;

import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f374318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f374319e;

    public k(boolean z16, MMActivity mMActivity) {
        this.f374318d = z16;
        this.f374319e = mMActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        if (this.f374318d) {
            this.f374319e.finish();
        }
    }
}
