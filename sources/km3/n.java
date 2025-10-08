package km3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.plugin.ringtone.widget.at.RingtoneAtSomeoneLiveList;
import com.tencent.mm.ui.base.AlphabetScrollBar;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import pb3.t0;
import q35.w;

/* loaded from: classes.dex */
public final class n extends r05.d implements q35.m {
    public static final /* synthetic */ int C = 0;
    public String A;
    public final oh5.g B;

    /* renamed from: r, reason: collision with root package name */
    public final a f291500r;

    /* renamed from: s, reason: collision with root package name */
    public FTSEditTextView f291501s;

    /* renamed from: t, reason: collision with root package name */
    public WxRecyclerView f291502t;

    /* renamed from: u, reason: collision with root package name */
    public AlphabetScrollBar f291503u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f291504v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f291505w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f291506x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f291507y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f291508z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, a callback) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f291500r = callback;
        this.f291504v = oh5.h.a(e.f291491d);
        this.f291505w = oh5.h.a(new m(this));
        this.f291506x = oh5.h.a(new j(this));
        this.f291507y = oh5.h.a(new d(this));
        this.f291508z = oh5.h.a(new i(context));
        UpdateSearchIndexAtOnceEvent updateSearchIndexAtOnceEvent = new UpdateSearchIndexAtOnceEvent();
        updateSearchIndexAtOnceEvent.f52264g.f212357a = 0L;
        updateSearchIndexAtOnceEvent.e();
        this.A = "";
        this.B = oh5.h.a(new l(this));
    }

    public final RingtoneAtSomeoneLiveList C() {
        return (RingtoneAtSomeoneLiveList) ((oh5.n) this.f291506x).getValue();
    }

    @Override // q35.m
    public boolean G0() {
        return true;
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    @Override // q35.m
    public void X4(int i16, w wVar) {
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    @Override // q35.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p2(java.lang.String r1, java.lang.String r2, java.util.List r3, q35.n r4) {
        /*
            r0 = this;
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L23
            boolean r4 = wk5.n0.K(r1)
            r4 = r4 ^ r2
            if (r4 == 0) goto Lc
            goto Ld
        Lc:
            r1 = r3
        Ld:
            if (r1 == 0) goto L23
            com.tencent.mm.plugin.ringtone.widget.at.RingtoneAtSomeoneLiveList r4 = r0.C()
            r4.C(r1)
            com.tencent.mm.ui.base.AlphabetScrollBar r1 = r0.f291503u
            if (r1 != 0) goto L1b
            goto L20
        L1b:
            r4 = 8
            r1.setVisibility(r4)
        L20:
            oh5.f0 r1 = oh5.f0.f319900a
            goto L24
        L23:
            r1 = r3
        L24:
            if (r1 != 0) goto L46
            com.tencent.mm.plugin.ringtone.widget.at.RingtoneAtSomeoneLiveList r1 = r0.C()
            qb3.b r4 = r1.A
            r4.e()
            kotlinx.coroutines.q2 r1 = r1.B
            if (r1 == 0) goto L36
            kotlinx.coroutines.o2.a(r1, r3, r2, r3)
        L36:
            com.tencent.mm.plugin.ringtone.widget.at.RingtoneAtSomeoneLiveList r1 = r0.C()
            com.tencent.mm.plugin.mvvmlist.MvvmList.q(r1, r3, r2, r3)
            com.tencent.mm.ui.base.AlphabetScrollBar r1 = r0.f291503u
            if (r1 != 0) goto L42
            goto L46
        L42:
            r2 = 0
            r1.setVisibility(r2)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: km3.n.p2(java.lang.String, java.lang.String, java.util.List, q35.n):void");
    }

    @Override // r05.d
    public View y() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.cgs, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // r05.d
    public void z() {
        View viewFindViewById;
        super.z();
        View view = this.f341335i;
        if (view != null && (viewFindViewById = view.findViewById(R.id.f40426bz2)) != null) {
            viewFindViewById.setOnClickListener(new f(this));
        }
        View view2 = this.f341335i;
        FTSEditTextView fTSEditTextView = view2 != null ? (FTSEditTextView) view2.findViewById(R.id.gfl) : null;
        this.f291501s = fTSEditTextView;
        if (fTSEditTextView != null) {
            fTSEditTextView.g();
        }
        FTSEditTextView fTSEditTextView2 = this.f291501s;
        if (fTSEditTextView2 != null) {
            fTSEditTextView2.setFtsEditTextListener(this);
        }
        FTSEditTextView fTSEditTextView3 = this.f291501s;
        if (fTSEditTextView3 != null) {
            fTSEditTextView3.setHint(getContext().getResources().getString(R.string.f46521y8));
        }
        FTSEditTextView fTSEditTextView4 = this.f291501s;
        if (fTSEditTextView4 != null) {
            fTSEditTextView4.f196600g.setTextSize(1, 17.0f);
        }
        View view3 = this.f341335i;
        WxRecyclerView wxRecyclerView = view3 != null ? (WxRecyclerView) view3.findViewById(R.id.f40307bh0) : null;
        this.f291502t = wxRecyclerView;
        oh5.g gVar = this.f291507y;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter((t0) ((oh5.n) gVar).getValue());
        }
        WxRecyclerView wxRecyclerView2 = this.f291502t;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setLayoutManager((WxLinearLayoutManager) ((oh5.n) this.f291508z).getValue());
        }
        ((t0) ((oh5.n) gVar).getValue()).A = (k) ((oh5.n) this.B).getValue();
        View view4 = this.f341335i;
        AlphabetScrollBar alphabetScrollBar = view4 != null ? (AlphabetScrollBar) view4.findViewById(R.id.f39687sj) : null;
        this.f291503u = alphabetScrollBar;
        if (alphabetScrollBar != null) {
            alphabetScrollBar.setOnScrollBarTouchListener(new g(this));
        }
        AlphabetScrollBar alphabetScrollBar2 = this.f291503u;
        if (alphabetScrollBar2 != null) {
            alphabetScrollBar2.setAlphabet(new String[]{"\u1f50d", "#"});
        }
        C().f143245u.observe(this, new h(this));
    }
}
