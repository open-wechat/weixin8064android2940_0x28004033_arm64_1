package uz4;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.x0;
import java.util.Map;
import pz4.l0;

/* loaded from: classes9.dex */
public final class r implements x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f377276a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f377277b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nx4.c f377278c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f377279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f377280e;

    public r(f0 f0Var, String str, nx4.c cVar, i8 i8Var, Map map) {
        this.f377276a = f0Var;
        this.f377277b = str;
        this.f377278c = cVar;
        this.f377279d = i8Var;
        this.f377280e = map;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public final void a() {
        f0 f0Var = this.f377276a;
        rw0.e.b(11, f0Var.f377212e, f0Var.f377213f, this.f377277b);
        if (l0.f331997a.a()) {
            ix4.l0.b(this.f377278c, this.f377279d, this.f377280e, 11);
        }
    }
}
