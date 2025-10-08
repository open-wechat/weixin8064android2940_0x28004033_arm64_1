package k72;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.u21;
import zd2.e6;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f286742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f286743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f286744f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u21 f286745g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f286746h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f286747i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16, int i17, f fVar, u21 u21Var, di5.l lVar, String str) {
        super(0);
        this.f286742d = i16;
        this.f286743e = i17;
        this.f286744f = fVar;
        this.f286745g = u21Var;
        this.f286746h = lVar;
        this.f286747i = str;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f286746h;
        int i16 = this.f286743e;
        int i17 = this.f286742d;
        if (i17 == 0 && i16 == 0) {
            f fVar = this.f286744f;
            qb2.s sVar = ((e6) fVar.business(e6.class)).f443751f;
            Context contextB3 = fVar.B3();
            u21 u21Var = this.f286745g;
            sVar.f(u21Var, contextB3);
            LinkedList list = u21Var.getList(1);
            lVar.invoke(Integer.valueOf(list != null ? list.size() : 0));
        } else {
            m2.j("FinderLiveAnchorMusicSingSongController", "cgi getSingSongList failed errType: " + i17 + ", errCode: " + i16 + ", errMsg: " + this.f286747i, null);
            lVar.invoke(0);
        }
        return oh5.f0.f319900a;
    }
}
