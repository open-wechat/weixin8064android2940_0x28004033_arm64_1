package we2;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.al2;

/* loaded from: classes2.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f391439d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f391440e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f391441f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f391442g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ al2 f391443h;

    public w(Activity activity, boolean z16, boolean z17, BaseFinderFeed baseFinderFeed, al2 al2Var) {
        this.f391439d = activity;
        this.f391440e = z16;
        this.f391441f = z17;
        this.f391442g = baseFinderFeed;
        this.f391443h = al2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        String string;
        Activity activity = this.f391439d;
        String string2 = activity.getResources().getString(R.string.lql);
        boolean z16 = this.f391440e;
        if (z16) {
            string = this.f391441f ? activity.getResources().getString(R.string.lqj) : activity.getResources().getString(R.string.lqk);
            kotlin.jvm.internal.o.d(string);
        } else {
            string = "";
        }
        com.tencent.mm.ui.widget.snackbar.j.b(string2, string, activity, new v(this.f391440e, this.f391442g, this.f391443h, this.f391441f, this.f391439d), null);
        String str = z16 ? "open_topstory_bar" : "set_watch_later_describe";
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("view_id", str);
        BaseFinderFeed baseFinderFeed = this.f391442g;
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        al2 al2Var = this.f391443h;
        lVarArr[2] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[3] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[4] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        String sessionBuffer = baseFinderFeed.getFeedObject().getFeedObject().getSessionBuffer();
        lVarArr[5] = new oh5.l("session_buffer", sessionBuffer != null ? sessionBuffer : "");
        ((kq1.a) vVar).Qb("view_exp", null, ph5.c1.j(lVarArr), 1, true);
    }
}
