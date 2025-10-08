package uc4;

import android.os.Bundle;
import com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView;
import oh5.f0;
import tb4.d4;
import ui3.y;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ VLogThumbView f372142d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(VLogThumbView vLogThumbView) {
        super(2);
        this.f372142d = vLogThumbView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        cc4.a info = (cc4.a) obj2;
        kotlin.jvm.internal.o.g(info, "info");
        if (!info.e() && info.f22835i >= 0) {
            VLogThumbView vLogThumbView = this.f372142d;
            t onSelectCallback = vLogThumbView.getOnSelectCallback();
            if (onSelectCallback != null) {
                int i16 = info.f22835i;
                Bundle bundle = new Bundle();
                bundle.putInt("EDIT_VLOG_SELECT_TRACK", i16);
                ((d4) onSelectCallback).f363083a.l(y.U1, bundle);
            }
            vLogThumbView.H = info.f22835i;
            vLogThumbView.F = info.c();
            vLogThumbView.G = info.a();
            vLogThumbView.f166078g.w(info.f22835i);
        }
        return f0.f319900a;
    }
}
