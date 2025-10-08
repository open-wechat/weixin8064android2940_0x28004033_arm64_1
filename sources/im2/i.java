package im2;

import com.tencent.mm.plugin.finder.storage.ld0;
import wq4.mt0;

/* loaded from: classes2.dex */
public final class i extends b {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.r f270974i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ld0 ld0Var, com.tencent.mm.protobuf.g gVar, int i16, di5.r rVar) {
        super(ld0Var, gVar, i16);
        this.f270974i = rVar;
    }

    @Override // im2.b
    public void e(int i16, int i17, String str, mt0 mt0Var) {
        super.e(i16, i17, str, mt0Var);
        di5.r rVar = this.f270974i;
        if (rVar != null) {
            rVar.E(Integer.valueOf(i16), Integer.valueOf(i17), str, mt0Var);
        }
    }
}
