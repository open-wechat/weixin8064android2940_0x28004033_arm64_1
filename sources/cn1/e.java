package cn1;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Arrays;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f25384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f25385e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, o oVar) {
        super(1);
        this.f25384d = context;
        this.f25385e = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        byte[] pcmData = (byte[]) obj;
        kotlin.jvm.internal.o.g(pcmData, "pcmData");
        if (gp.b.E() || gp.b.F(this.f25384d, false) || gp.b.H() || p5.fa()) {
            m2.e("MicroMsg.ScreenCastManager", "current is in voip do not allow to send voice ", null);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(pcmData, pcmData.length);
            kotlin.jvm.internal.o.f(bArrCopyOf, "copyOf(...)");
            System.arraycopy(pcmData, 0, bArrCopyOf, 0, pcmData.length);
            Bundle bundle = new Bundle();
            bundle.putByte("data_type", (byte) 2);
            bundle.putByteArray("data_data", bArrCopyOf);
            q3 q3Var = this.f25385e.f25410j;
            if (q3Var != null) {
                Message message = new Message();
                message.setData(bundle);
                q3Var.sendMessage(message);
            }
        }
        return f0.f319900a;
    }
}
