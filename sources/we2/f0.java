package we2;

import android.content.Context;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import s65.q1;
import sf2.j5;
import tw4.t4;
import wq4.al2;

/* loaded from: classes.dex */
public final class f0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f391309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f391310e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f391311f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al2 f391312g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f391313h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q1 f391314i;

    public f0(BaseFeedLoader baseFeedLoader, BaseFinderFeed baseFinderFeed, String str, al2 al2Var, Context context, q1 q1Var) {
        this.f391309d = baseFeedLoader;
        this.f391310e = baseFinderFeed;
        this.f391311f = str;
        this.f391312g = al2Var;
        this.f391313h = context;
        this.f391314i = q1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String string;
        if (menuItem.getItemId() == 1) {
            List<E> listOfType = this.f391309d.getListOfType(j5.class);
            int iIndexOf = listOfType.indexOf(this.f391310e);
            if (iIndexOf >= 0) {
                LinkedList<oh5.l> linkedList = new LinkedList();
                BaseFinderFeed baseFinderFeed = this.f391310e;
                synchronized (listOfType) {
                    int i17 = 0;
                    for (Object obj : listOfType) {
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        j5 j5Var = (j5) obj;
                        if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getId() == baseFinderFeed.getFeedObject().getId()) {
                            linkedList.add(0, new oh5.l(Integer.valueOf(i17), j5Var));
                        }
                        i17 = i18;
                    }
                }
                Context context = this.f391313h;
                al2 al2Var = this.f391312g;
                BaseFeedLoader baseFeedLoader = this.f391309d;
                q1 q1Var = this.f391314i;
                String str = this.f391311f;
                for (oh5.l lVar : linkedList) {
                    kotlin.jvm.internal.o.g(context, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(mb3.b.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    d05.e.launch$default((d05.e) c1VarA, null, null, new e0(context, al2Var, lVar, baseFeedLoader, q1Var, str, null), 3, null);
                    str = str;
                }
            } else {
                m2.j(this.f391311f, "deleteSeeLater pos error=" + iIndexOf + ", feed=" + this.f391310e + ", dataList=" + listOfType, null);
            }
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[4];
            lVarArr[0] = new oh5.l("view_id", "remove_watch_later_card");
            al2 al2Var2 = this.f391312g;
            if (al2Var2 == null || (string = al2Var2.getString(1)) == null) {
                string = "";
            }
            lVarArr[1] = new oh5.l("finder_context_id", string);
            al2 al2Var3 = this.f391312g;
            lVarArr[2] = new oh5.l("comment_scene", al2Var3 != null ? Integer.valueOf(al2Var3.getInteger(5)) : "");
            lVarArr[3] = new oh5.l("feed_id", ah0.v.t(this.f391310e.getItemId()));
            ((kq1.a) vVar).Qb("view_clk", null, ph5.c1.j(lVarArr), 1, true);
        }
    }
}
