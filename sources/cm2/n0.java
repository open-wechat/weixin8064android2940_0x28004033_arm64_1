package cm2;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.uniComments.g2;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.ui.kj;

/* loaded from: classes2.dex */
public class n0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final g2 f25192e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f25193f;

    public n0(g2 presenter, boolean z16) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f25192e = presenter;
        this.f25193f = z16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43957y;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0616  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r51, c75.c r52, int r53, int r54, boolean r55, java.util.List r56) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cm2.n0.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Exception {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.dz_);
        kj kjVar = new kj(viewN);
        viewN.setTouchDelegate(kjVar);
        Context context = holder.f20431e;
        int iF = is4.a.f(context, R.dimen.f36506cn);
        View viewN2 = holder.n(R.id.c7p);
        if (viewN2 != null) {
            viewN2.post(new i0(viewN2, iF, kjVar));
        }
        View viewN3 = holder.n(R.id.a_z);
        if (viewN3 != null) {
            viewN3.post(new j0(viewN3, iF, kjVar));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.n(R.id.a_z), "finder_feed_first_comment_awesome_iv");
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) holder.n(R.id.f42925lz4);
        finderCollapsibleTextView.setLimitLine(2);
        finderCollapsibleTextView.setCollapse(true);
        finderCollapsibleTextView.e(false, true);
        finderCollapsibleTextView.setOnCollapse(new k0(holder));
        finderCollapsibleTextView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_3));
        FinderCollapsibleTextView finderCollapsibleTextView2 = (FinderCollapsibleTextView) holder.n(R.id.c6d);
        finderCollapsibleTextView2.setLimitLine(4);
        finderCollapsibleTextView2.setCollapse(true);
        finderCollapsibleTextView2.e(false, true);
        finderCollapsibleTextView2.setOnCollapse(new l0(holder));
    }
}
