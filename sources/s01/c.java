package s01;

import com.tencent.wechat.aff.IlinkAuthKeeper;
import oh5.f0;
import wq4.r5;

/* loaded from: classes2.dex */
public final class c implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final c f351306a = new c();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        IlinkAuthKeeper ilinkAuthKeeper = IlinkAuthKeeper.getInstance();
        com.tencent.mm.protobuf.g gVar = ((r5) fVar.f66523d).f408744d;
        kotlin.jvm.internal.o.d(gVar);
        ilinkAuthKeeper.notifyGetAuthCodeComplete(i17, gVar.i());
        return f0.f319900a;
    }
}
