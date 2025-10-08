package pq;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import oh5.f0;
import ph5.c1;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f329759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f329760e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f329761f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, String str, String str2) {
        super(0);
        this.f329759d = nVar;
        this.f329760e = str;
        this.f329761f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f329759d.f329765a;
        if (lVar != null) {
            lVar.invoke(c1.j(new oh5.l("md5", this.f329760e), new oh5.l(ConstantsKinda.INTENT_LITEAPP_PATH, this.f329761f), new oh5.l("dataType", "platform")));
        }
        return f0.f319900a;
    }
}
