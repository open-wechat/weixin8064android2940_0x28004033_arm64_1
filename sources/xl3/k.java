package xl3;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class k extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ cm3.i f424723d;

    /* renamed from: e */
    public final /* synthetic */ o f424724e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(cm3.i iVar, o oVar) {
        super(2);
        this.f424723d = iVar;
        this.f424724e = oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        if (((Number) obj2).intValue() != 0) {
            cm3.i iVar = this.f424723d;
            if (iVar.C) {
                m2.e("MicroMsg.RingtonePlayerFlow", "onPlayMusicError, try switch to video!", null);
                r64.a aVar = iVar.f25276a;
                if (aVar != null) {
                    aVar.f342882r = null;
                }
                iVar.m(false);
                o oVar = this.f424724e;
                oVar.E3();
                oVar.B3(iVar);
            }
        }
        return f0.f319900a;
    }
}
