package ss1;

import android.content.Context;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DialogInterface.OnClickListener f358590d;

    /* renamed from: e */
    public final /* synthetic */ PBool f358591e;

    /* renamed from: f */
    public final /* synthetic */ String f358592f;

    public c(k kVar, DialogInterface.OnClickListener onClickListener, PBool pBool, String str) {
        this.f358590d = onClickListener;
        this.f358591e = pBool;
        this.f358592f = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        DialogInterface.OnClickListener onClickListener = this.f358590d;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i16);
        }
        this.f358591e.value = true;
        vs1.a.b(15, com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.v.CTRL_INDEX, 1, 3, this.f358592f, "", "");
        if (((g70.f) ((h70.j) n0.c(h70.j.class))).ya(a3.f181960a)) {
            return;
        }
        b bVar = new b(this);
        h70.i iVar = (h70.i) n0.c(h70.i.class);
        Context context = a3.f181960a;
        String string = context.getString(R.string.fax);
        String strA = po4.a.a();
        ((g70.f) iVar).getClass();
        RequestFloatWindowPermissionDialog.J6(context, string, bVar, true, strA);
    }
}
