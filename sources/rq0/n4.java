package rq0;

import com.tencent.maas.moviecomposing.ExportSession;

/* loaded from: classes6.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExportSession f348174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348175e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f348176f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(ExportSession exportSession, c5 c5Var, String str) {
        super(1);
        this.f348174d = exportSession;
        this.f348175e = c5Var;
        this.f348176f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f348174d.a(new m4(this.f348175e, this.f348176f));
        return oh5.f0.f319900a;
    }
}
