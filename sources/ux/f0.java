package ux;

import android.content.Context;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.Map;

/* loaded from: classes4.dex */
public final class f0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f376555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r3 f376556e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f376557f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o0 f376558g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f376559h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Map f376560i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f376561m;

    public f0(String str, r3 r3Var, di5.a aVar, o0 o0Var, String str2, Map map, Context context) {
        this.f376555d = str;
        this.f376556e = r3Var;
        this.f376557f = aVar;
        this.f376558g = o0Var;
        this.f376559h = str2;
        this.f376560i = map;
        this.f376561m = context;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithLoading, cgi response, orderId: " + this.f376555d + ", errType: " + i16 + ", errCode: " + i17 + ", errMsg: " + str, null);
        ((rd5.t0) rd5.t0.f344539d).B(new e0(this.f376556e, i16, i17, this.f376557f, this.f376558g, this.f376559h, oVar, this.f376560i, this.f376561m, this.f376555d));
        return 0;
    }
}
