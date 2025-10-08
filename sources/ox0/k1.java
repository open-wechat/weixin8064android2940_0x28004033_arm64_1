package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import wq4.kd;
import wq4.po4;

/* loaded from: classes4.dex */
public final class k1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f322905d;

    public k1(di5.l lVar) {
        this.f322905d = lVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        kd kdVar;
        zt0.a aVar = (zt0.a) obj;
        if (aVar.f9202a == au0.f.f9194e) {
            StringBuilder sb6 = new StringBuilder("reportLocationCgi ");
            sb6.append(aVar.f9205d);
            sb6.append(' ');
            int i16 = aVar.f9204c;
            sb6.append(i16);
            sb6.append(' ');
            po4 po4Var = (po4) aVar.f9207f;
            sb6.append(po4Var != null ? po4Var.getBaseResponse() : null);
            m2.j("MicroMsg.OpenIMKefuLocationReqHelper", sb6.toString(), null);
            boolean z16 = false;
            if (i16 == 0) {
                if ((po4Var == null || (kdVar = po4Var.BaseResponse) == null || kdVar.f403044d != 0) ? false : true) {
                    z16 = true;
                }
            }
            this.f322905d.invoke(Boolean.valueOf(z16));
        }
        return oh5.f0.f319900a;
    }
}
