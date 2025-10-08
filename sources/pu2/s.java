package pu2;

import com.tencent.stubs.logger.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f330767d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f330767d = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f330767d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s sVar = (s) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x xVar = this.f330767d;
        String str = xVar.f330782f;
        if (str != null) {
            oh5.g gVar = xVar.f330784h;
            List listSb = ((hu2.h) gVar.getValue()).Sb(str, 400);
            long jI2 = ((hu2.h) gVar.getValue()).I2(str);
            Log.i("GameChatRoom.ChatroomMemberViewModel", "getMemberFromLocal localMemberNum = " + jI2);
            int i16 = 0;
            boolean z16 = jI2 > 400;
            ArrayList arrayList = new ArrayList(ph5.d0.q(listSb, 10));
            for (Object obj2 : listSb) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                hu2.g gVar2 = (hu2.g) obj2;
                arrayList.add(i16 == 0 ? new fu2.c(new oh5.l(Boolean.TRUE, "\u5176\u4ed6\u6210\u5458"), gVar2.y0(), false, 201, 4, null) : i16 == listSb.size() + (-1) ? new fu2.c(null, gVar2.y0(), z16, 201, 1, null) : new fu2.c(null, gVar2.y0(), false, 201, 5, null));
                i16 = i17;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!xVar.f330785i.contains(((fu2.c) next).f233647b.f233652a)) {
                    arrayList2.add(next);
                }
            }
            xVar.f330780d.postValue(fu2.b.a(xVar.B3(), null, null, null, new oh5.l(Boolean.TRUE, arrayList2), 7, null));
        }
        return f0.f319900a;
    }
}
