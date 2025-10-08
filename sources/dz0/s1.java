package dz0;

import com.tencent.mm.plugin.finder.storage.ad0;

/* loaded from: classes.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f217367d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(di5.l lVar) {
        super(1);
        this.f217367d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String nickname = (String) obj;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        if (!((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            this.f217367d.invoke(nickname);
        }
        return oh5.f0.f319900a;
    }
}
