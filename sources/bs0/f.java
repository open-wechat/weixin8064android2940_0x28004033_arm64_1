package bs0;

import com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager;
import j1.p4;

/* loaded from: classes6.dex */
public final class f extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MMMusicManager f17614d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MMMusicManager mMMusicManager) {
        super(2);
        this.f17614d = mMMusicManager;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        MMMusicManager mMMusicManager = this.f17614d;
        if (zBooleanValue) {
            rs0.h hVar = mMMusicManager.f65642m;
            if (hVar != null) {
                hVar.a();
            }
        } else {
            rs0.h hVar2 = mMMusicManager.f65642m;
            if (hVar2 != null) {
                hVar2.b();
            }
        }
        ((p4) mMMusicManager.f65640h).setValue(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
