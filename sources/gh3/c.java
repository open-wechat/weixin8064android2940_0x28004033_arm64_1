package gh3;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import tw4.e1;

/* loaded from: classes7.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f247139d;

    public c(h hVar) {
        this.f247139d = hVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Context context = this.f247139d.f247169e;
        fh3.d0.aa(new b(this, e1.P(context, "", context.getString(R.string.hrc), false, false, null)));
    }
}
