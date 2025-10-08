package r54;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.StatusLikeUIChangeEvent;
import com.tencent.mm.plugin.textstatus.ui.TextStatusHalfScreenLikeListUI;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.sdk.platformtools.m2;
import dl.vx;
import java.util.ArrayList;
import org.json.JSONException;
import s44.r1;

/* loaded from: classes10.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f342527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f342528e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b64.f f342529f;

    public j0(String str, e1 e1Var, b64.f fVar) {
        this.f342527d = str;
        this.f342528e = e1Var;
        this.f342529f = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$handleLike$likeClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zB = kotlin.jvm.internal.o.b(tf1.a.a(), this.f342527d);
        b64.f fVar = this.f342529f;
        e1 e1Var = this.f342528e;
        if (zB) {
            f64.o.g(f64.o.f226133a, e1Var.s(), 14L, e1Var.w().getText().toString(), this.f342529f, 0L, 0L, 0L, 0L, null, null, 0L, 2032, null);
            s44.m0 m0Var = e1Var.f342504s1;
            if (m0Var != null) {
                m0Var.a(3, null);
            }
            Context contextS = e1Var.s();
            d05.z zVar = d05.z.f207384a;
            if (!(contextS instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((TextStatusCardFeedUIC) zVar.a((AppCompatActivity) contextS).a(TextStatusCardFeedUIC.class)).f163845v = true;
            TextStatusHalfScreenLikeListUI.f163690m.a(e1Var.s(), fVar.field_StatusID);
            ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$handleLike$likeClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        e1Var.getClass();
        if (Math.abs(jCurrentTimeMillis - 0) < 500) {
            ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$handleLike$likeClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Object tag = e1Var.r().getTag();
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", "localIsLike:" + bool, null);
        boolean zB2 = kotlin.jvm.internal.o.b(bool, Boolean.TRUE) ^ true;
        e1Var.R(zB2, false);
        s44.m0 m0Var2 = e1Var.f342504s1;
        if (m0Var2 != null && m0Var2 != null) {
            m0Var2.a(2, Boolean.valueOf(zB2));
        }
        if (r1.h()) {
            StatusLikeUIChangeEvent statusLikeUIChangeEvent = new StatusLikeUIChangeEvent();
            vx vxVar = statusLikeUIChangeEvent.f52207g;
            vxVar.f214414a = zB2;
            vxVar.f214415b = fVar.field_UserName;
            vxVar.f214416c = fVar.field_StatusID;
            statusLikeUIChangeEvent.e();
        }
        e1Var.E();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$handleLike$likeClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
