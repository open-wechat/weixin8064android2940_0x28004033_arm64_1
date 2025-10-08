package qk2;

import com.tencent.mm.plugin.finder.search.eventsearch.FinderActivitySearchLoader;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderActivitySearchLoader f337760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f337761e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(FinderActivitySearchLoader finderActivitySearchLoader, int i16) {
        super(0);
        this.f337760d = finderActivitySearchLoader;
        this.f337761e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f337760d.f118240f;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(this.f337761e));
        }
        return f0.f319900a;
    }
}
