package b32;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class q0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f11597a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f11598b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f11599c;

    public q0(Intent intent, a1 a1Var, Context context) {
        this.f11597a = intent;
        this.f11598b = a1Var;
        this.f11599c = context;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        Context context = this.f11599c;
        a1 a1Var = this.f11598b;
        if ((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            Long lValueOf = finderObject != null ? Long.valueOf(finderObject.getId()) : null;
            Intent intent = this.f11597a;
            intent.putExtra("KEY_OBJECT_ID", lValueOf);
            a1Var.y(context, intent);
        } else {
            a1.g(a1Var, context, fVar.f66521b, fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
