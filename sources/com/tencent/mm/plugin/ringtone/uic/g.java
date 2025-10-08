package com.tencent.mm.plugin.ringtone.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.List;

/* loaded from: classes9.dex */
public final class g extends UIComponent implements q80.q0 {

    /* renamed from: d */
    public final vl3.l f149074d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149074d = new vl3.l();
    }

    public final void B3() {
        vl3.l lVar = this.f149074d;
        lVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataViewModel", "noMoreDataLoad", null);
        ((kotlinx.coroutines.flow.p2) lVar.f384340d).e(new q80.s0(null, 4));
    }

    public final void C3(List data) {
        kotlin.jvm.internal.o.g(data, "data");
        vl3.l lVar = this.f149074d;
        lVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataViewModel", "bindDataSource " + data.size(), null);
        ((kotlinx.coroutines.flow.p2) lVar.f384340d).e(new q80.s0(data, 3));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        vl3.l lVar = this.f149074d;
        lVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataViewModel", "clearDataSource", null);
        ((kotlinx.coroutines.flow.p2) lVar.f384340d).e(new q80.s0(null, 1));
    }
}
