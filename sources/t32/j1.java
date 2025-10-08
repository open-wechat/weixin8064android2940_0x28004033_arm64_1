package t32;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class j1 implements oj0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zk5.w f360449a;

    public j1(zk5.w wVar) {
        this.f360449a = wVar;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        m2.j("Finder.GlobalPushNewXmlConsumer", "loadLinkIcon success :" + z16, null);
        if (z16) {
            return;
        }
        ah0.v.V(new i1(this.f360449a));
    }
}
