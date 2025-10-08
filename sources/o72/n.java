package o72;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import d05.u;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.f0;
import ph5.n0;
import pp2.f5;
import wq4.ji1;
import zd2.v0;

/* loaded from: classes3.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f317089d;

    /* renamed from: e, reason: collision with root package name */
    public int f317090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f317091f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f317092g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f317091f = qVar;
        this.f317092g = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f317091f, this.f317092g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317090e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q qVar = this.f317091f;
            FinderObject finderObject2 = ((v0) qVar.business(v0.class)).f444180m;
            String string = (finderObject2 == null || (objectDesc2 = finderObject2.getObjectDesc()) == null || (liveDesc = objectDesc2.getLiveDesc()) == null) ? null : liveDesc.getString(0);
            if ((string == null || string.length() == 0) && ((finderObject = ((v0) qVar.business(v0.class)).f444180m) == null || (objectDesc = finderObject.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) n0.X(media)) == null || (string = finderMedia.getUrl()) == null)) {
                string = "";
            }
            ((v0) qVar.business(v0.class)).O3(string);
            String str = string != null ? string : "";
            if (!((v0) qVar.business(v0.class)).Y3() && !((v0) qVar.business(v0.class)).d5()) {
                return this.f317092g;
            }
            if (str.length() == 0) {
                return null;
            }
            this.f317089d = str;
            this.f317090e = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            c0 c0Var = new c0();
            gj0.c cVarA = new m1((ij0.e) ((oh5.n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(str, f40.f119622f));
            m mVar = new m(c0Var, rVar);
            cVarA.getClass();
            cVarA.f247285d = mVar;
            cVarA.f();
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (Bitmap) obj;
    }
}
