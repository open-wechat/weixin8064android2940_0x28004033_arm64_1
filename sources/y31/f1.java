package y31;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ui.AppBrandRedirectUI;

/* loaded from: classes8.dex */
public class f1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f428969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f428970e;

    public f1(h1 h1Var, Context context, di5.l lVar) {
        this.f428969d = context;
        this.f428970e = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Context context = this.f428969d;
        Intent intent = new Intent(context, (Class<?>) AppBrandRedirectUI.class);
        intent.putExtra("key_from_scene", 0);
        ue.h.a(context).j(intent, new e1(this));
    }
}
