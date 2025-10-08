package p05;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.jsapi.finder.p0;
import nt0.n8;

/* loaded from: classes7.dex */
public class o implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ vf3.f f323622d;

    /* renamed from: e */
    public final /* synthetic */ p f323623e;

    public o(p pVar, vf3.f fVar) {
        this.f323623e = pVar;
        this.f323622d = fVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f323622d);
        n8.e().s(p0.CTRL_INDEX, this.f323623e.f323626f);
    }
}
