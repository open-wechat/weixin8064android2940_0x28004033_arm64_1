package g72;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import oh5.f0;

/* loaded from: classes9.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f236571d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar) {
        super(1);
        this.f236571d = wVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            w wVar = this.f236571d;
            d0.h(wVar, false, 1, null);
            int i16 = c4.f198366n;
            Context context = wVar.f111497e;
            b4 b4Var = new b4(context);
            b4Var.f198353c = context.getString(R.string.mnc);
            b4Var.c();
        } else {
            m2.e("LiveKtvVoiceSettingPanel", "stop play song failed", null);
        }
        return f0.f319900a;
    }
}
