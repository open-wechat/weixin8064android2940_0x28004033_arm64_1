package e32;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.i1;
import pp2.f5;
import pp2.xa;

/* loaded from: classes2.dex */
public final class b0 {

    /* renamed from: a */
    public static final b0 f218143a = new b0();

    /* renamed from: b */
    public static int f218144b;

    static {
        a20 a20Var = a20.f118939a;
        f218144b = ((Number) ((o32.g) ((oh5.n) a20.f118989d4).getValue()).p()).intValue();
    }

    public final c0 a(View itemView) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        if (f218144b == 1) {
            KeyEvent.Callback callbackFindViewById = itemView.findViewById(R.id.lta);
            if (callbackFindViewById instanceof c0) {
                return (c0) callbackFindViewById;
            }
            return null;
        }
        KeyEvent.Callback callbackFindViewById2 = itemView.findViewById(R.id.edr);
        if (callbackFindViewById2 instanceof c0) {
            return (c0) callbackFindViewById2;
        }
        return null;
    }

    public final void b(AppCompatActivity activity, BaseFinderFeed feed, boolean z16, xa xaVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(feed, "feed");
        if (!z16) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            k32.z.f286074e.s(feed.getItemId(), feed.getFeedObject().getObjectNonceId(), z16, xaVar);
            return;
        }
        i1 i1Var = new i1((Context) activity, 1, true);
        View viewInflate = ad.b(activity).inflate(R.layout.ag3, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.ob5)).setText(activity.getResources().getString(R.string.cnv));
        i1Var.r(viewInflate, false);
        i1Var.f198461i = new z(activity);
        i1Var.f198469q = new a0(feed, z16, xaVar);
        i1Var.u();
    }
}
