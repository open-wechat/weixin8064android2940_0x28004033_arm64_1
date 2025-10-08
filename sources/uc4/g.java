package uc4;

import android.os.Bundle;
import oh5.f0;
import tb4.r1;
import ui3.y;

/* loaded from: classes7.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f372123d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n nVar) {
        super(1);
        this.f372123d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        f fVar = this.f372123d.f372137g;
        if (fVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("EDIT_PHOTO_DOODLE_PENCIL_INDEX_INT", iIntValue);
            ((r1) fVar).f363299a.l(y.I1, bundle);
        }
        return f0.f319900a;
    }
}
