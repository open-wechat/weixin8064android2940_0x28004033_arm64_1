package os0;

import com.tencent.maas.model.MJTemplateInfo;

/* loaded from: classes5.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f321791d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String str) {
        super(1);
        this.f321791d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJTemplateInfo it = (MJTemplateInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.getTemplateID(), this.f321791d));
    }
}
