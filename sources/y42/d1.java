package y42;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes2.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f429527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f429528e;

    public d1(String str, BaseFinderFeed baseFinderFeed) {
        this.f429527d = str;
        this.f429528e = baseFinderFeed;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderContact contact;
        b32.g gVar = b32.h.f11556a;
        if (gVar.b(this.f429527d) != null || (contact = this.f429528e.getFeedObject().getFeedObject().getContact()) == null) {
            return;
        }
        b32.g.m(gVar, contact, false, 2, null);
    }
}
