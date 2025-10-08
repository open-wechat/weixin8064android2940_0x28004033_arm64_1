package b32;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class s0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f11609a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f11610b;

    public s0(Intent intent, Context context) {
        this.f11609a = intent;
        this.f11610b = context;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        Context context = this.f11610b;
        if ((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            long id6 = finderObject != null ? finderObject.getId() : 0L;
            Intent intent = this.f11609a;
            intent.putExtra("intent_feed_id", id6);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).hc(context, intent);
        } else {
            a1.g(a1.f11528a, context, fVar.f66521b, fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
