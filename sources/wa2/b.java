package wa2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import ba2.r1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import md2.k4;

/* loaded from: classes3.dex */
public final class b implements o92.a {

    /* renamed from: a */
    public final ViewGroup f390096a;

    /* renamed from: b */
    public final r1 f390097b;

    /* renamed from: c */
    public final String f390098c;

    /* renamed from: d */
    public final String f390099d;

    /* renamed from: e */
    public final String f390100e;

    /* renamed from: f */
    public final String f390101f;

    /* renamed from: g */
    public final String f390102g;

    /* renamed from: h */
    public final String f390103h;

    /* renamed from: i */
    public final String f390104i;

    /* renamed from: j */
    public final MMPAGView f390105j;

    /* renamed from: k */
    public final TextView f390106k;

    public b(ViewGroup root, r1 service) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(service, "service");
        this.f390096a = root;
        this.f390097b = service;
        this.f390098c = "FinderLiveBattleResultBarWidget";
        this.f390099d = "finder_live_pk_result_win.pag";
        this.f390100e = "finder_live_pk_result_win_en.pag";
        this.f390101f = "finder_live_pk_result_draw.pag";
        this.f390102g = "finder_live_pk_result_draw_en.pag";
        this.f390103h = "finder_live_pk_result_win_streak.pag";
        this.f390104i = "finder_live_pk_result_win_streak_en.pag";
        View viewFindViewById = root.findViewById(R.id.eoi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390105j = (MMPAGView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.eog);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f390106k = textView;
        textView.setTextSize(1, 28.0f);
        k4.f304092a.a3(textView);
    }

    @Override // o92.a
    public void a(boolean z16) {
        m2.j(this.f390098c, "battleStart withAnim:" + z16, null);
        this.f390105j.setVisibility(8);
        this.f390106k.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0157  */
    @Override // o92.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(boolean r13, qb2.h4 r14) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wa2.b.b(boolean, qb2.h4):void");
    }

    @Override // o92.a
    public View h() {
        return this.f390096a;
    }

    @Override // o92.a
    public void reset() {
        MMPAGView mMPAGView = this.f390105j;
        mMPAGView.n();
        mMPAGView.setVisibility(8);
        this.f390106k.setVisibility(8);
        this.f390096a.setVisibility(8);
    }
}
