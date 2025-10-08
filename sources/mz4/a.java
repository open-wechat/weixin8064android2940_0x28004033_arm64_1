package mz4;

import bv4.n0;
import com.tencent.mm.modelmulti.BizScreenshotMsgInfo;
import com.tencent.mm.storage.d3;
import d30.o0;
import k30.h;
import k30.i;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.k;
import oh5.f0;
import vj.v6;
import xt.s;

/* loaded from: classes3.dex */
public final class a implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f307851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f307852e;

    public a(o0 o0Var, String str) {
        this.f307851d = o0Var;
        this.f307852e = str;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        o0 o0Var;
        un4.e eVar;
        BizScreenshotMsgInfo bizScreenshotMsgInfoA;
        if (((h) obj).f285962a == i.f285966d && (eVar = (o0Var = this.f307851d).f207691m) != null) {
            String strK = eVar.k();
            if (!(strK == null || strK.length() == 0) && (bizScreenshotMsgInfoA = BizScreenshotMsgInfo.f67108m.a(o0Var.f207691m)) != null) {
                ((s) ((v6) n0.c(v6.class))).fa(bizScreenshotMsgInfoA, d3.E4(this.f307852e) ? 2 : 1, 1);
            }
        }
        return f0.f319900a;
    }
}
