package st1;

import di5.l;
import kotlin.jvm.internal.q;
import l65.k;
import oh5.f0;

/* loaded from: classes10.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f358865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.gif.a f358866e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k kVar, com.tencent.mm.plugin.gif.a aVar) {
        super(1);
        this.f358865d = kVar;
        this.f358866e = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f358865d.destroy();
        this.f358866e.b();
        return f0.f319900a;
    }
}
