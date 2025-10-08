package bs0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager;
import j1.p4;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.v64;

/* loaded from: classes6.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f17586d;

    /* renamed from: e */
    public Object f17587e;

    /* renamed from: f */
    public int f17588f;

    /* renamed from: g */
    public final /* synthetic */ MMMusicManager f17589g;

    /* renamed from: h */
    public final /* synthetic */ MJMusicInfo f17590h;

    /* renamed from: i */
    public final /* synthetic */ String f17591i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MMMusicManager mMMusicManager, MJMusicInfo mJMusicInfo, String str, Continuation continuation) {
        super(2, continuation);
        this.f17589g = mMMusicManager;
        this.f17590h = mJMusicInfo;
        this.f17591i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f17589g, this.f17590h, this.f17591i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        rs0.h hVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f17588f;
        MMMusicManager mMMusicManager = this.f17589g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ((p4) mMMusicManager.f65639g).setValue(this.f17590h);
            rs0.h hVar2 = mMMusicManager.f65642m;
            if (hVar2 != null) {
                this.f17588f = 1;
                if (hVar2.d(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                MMMusicManager mMMusicManager2 = (MMMusicManager) this.f17587e;
                hVar = (rs0.h) this.f17586d;
                ResultKt.throwOnFailure(obj);
                mMMusicManager = mMMusicManager2;
                mMMusicManager.f65642m = hVar;
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterator it = mMMusicManager.f65641i.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(String.valueOf(((v64) next).f412285d), this.f17591i)) {
                break;
            }
        }
        v64 v64Var = (v64) next;
        String str = v64Var != null ? v64Var.f412288g : null;
        if (str == null) {
            str = "";
        }
        hVar = new rs0.h(str, 0L, 0L, 4, null);
        if (!((Boolean) ((p4) mMMusicManager.f65640h).getValue()).booleanValue()) {
            this.f17586d = hVar;
            this.f17587e = mMMusicManager;
            this.f17588f = 2;
            if (hVar.c(this) == aVar) {
                return aVar;
            }
        }
        mMMusicManager.f65642m = hVar;
        return oh5.f0.f319900a;
    }
}
