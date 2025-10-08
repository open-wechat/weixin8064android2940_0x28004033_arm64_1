package sd2;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.feed.j10;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import java.util.LinkedList;
import wa2.k0;
import wa2.p0;

/* loaded from: classes3.dex */
public final class g implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f354864a;

    /* renamed from: b, reason: collision with root package name */
    public final j10 f354865b;

    /* renamed from: c, reason: collision with root package name */
    public final int f354866c;

    /* renamed from: d, reason: collision with root package name */
    public final String f354867d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f354868e;

    /* renamed from: f, reason: collision with root package name */
    public final tb2.e f354869f;

    /* renamed from: g, reason: collision with root package name */
    public k0 f354870g;

    /* renamed from: h, reason: collision with root package name */
    public final d f354871h;

    /* renamed from: i, reason: collision with root package name */
    public final f f354872i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f354873j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f354874k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f354875l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f354876m;

    /* renamed from: n, reason: collision with root package name */
    public int f354877n;

    /* renamed from: o, reason: collision with root package name */
    public int f354878o;

    /* renamed from: p, reason: collision with root package name */
    public int f354879p;

    /* renamed from: q, reason: collision with root package name */
    public LiveVoiceRoomLayoutView f354880q;

    public g(Context context, j10 j10Var, k0 k0Var, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f354864a = context;
        this.f354865b = j10Var;
        this.f354866c = i16;
        this.f354867d = "Finder.FloatVoiceRoomAdapter";
        this.f354868e = new LinkedList();
        this.f354869f = new tb2.e("Finder.FloatVoiceRoomAdapter");
        this.f354870g = k0Var;
        this.f354871h = new d(this);
        this.f354872i = new f();
        this.f354873j = oh5.h.a(new e(this));
        this.f354874k = oh5.h.a(new c(this));
        this.f354875l = oh5.h.a(new b(this));
        this.f354876m = oh5.h.a(new a(this));
    }

    @Override // wa2.p0
    public void a(Point curWindowSize, int i16) {
        kotlin.jvm.internal.o.g(curWindowSize, "curWindowSize");
        float f16 = curWindowSize.x / nk.b(a3.f181960a).x;
        float fM = qa2.r.f334077a.m(f16, curWindowSize, i16);
        m2.j(this.f354867d, "updateData curWindowSize: " + curWindowSize + " scale = " + f16 + " translateY: " + fM, null);
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f354880q;
        if (liveVoiceRoomLayoutView != null) {
            liveVoiceRoomLayoutView.setTranslationY(-fM);
        }
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView2 = this.f354880q;
        if (liveVoiceRoomLayoutView2 != null) {
            liveVoiceRoomLayoutView2.setScaleX(f16);
        }
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView3 = this.f354880q;
        if (liveVoiceRoomLayoutView3 == null) {
            return;
        }
        liveVoiceRoomLayoutView3.setScaleY(f16);
    }

    @Override // wa2.p0
    public void b(LiveVoiceRoomLayoutView liveVoiceRoomLayoutView) {
        ViewGroup.LayoutParams layoutParams;
        this.f354880q = liveVoiceRoomLayoutView;
        if (liveVoiceRoomLayoutView != null) {
            f().m(liveVoiceRoomLayoutView);
        }
        if (liveVoiceRoomLayoutView == null || (layoutParams = liveVoiceRoomLayoutView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = nk.b(a3.f181960a).x;
        layoutParams.height = nk.b(a3.f181960a).y;
    }

    @Override // wa2.p0
    public void c(tb2.e buContext, int i16, int i17, int i18, int i19, Point curWindowSize, LinkedList dataList) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(curWindowSize, "curWindowSize");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        a(curWindowSize, i19);
        this.f354877n = i18;
        this.f354878o = i16;
        this.f354879p = i17;
        if (this.f354870g == null) {
            this.f354870g = new ka2.y(buContext);
        }
        LinkedList linkedList = this.f354868e;
        linkedList.clear();
        linkedList.addAll(dataList);
        e().h(linkedList, new Rect());
    }

    @Override // wa2.p0
    public p82.e d() {
        return f();
    }

    public final r92.e e() {
        r92.e eVar;
        int i16 = this.f354878o;
        boolean z16 = false;
        if ((i16 == 0 && this.f354877n == 1) || (i16 == 2 && this.f354879p == 1)) {
            eVar = (r92.e) ((oh5.n) this.f354873j).getValue();
        } else {
            int i17 = this.f354878o;
            int i18 = this.f354879p;
            if (i17 == 2 && i18 == 8) {
                z16 = true;
            }
            eVar = z16 ? (r92.e) ((oh5.n) this.f354875l).getValue() : (r92.e) ((oh5.n) this.f354874k).getValue();
        }
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f354880q;
        if (liveVoiceRoomLayoutView != null) {
            liveVoiceRoomLayoutView.setAdapter(eVar);
        }
        return eVar;
    }

    public final q92.l f() {
        return (q92.l) ((oh5.n) this.f354876m).getValue();
    }

    @Override // wa2.p0
    public void onAttach() {
        f().l();
    }

    @Override // wa2.p0
    public void reset() {
        LinkedList linkedList = this.f354868e;
        if (linkedList.size() > 0) {
            linkedList.clear();
            e().h(linkedList, new Rect());
        }
        f().n();
    }
}
