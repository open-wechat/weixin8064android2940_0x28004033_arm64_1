package b32;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class r0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f11604a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f11605b;

    public r0(Intent intent, Context context) {
        this.f11604a = intent;
        this.f11605b = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        Intent intent = this.f11604a;
        if (i16 == 0 && fVar.f66521b == 0) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            intent.putExtra("feed_object_id", finderObject != null ? finderObject.getId() : 0L);
        }
        xe2.f fVar2 = (xe2.f) bv4.n0.c(xe2.f.class);
        Context context = this.f11605b;
        fVar2.da(context, intent);
        a1.f11528a.q(context, intent);
        return oh5.f0.f319900a;
    }
}
