package dc4;

import android.os.Bundle;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f209999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(p pVar) {
        super(1);
        this.f209999d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            p pVar = this.f209999d;
            ui3.z zVar = pVar.f289929d;
            ui3.y yVar = ui3.y.W1;
            Bundle bundle = new Bundle();
            bundle.putBoolean("EDIT_VLOG_TRACK_CROP_CONFIRM", pVar.f210061w);
            zVar.l(yVar, bundle);
        }
        return oh5.f0.f319900a;
    }
}
