package es0;

import com.tencent.maas.model.MJMusicInfo;
import j1.d5;
import j1.g3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import xs0.o2;

/* loaded from: classes6.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ a1.f1 f223383d;

    /* renamed from: e */
    public final /* synthetic */ d5 f223384e;

    /* renamed from: f */
    public final /* synthetic */ b1 f223385f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(a1.f1 f1Var, d5 d5Var, b1 b1Var, Continuation continuation) {
        super(2, continuation);
        this.f223383d = f1Var;
        this.f223384e = d5Var;
        this.f223385f = b1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f223383d, this.f223384e, this.f223385f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e0 e0Var = (e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        c cVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g3 g3Var = z0.f223601a;
        a1.f1 f1Var = this.f223383d;
        List listB = f1Var.f().b();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listB) {
            a1.q0 q0Var = (a1.q0) ((a1.n) obj2);
            int iMax = Math.max(0, f1Var.f().d() - q0Var.f295a);
            int i16 = q0Var.f295a;
            int i17 = q0Var.f298d;
            if (Math.max(0.0f, 100.0f - ((((float) (iMax + Math.max(0, (i16 + i17) - f1Var.f().f()))) * 100.0f) / ((float) i17))) >= 30.0f) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((MJMusicInfo) ph5.n0.Y(z0.h(this.f223384e), ((a1.q0) ((a1.n) it.next())).f296b));
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            MJMusicInfo mJMusicInfo = (MJMusicInfo) it5.next();
            if (mJMusicInfo != null && (cVar = this.f223385f.f223359j) != null) {
                String musicID = mJMusicInfo.getMusicID();
                kotlin.jvm.internal.o.f(musicID, "getMusicID(...)");
                ms0.j.f306493a.a(((o2) cVar).f427428a.b4().a(), musicID);
            }
        }
        return oh5.f0.f319900a;
    }
}
