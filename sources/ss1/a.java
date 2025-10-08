package ss1;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DialogInterface.OnClickListener f358586d;

    /* renamed from: e */
    public final /* synthetic */ PBool f358587e;

    /* renamed from: f */
    public final /* synthetic */ String f358588f;

    public a(k kVar, DialogInterface.OnClickListener onClickListener, PBool pBool, String str) {
        this.f358586d = onClickListener;
        this.f358587e = pBool;
        this.f358588f = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        DialogInterface.OnClickListener onClickListener = this.f358586d;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i16);
        }
        this.f358587e.value = true;
        vs1.a.b(15, com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.v.CTRL_INDEX, 1, 23, this.f358588f, "", "");
    }
}
