package bb3;

import com.tencent.mm.plugin.mv.ui.MusicMvRouterUI;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.f72;
import wq4.lh4;

/* loaded from: classes2.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvRouterUI f14016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(MusicMvRouterUI musicMvRouterUI, Continuation continuation) {
        super(2, continuation);
        this.f14016d = musicMvRouterUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f14016d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        byte[] byteArrayExtra;
        FinderObjectDesc objectDesc;
        f72 mvInfo;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = false;
        try {
            byteArrayExtra = this.f14016d.getIntent().getByteArrayExtra("key_track_data");
        } catch (Exception unused) {
        }
        if (byteArrayExtra == null) {
            return Boolean.FALSE;
        }
        lh4 lh4Var = new lh4();
        lh4Var.parseFrom(byteArrayExtra);
        FinderObject finderObject = (FinderObject) lh4Var.getCustom(0);
        if (finderObject != null && (objectDesc = finderObject.getObjectDesc()) != null && (mvInfo = objectDesc.getMvInfo()) != null && mvInfo.getInteger(6) == 1) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
