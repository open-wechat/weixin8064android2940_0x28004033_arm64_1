package c94;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.TingADErrorCode;
import j11.v0;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes13.dex */
public final class h implements v0 {

    /* renamed from: a */
    public final /* synthetic */ di5.l f21056a;

    /* renamed from: b */
    public final /* synthetic */ c0 f21057b;

    /* renamed from: c */
    public final /* synthetic */ h0 f21058c;

    public h(di5.l lVar, c0 c0Var, h0 h0Var) {
        this.f21056a = lVar;
        this.f21057b = c0Var;
        this.f21058c = h0Var;
    }

    @Override // j11.v0
    public void a(int i16, String str) {
        m2.j("MicroMsg.TingAdHelper", "prerender WeApp fail, errCode:" + i16 + ", errMsg:" + str, null);
        l.c(this.f21056a, this.f21057b, this.f21058c, TingADErrorCode.OPEN_FAIL);
        l.f21068a.a(12, null);
    }

    @Override // j11.v0
    public void onSuccess() {
        m2.j("MicroMsg.TingAdHelper", "prerender WeApp success!", null);
    }
}
