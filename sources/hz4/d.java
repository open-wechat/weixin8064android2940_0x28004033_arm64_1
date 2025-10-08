package hz4;

import com.tencent.mm.pluginsdk.ui.tools.m3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import nt0.n8;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f265883d;

    /* renamed from: e */
    public final /* synthetic */ boolean f265884e;

    /* renamed from: f */
    public final /* synthetic */ int f265885f;

    /* renamed from: g */
    public final /* synthetic */ boolean f265886g;

    /* renamed from: h */
    public final /* synthetic */ MMChattingListView f265887h;

    /* renamed from: i */
    public final /* synthetic */ wn4.d f265888i;

    /* renamed from: m */
    public final /* synthetic */ e f265889m;

    public d(e eVar, int i16, boolean z16, int i17, boolean z17, MMChattingListView mMChattingListView, wn4.d dVar) {
        this.f265889m = eVar;
        this.f265883d = i16;
        this.f265884e = z16;
        this.f265885f = i17;
        this.f265886g = z17;
        this.f265887h = mMChattingListView;
        this.f265888i = dVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        e eVar = this.f265889m;
        m3 m3VarJ0 = ((BaseChattingUIFragment) eVar.f265891b.f315265m).j0();
        int i16 = this.f265883d;
        int iW = m3VarJ0.w(0, i16);
        eVar.g(i16, this.f265884e, this.f265885f, this.f265886g);
        this.f265887h.m(iW, this.f265888i);
        n8.b().q().x(y2.USERINFO_POSITION_AT_CHATRECORD_FIRST_IN_BOOLEAN, Boolean.FALSE);
    }
}
