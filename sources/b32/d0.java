package b32;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class d0 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11540a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f11541b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f11542c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f11543d;

    public d0(int i16, Context context, Intent intent, boolean z16) {
        this.f11540a = i16;
        this.f11541b = context;
        this.f11542c = intent;
        this.f11543d = z16;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() {
        boolean z16 = this.f11543d;
        Intent intent = this.f11542c;
        Context context = this.f11541b;
        int i16 = this.f11540a;
        if (i16 < 0 || !(context instanceof Activity)) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Je(context, intent, z16);
        } else {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ie((Activity) context, intent, i16, z16);
        }
        yo3.l.INSTANCE.b(540999685);
    }
}
