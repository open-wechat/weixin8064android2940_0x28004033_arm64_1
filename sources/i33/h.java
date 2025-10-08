package i33;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class h implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ j f266607d;

    public h(j jVar) {
        this.f266607d = jVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m2.j("MBJsApiShowModal", "cancel!", null);
        HashMap map = new HashMap();
        map.put("confirm", Boolean.FALSE);
        map.put("cancel", Boolean.TRUE);
        j jVar = this.f266607d;
        jVar.r().invoke(jVar.l(map));
    }
}
