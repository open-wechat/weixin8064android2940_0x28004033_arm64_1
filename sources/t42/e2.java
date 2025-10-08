package t42;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.as;
import wq4.w26;

/* loaded from: classes2.dex */
public class e2 extends d2 {

    /* renamed from: y, reason: collision with root package name */
    public final String f360870y = "FeedBigCardJumperObserver";

    public final as X(y42.l0 l0Var) {
        Object next;
        w26 w26Var = this.f12660i;
        if (w26Var == null) {
            LinkedList<w26> style = l0Var.f429607a.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((w26) next).getInteger(2) == 6) {
                    break;
                }
            }
            w26Var = (w26) next;
        }
        if (w26Var != null) {
            return (as) w26Var.getCustom(9);
        }
        return null;
    }

    @Override // b52.h
    public String j() {
        return this.f360870y;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return !x8.K0(X(infoEx) != null ? r2.getString(1) : null);
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        Object obj = holder.f20435i;
        sf2.j5 j5Var = obj instanceof sf2.j5 ? (sf2.j5) obj : null;
        if (j5Var != null) {
            long itemId = j5Var.getItemId();
            if (infoEx.f429607a.getBusiness_type() == 2) {
                Context context = holder.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
                if (finderDescPanelUIC != null) {
                    finderDescPanelUIC.N3(itemId, 128);
                }
            }
        }
        I(feed, holder, jumpView, infoEx, source, X(infoEx), false);
    }
}
