package fm3;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v f231825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(v vVar) {
        super(1);
        this.f231825d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        StringBuilder sb6 = new StringBuilder("onError: ");
        sb6.append(exc != null ? exc.getLocalizedMessage() : null);
        m2.e("MicroMsg.RingtoneServiceHelper", sb6.toString(), null);
        v vVar = this.f231825d;
        vVar.f231872v = false;
        String localizedMessage = exc != null ? exc.getLocalizedMessage() : null;
        if (localizedMessage == null) {
            localizedMessage = "";
        }
        vVar.f231873w = localizedMessage;
        return f0.f319900a;
    }
}
