package w94;

import android.content.DialogInterface;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.WXOpenBusinessView;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.sdk.platformtools.a3;
import cs.s0;
import ds.r0;

/* loaded from: classes9.dex */
public final class d implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Bundle f389981d;

    /* renamed from: e */
    public final /* synthetic */ String f389982e;

    public d(Bundle bundle, String str) {
        this.f389981d = bundle;
        this.f389982e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        ql3.f.INSTANCE.c(17080, 43, 1);
        Bundle bundle = this.f389981d;
        WXOpenBusinessView.Resp resp = new WXOpenBusinessView.Resp(bundle);
        ((s0) ((r0) n0.c(r0.class))).getClass();
        resp.toBundle(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = this.f389982e;
        args.bundle = bundle;
        args.flags = 268435456;
        k1.g(bundle);
        k1.h(bundle);
        MMessageActV2.send(a3.f181960a, args);
    }
}
