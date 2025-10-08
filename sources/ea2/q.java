package ea2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import zd2.p2;
import zd2.x0;

/* loaded from: classes3.dex */
public final class q extends o {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(tb2.e buContext, da2.c callback) {
        super(buContext, callback);
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // ea2.o, c75.r
    public int e() {
        return R.layout.dkl;
    }

    @Override // ea2.o
    public String n() {
        return "VoiceRoomUserConvert";
    }

    @Override // ea2.o
    public void o(TextView descTv, xd2.p data, boolean z16) {
        kotlin.jvm.internal.o.g(descTv, "descTv");
        kotlin.jvm.internal.o.g(data, "data");
        tb2.e eVar = this.f220020e;
        if (!((x0) eVar.a(x0.class)).O3()) {
            descTv.setVisibility(8);
            return;
        }
        descTv.setVisibility(0);
        if (data.f422741w == 0) {
            descTv.setText(descTv.getContext().getResources().getString(R.string.lza));
            m2.j(this.f220022g, "desc gone, position = 0, userIs = " + data, null);
            return;
        }
        String strG3 = ((p2) eVar.a(p2.class)).G3(data.f422741w);
        if (z16) {
            descTv.setText(descTv.getContext().getResources().getString(R.string.lz_, strG3));
        } else {
            descTv.setText(descTv.getContext().getResources().getString(R.string.lze, strG3));
        }
    }
}
