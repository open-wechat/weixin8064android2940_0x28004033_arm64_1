package b12;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import vz1.d2;
import vz1.o1;
import wq4.zk0;

/* loaded from: classes7.dex */
public class x implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f10938a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zk0 f10939b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f10940c;

    public x(d2 d2Var, zk0 zk0Var, Context context) {
        this.f10938a = d2Var;
        this.f10939b = zk0Var;
        this.f10940c = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() throws ClassNotFoundException {
        Intent intent = new Intent();
        intent.putExtra("key_detail_info_id", this.f10938a.field_localId);
        intent.putExtra("key_detail_data_id", this.f10939b.T);
        intent.putExtra("show_share", false);
        ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
        o1.C0(this.f10940c, ".ui.FavImgGalleryUI", intent, null);
    }
}
