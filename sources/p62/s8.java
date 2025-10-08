package p62;

import java.util.LinkedList;
import wq4.u21;

/* loaded from: classes3.dex */
public final class s8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f325121d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f325122e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x8 f325123f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u21 f325124g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f325125h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f325126i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(int i16, int i17, x8 x8Var, u21 u21Var, di5.l lVar, String str) {
        super(0);
        this.f325121d = i16;
        this.f325122e = i17;
        this.f325123f = x8Var;
        this.f325124g = u21Var;
        this.f325125h = lVar;
        this.f325126i = str;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f325125h;
        int i16 = this.f325122e;
        int i17 = this.f325121d;
        if (i17 == 0 && i16 == 0) {
            x8 x8Var = this.f325123f;
            qb2.s sVar = ((zd2.e6) x8Var.f325223e.a(zd2.e6.class)).f443751f;
            u21 u21Var = this.f325124g;
            sVar.f(u21Var, x8Var.f325222d);
            if (lVar != null) {
                LinkedList list = u21Var.getList(1);
                lVar.invoke(Integer.valueOf(list != null ? list.size() : 0));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorMusicSingSongPresenter", "cgi getSingSongList failed errType: " + i17 + ", errCode: " + i16 + ", errMsg: " + this.f325126i, null);
            lVar.invoke(0);
        }
        return oh5.f0.f319900a;
    }
}
