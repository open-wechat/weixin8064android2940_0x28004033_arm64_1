package u52;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f370109e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f370109e = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f370109e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        androidx.lifecycle.o lifecycle;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370108d;
        o oVar = this.f370109e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            androidx.lifecycle.y yVarD = oVar.d(oVar.f370118b.getView());
            if (yVarD != null && (lifecycle = yVarD.getLifecycle()) != null) {
                lifecycle.a(oVar.f370128l);
            }
            this.f370108d = 1;
            obj = o.a(oVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FinderObject finderObject = (FinderObject) obj;
        if (finderObject != null) {
            oVar.f370120d = FinderItem.Companion.a(finderObject, 0);
            o.b(oVar);
            o.c(oVar);
        }
        return f0.f319900a;
    }
}
