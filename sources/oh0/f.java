package oh0;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import vh5.l;

/* loaded from: classes14.dex */
public final class f extends l implements p {

    /* renamed from: d */
    public /* synthetic */ Object f319501d;

    /* renamed from: e */
    public final /* synthetic */ j f319502e;

    /* renamed from: f */
    public final /* synthetic */ long f319503f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f319504g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, long j16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f319502e = jVar;
        this.f319503f = j16;
        this.f319504g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f319502e, this.f319503f, this.f319504g, continuation);
        fVar.f319501d = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f319501d;
        j jVar = this.f319502e;
        int iGetNoteInfoNum = jVar.f319513b.GetNoteInfoNum(this.f319503f);
        f0 f0Var = f0.f319900a;
        di5.l lVar = this.f319504g;
        if (iGetNoteInfoNum <= 0) {
            m2.e(jVar.f319512a, "GetNoteNums error: " + iGetNoteInfoNum, null);
            if (lVar != null) {
                lVar.invoke(null);
            }
            return f0Var;
        }
        int[] iArr = new int[iGetNoteInfoNum];
        int[] iArr2 = new int[iGetNoteInfoNum];
        int[] iArr3 = new int[iGetNoteInfoNum];
        int[] iArr4 = new int[1];
        int iGetNoteInfo = jVar.f319513b.GetNoteInfo(this.f319503f, iArr, iArr2, new int[iGetNoteInfoNum], iArr3, iArr4);
        String str = jVar.f319512a;
        StringBuilder sb6 = new StringBuilder("GetNoteInfo res: ");
        sb6.append(iGetNoteInfo);
        sb6.append(" numArray: ");
        sb6.append(iArr4[0]);
        sb6.append(" num: ");
        sb6.append(iGetNoteInfoNum);
        m2.j(str, sb6.toString(), null);
        if (iGetNoteInfo != 0) {
            if (lVar != null) {
                lVar.invoke(null);
            }
            return f0Var;
        }
        ArrayList arrayList = new ArrayList(iGetNoteInfoNum);
        for (int i16 = 0; i16 < iGetNoteInfoNum; i16++) {
            arrayList.add(new y82.b());
        }
        for (int i17 = 0; i17 < iGetNoteInfoNum; i17++) {
            ((y82.b) arrayList.get(i17)).f432852a = iArr[i17];
            ((y82.b) arrayList.get(i17)).f432853b = iArr2[i17];
            ((y82.b) arrayList.get(i17)).f432854c = iArr[i17] + iArr2[i17];
            ((y82.b) arrayList.get(i17)).f432855d = iArr3[i17];
        }
        if (y0.h(x0Var) && lVar != null) {
            lVar.invoke(arrayList);
        }
        return f0Var;
    }
}
