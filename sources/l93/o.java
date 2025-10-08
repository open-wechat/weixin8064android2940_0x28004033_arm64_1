package l93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import oh5.f0;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f296868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f296869e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k75.a f296870f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar, MultiTaskInfo multiTaskInfo, k75.a aVar) {
        super(0);
        this.f296868d = tVar;
        this.f296869e = multiTaskInfo;
        this.f296870f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f296868d.n(this.f296869e, this.f296870f);
        return f0.f319900a;
    }
}
