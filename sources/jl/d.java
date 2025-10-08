package jl;

import com.tencent.mm.autogen.mmdata.rpt.AndroidSendMsgFailStruct;
import com.tencent.mm.storage.i8;
import java.util.HashSet;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;
import ph5.c0;
import sn0.g0;

/* loaded from: classes7.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f280832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g73.a f280833e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f280834f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i8 i8Var, g73.a aVar, f fVar) {
        super(0);
        this.f280832d = i8Var;
        this.f280833e = aVar;
        this.f280834f = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        i8 i8VarK = this.f280832d;
        if (i8VarK == null) {
            g73.a aVar = this.f280833e;
            i8VarK = aVar != null ? g0.U0.k(aVar.a(), aVar.f236580a) : null;
        }
        if (i8VarK != null) {
            f fVar = this.f280834f;
            if (((HashSet) ((n) fVar.f280838g).getValue()).add(Long.valueOf(i8VarK.getMsgId()))) {
                AndroidSendMsgFailStruct androidSendMsgFailStruct = new AndroidSendMsgFailStruct();
                for (kl.g gVar : c0.i(new kl.b(), new kl.i(), new kl.a(), new kl.h())) {
                    if (gVar.b(i8VarK)) {
                        gVar.a(i8VarK, androidSendMsgFailStruct);
                    }
                }
                h73.a aVar2 = (h73.a) fVar.I3().get(i8VarK.getMsgId() + ", " + i8VarK.V0());
                if (aVar2 != null) {
                    if (aVar2.m() == 1) {
                        androidSendMsgFailStruct.f52417i = -99999;
                    } else if (aVar2.getErrCode() == 0) {
                        androidSendMsgFailStruct.f52417i = aVar2.k();
                    } else {
                        androidSendMsgFailStruct.f52417i = aVar2.getErrCode();
                    }
                    androidSendMsgFailStruct.f52418j = androidSendMsgFailStruct.b("ErrMsg", aVar2.getErrMsg(), true);
                }
                androidSendMsgFailStruct.f52421m = 2;
                androidSendMsgFailStruct.k();
                androidSendMsgFailStruct.o();
            }
        }
        return f0.f319900a;
    }
}
