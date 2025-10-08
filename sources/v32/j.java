package v32;

import ah0.v;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.plugin.finder.convert.me;
import com.tencent.mm.plugin.finder.convert.xe;
import com.tencent.mm.plugin.finder.feed.bg;
import com.tencent.mm.protocal.protobuf.FinderObject;
import d05.z;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import pp2.c7;
import wq4.jp1;
import x52.nl;

/* loaded from: classes2.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f378013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f378014e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f378015f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xe f378016g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f378017h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, FinderObject finderObject, xe xeVar, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f378014e = context;
        this.f378015f = finderObject;
        this.f378016g = xeVar;
        this.f378017h = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f378014e, this.f378015f, this.f378016g, this.f378017h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objD3;
        jp1 liveInfo;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f378013d;
        long j16 = 0;
        FinderObject finderObject = this.f378015f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.f378014e;
            kotlin.jvm.internal.o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c7 c7Var = (c7) zVar.a((AppCompatActivity) context).c(c7.class);
            long id6 = finderObject.getId();
            String objectNonceId = finderObject.getObjectNonceId();
            jp1 liveInfo2 = finderObject.getLiveInfo();
            long j17 = liveInfo2 != null ? liveInfo2.getLong(0) : 0L;
            Context context2 = this.f378014e;
            this.f378013d = 1;
            objD3 = ((bg) c7Var).D3(id6, objectNonceId, j17, context2, this);
            if (objD3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objD3 = obj;
        }
        oh5.l lVar = (oh5.l) objD3;
        boolean zBooleanValue = ((Boolean) lVar.f319908e).booleanValue();
        String str = (String) lVar.f319907d;
        if (zBooleanValue || ((Number) ((o32.g) ((oh5.n) nl.f420509n2).getValue()).p()).intValue() == 1) {
            s0 s0Var = this.f378017h.f369882d.f369890i;
            Integer num = s0Var != null ? new Integer(s0Var.getAdapterPosition()) : null;
            if (finderObject != null && (liveInfo = finderObject.getLiveInfo()) != null) {
                j16 = liveInfo.getLong(0);
            }
            Long l16 = new Long(j16);
            Integer num2 = new Integer(6);
            xe xeVar = this.f378016g;
            xeVar.getClass();
            v.V(new me(num, xeVar, l16, num2, str));
        }
        return f0.f319900a;
    }
}
