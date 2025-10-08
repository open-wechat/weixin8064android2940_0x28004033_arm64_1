package dz0;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes6.dex */
public final class p2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f217318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f217319e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f217320f;

    public p2(boolean z16, int i16, Context context) {
        this.f217318d = z16;
        this.f217319e = i16;
        this.f217320f = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f217318d) {
            ((a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Na(10);
        } else {
            ((a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Na(12);
        }
        Intent intent = new Intent();
        intent.putExtra("key_create_scene", 1);
        int i17 = this.f217319e;
        Context context = this.f217320f;
        if (i17 <= 0 || !(context instanceof Activity)) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ob(context, intent);
        } else {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sb((Activity) context, intent, i17);
        }
    }
}
