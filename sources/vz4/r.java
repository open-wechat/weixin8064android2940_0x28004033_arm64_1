package vz4;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFileMvvmView;

/* loaded from: classes7.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju0.h f387741d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f387742e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f387743f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ju0.h hVar, i8 i8Var, nx4.c cVar) {
        super(1);
        this.f387741d = hVar;
        this.f387742e = i8Var;
        this.f387743f = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b holder = (b) obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        gt gtVar = new gt(this.f387742e, this.f387743f.B(), holder, null);
        ju0.h hVar = this.f387741d;
        hVar.f284200x = gtVar;
        ChattingFileMvvmView chattingFileMvvmView = holder.f387602f;
        if (chattingFileMvvmView != null) {
            chattingFileMvvmView.setViewModel(hVar);
        }
        return oh5.f0.f319900a;
    }
}
