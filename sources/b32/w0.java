package b32;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class w0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f11668a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f11669b;

    public w0(Intent intent, Context context) {
        this.f11668a = intent;
        this.f11669b = context;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        a1 a1Var = a1.f11528a;
        Context context = this.f11669b;
        if ((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            Long lValueOf = finderObject != null ? Long.valueOf(finderObject.getId()) : null;
            Intent intent = this.f11668a;
            intent.putExtra("KEY_OBJECT_ID", lValueOf);
            a1Var.y(context, intent);
        } else {
            a1.g(a1Var, context, fVar.f66521b, fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
