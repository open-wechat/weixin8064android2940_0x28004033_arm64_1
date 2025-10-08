package u52;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ld2.g2;
import oh5.f0;
import org.json.JSONException;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370114d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f370115e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f370116f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f370116f = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n nVar = new n(this.f370116f, continuation);
        nVar.f370115e = obj;
        return nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        Object objA;
        x0 x0Var;
        jp1 liveInfo;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370114d;
        o oVar = this.f370116f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var2 = (x0) this.f370115e;
            m2.j(oVar.f370119c, "on resume", null);
            this.f370115e = x0Var2;
            this.f370114d = 1;
            objA = o.a(oVar, this);
            if (objA == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (x0) this.f370115e;
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        FinderObject finderObject = (FinderObject) objA;
        if (finderObject != null) {
            jp1 liveInfo2 = finderObject.getLiveInfo();
            Long l16 = liveInfo2 != null ? new Long(liveInfo2.getLong(0)) : null;
            FinderItem finderItem = oVar.f370120d;
            if (!kotlin.jvm.internal.o.b(l16, (finderItem == null || (liveInfo = finderItem.getLiveInfo()) == null) ? null : new Long(liveInfo.getLong(0)))) {
                oVar.f370120d = FinderItem.Companion.a(finderObject, 0);
                o.b(oVar);
            }
        }
        if (oVar.f370122f.getPlayer() == null) {
            m2.j(oVar.f370119c, "create new player", null);
            NearbyLivePreviewView nearbyLivePreviewView = oVar.f370122f;
            int iR = yh0.c.R(false);
            yh0.c cVar = new yh0.c(nearbyLivePreviewView.getContext(), (iR == 5 || iR == 6) ? 2 : 0, false);
            cVar.d(true);
            cVar.E(new qg2.g(nearbyLivePreviewView));
            cVar.G(xh0.y.f423711x, 18);
            g2 g2Var = g2.f297647a;
            String str = oVar.f370119c;
            FinderItem finderItem2 = oVar.f370120d;
            cVar.C(g2.c(g2Var, str, true, finderItem2 != null ? finderItem2.getLiveInfo() : null, null, 0, 0, 56, null));
            cVar.K(0);
            nearbyLivePreviewView.setPlayer(cVar);
        }
        boolean zIsPlaying = oVar.f370122f.isPlaying();
        f0 f0Var = f0.f319900a;
        if (!zIsPlaying) {
            o.c(oVar);
            return f0Var;
        }
        m2.e(oVar.f370119c, x0Var + " try start play when playing", null);
        return f0Var;
    }
}
