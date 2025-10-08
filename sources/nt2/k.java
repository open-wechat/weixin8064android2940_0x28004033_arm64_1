package nt2;

import bv4.n0;
import com.tencent.mm.ui.gallery.BaseMediaTabActivity;
import lq1.v;
import oh5.f0;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f314627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qq1.c f314628e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i16, qq1.c cVar) {
        super(1);
        this.f314627d = i16;
        this.f314628e = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        BaseMediaTabActivity baseMediaTabActivity = (BaseMediaTabActivity) obj;
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.xd(baseMediaTabActivity, 12, 3, false);
        aVar.Wd(baseMediaTabActivity, "publish_source_scene", Integer.valueOf(this.f314627d));
        aVar.Ld(baseMediaTabActivity, this.f314628e);
        return f0.f319900a;
    }
}
