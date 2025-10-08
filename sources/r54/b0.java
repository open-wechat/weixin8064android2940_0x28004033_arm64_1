package r54;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.textstatus.ui.TextStatusCommentTransparentActivity;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.plugin.textstatus.ui.m4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f342466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f342467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b64.f f342468f;

    public b0(e1 e1Var, String str, b64.f fVar) {
        this.f342466d = e1Var;
        this.f342467e = str;
        this.f342468f = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$handleCommentLayout$commentClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        e1 e1Var = this.f342466d;
        e64.p0 p0Var = (e64.p0) ((y80.e) eVar).ya(e1Var.s(), 9, e64.p0.class);
        int i16 = p0Var != null ? p0Var.f219292m : 0;
        m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", "handleCommentLayout: currScene=" + i16, null);
        Context contextS = e1Var.s();
        d05.z zVar = d05.z.f207384a;
        if (!(contextS instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((TextStatusCardFeedUIC) zVar.a((AppCompatActivity) contextS).a(TextStatusCardFeedUIC.class)).f163845v = true;
        m4 m4Var = TextStatusCommentTransparentActivity.f163562e;
        Context contextS2 = e1Var.s();
        String str = this.f342467e;
        b64.f fVar = this.f342468f;
        m4.a(m4Var, contextS2, 1, str, fVar.field_StatusID, Boolean.valueOf(fVar.K0()), null, i16, 0, 160, null);
        String str2 = this.f342467e;
        boolean zB = str2 != null ? kotlin.jvm.internal.o.b(str2, tf1.a.a()) : false;
        f64.o oVar = f64.o.f226133a;
        if (zB) {
            f64.o.g(oVar, e1Var.s(), 17L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        } else {
            f64.o.g(oVar, e1Var.s(), 16L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$handleCommentLayout$commentClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
