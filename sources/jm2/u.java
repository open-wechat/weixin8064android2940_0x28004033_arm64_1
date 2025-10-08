package jm2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import sf2.j5;

/* loaded from: classes2.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f281191d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar) {
        super(1);
        this.f281191d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b32.s1 contact;
        j5 it = (j5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        BaseFinderFeed baseFinderFeed = it instanceof BaseFinderFeed ? (BaseFinderFeed) it : null;
        String strO0 = (baseFinderFeed == null || (contact = baseFinderFeed.getContact()) == null) ? "" : contact.O0();
        x xVar = this.f281191d.f281199f;
        if (xVar != null) {
            return Boolean.valueOf(xVar.f281232a.contains(strO0));
        }
        kotlin.jvm.internal.o.o("noSeeAuthorRecorder");
        throw null;
    }
}
