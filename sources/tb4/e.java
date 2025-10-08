package tb4;

import android.os.Bundle;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n f363084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n nVar) {
        super(1);
        this.f363084d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            n nVar = this.f363084d;
            ui3.z zVar = nVar.f289929d;
            ui3.y yVar = ui3.y.W1;
            Bundle bundle = new Bundle();
            bundle.putBoolean("EDIT_VLOG_TRACK_CROP_CONFIRM", nVar.f363211u);
            zVar.l(yVar, bundle);
        }
        return oh5.f0.f319900a;
    }
}
