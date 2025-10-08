package ko2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import com.tencent.mm.plugin.finder.view.notice.BigGreenNoticeStatusView;
import com.tencent.mm.plugin.finder.view.notice.NoticeCouponMiniInfoView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import md2.n4;
import md2.p4;

/* loaded from: classes3.dex */
public final class e0 extends com.tencent.mm.plugin.finder.live.widget.f {
    public TextView A;
    public TextView B;
    public di5.a C;
    public boolean D;
    public di5.a E;
    public di5.l F;

    /* renamed from: h */
    public final int f292599h;

    /* renamed from: i */
    public View f292600i;

    /* renamed from: m */
    public View f292601m;

    /* renamed from: n */
    public View f292602n;

    /* renamed from: o */
    public ImageView f292603o;

    /* renamed from: p */
    public TextView f292604p;

    /* renamed from: q */
    public TextView f292605q;

    /* renamed from: r */
    public ImageView f292606r;

    /* renamed from: s */
    public TextView f292607s;

    /* renamed from: t */
    public TextView f292608t;

    /* renamed from: u */
    public TextView f292609u;

    /* renamed from: v */
    public BigGreenNoticeStatusView f292610v;

    /* renamed from: w */
    public NoticeCouponMiniInfoView f292611w;

    /* renamed from: x */
    public FinderLiveShoppingCouponView f292612x;

    /* renamed from: y */
    public View f292613y;

    /* renamed from: z */
    public ImageView f292614z;

    public /* synthetic */ e0(Context context, n4 n4Var, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(context, (i17 & 2) != 0 ? n4.f304134d : n4Var, (i17 & 4) != 0 ? -1 : i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.c8g;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View j(ViewGroup root, n4 uiMode) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        p4 p4Var = p4.f304158a;
        Context context = this.f111732d;
        return p4Var.b(R.layout.c8g, root, false, uiMode, context, ad.b(context));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int k() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f292600i = rootView.findViewById(R.id.q3s);
        View viewFindViewById = rootView.findViewById(R.id.hkj);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new u(this));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeBigCardWidget", "initContentView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/notice/NoticeBigCardWidget", "initContentView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            viewFindViewById = null;
        }
        this.f292601m = viewFindViewById;
        this.f292602n = rootView.findViewById(R.id.ihr);
        this.f292603o = (ImageView) rootView.findViewById(R.id.fdo);
        this.f292604p = (TextView) rootView.findViewById(R.id.fed);
        this.f292605q = (TextView) rootView.findViewById(R.id.rms);
        this.f292606r = (ImageView) rootView.findViewById(R.id.fdn);
        TextView textView = (TextView) rootView.findViewById(R.id.t1c);
        this.f292607s = textView;
        if (textView != null) {
            sj.a(textView);
        }
        this.f292608t = (TextView) rootView.findViewById(R.id.t1d);
        this.f292609u = (TextView) rootView.findViewById(R.id.t1e);
        this.f292610v = (BigGreenNoticeStatusView) rootView.findViewById(R.id.evp);
        this.f292611w = (NoticeCouponMiniInfoView) rootView.findViewById(R.id.jkq);
        this.f292612x = (FinderLiveShoppingCouponView) rootView.findViewById(R.id.ckg);
        this.f292613y = rootView.findViewById(R.id.ev0);
        this.f292614z = (ImageView) rootView.findViewById(R.id.euz);
        this.A = (TextView) rootView.findViewById(R.id.ev1);
        this.B = (TextView) rootView.findViewById(R.id.r1g);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:322:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x041a  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.tencent.mm.plugin.finder.storage.f40, kotlin.jvm.internal.i] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(java.lang.String r36, wq4.rv1 r37, di5.a r38) {
        /*
            Method dump skipped, instructions count: 1165
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ko2.e0.w(java.lang.String, wq4.rv1, di5.a):void");
    }

    public final void x(di5.a aVar) {
        this.E = aVar;
        BigGreenNoticeStatusView bigGreenNoticeStatusView = this.f292610v;
        if (bigGreenNoticeStatusView == null) {
            return;
        }
        bigGreenNoticeStatusView.setProgressDoneAndNextAction(new t(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context, n4 uiMode, int i16) {
        super(context, false, uiMode, false, 8, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        this.f292599h = i16;
        this.f111735g.f389042c.b().setGravity(80);
        this.f111735g.f389042c.b().setWindowAnimations(R.style.dp);
    }
}
