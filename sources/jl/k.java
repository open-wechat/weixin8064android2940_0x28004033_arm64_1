package jl;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import dv0.c1;
import dv0.d1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import oh5.f0;
import s53.d0;

/* loaded from: classes7.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f280844d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(d0 d0Var) {
        super(0);
        this.f280844d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList;
        d0 d0Var = this.f280844d;
        if (d0Var != null && (arrayList = d0Var.f351946c) != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i8 i8Var = (i8) it.next();
                if (i8Var.J0() == 1) {
                    HashMap map = d1.f216285a;
                    int iS0 = i8Var.S0();
                    if (iS0 == 2 || iS0 == 5) {
                        HashMap map2 = d1.f216285a;
                        synchronized (map2) {
                            g73.a aVar = new g73.a(i8Var.getMsgId(), i8Var.V0());
                            c1 c1Var = (c1) map2.get(aVar);
                            if (c1Var != null && c1Var.f216267a && c1Var.f216269c == -1) {
                                map2.remove(aVar);
                                m2.j("MMRevoke.RevokeMsgManager", "onMsgSendFinished() called remove msgIdTalker:" + aVar + " , status:" + iS0 + " preStatus:" + c1Var, null);
                            }
                        }
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
