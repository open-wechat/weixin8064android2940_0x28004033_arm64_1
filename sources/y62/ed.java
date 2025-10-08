package y62;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class ed extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ xd f430528d;

    /* renamed from: e */
    public final /* synthetic */ qb2.fd f430529e;

    /* renamed from: f */
    public final /* synthetic */ View f430530f;

    /* renamed from: g */
    public final /* synthetic */ yj2.n0 f430531g;

    /* renamed from: h */
    public final /* synthetic */ LiveRoomControllerStore f430532h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(xd xdVar, qb2.fd fdVar, View view, yj2.n0 n0Var, LiveRoomControllerStore liveRoomControllerStore) {
        super(1);
        this.f430528d = xdVar;
        this.f430529e = fdVar;
        this.f430530f = view;
        this.f430531g = n0Var;
        this.f430532h = liveRoomControllerStore;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        xd xdVar = this.f430528d;
        com.tencent.mm.sdk.platformtools.m2.j(xdVar.f432146m, "choose popupType:" + iIntValue + '!', null);
        if (iIntValue == 165 || iIntValue == 166) {
            gd.a(xdVar, this.f430532h, this.f430529e, this.f430530f, this.f430531g);
        }
        return oh5.f0.f319900a;
    }
}
