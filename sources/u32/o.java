package u32;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.et0;

/* loaded from: classes2.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sf2.y0 f369418d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f369419e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f369420f;

    public o(sf2.y0 y0Var, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f369418d = y0Var;
        this.f369419e = s0Var;
        this.f369420f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderAdCommentConvert$refreshAdContainer$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf2.y0 y0Var = this.f369418d;
        et0 advertisement_info = y0Var.f355659d.D0().getAdvertisement_info();
        FinderJumpInfo finderJumpInfo = advertisement_info != null ? (FinderJumpInfo) advertisement_info.getCustom(0) : null;
        if (y0Var.f355659d.f1() && finderJumpInfo != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "onItemClick click comment advertisement, jumpInfo=" + j42.b0.d(finderJumpInfo), null);
            c75.s0 s0Var = this.f369419e;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(fk2.r.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((fk2.r) c1VarA).D3(s0Var, y0Var, y0Var.f355663h, 138);
            y42.t2 t2Var = y42.t2.f429717a;
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429616f = this.f369420f;
            y42.t2.g(t2Var, context2, l0Var, 0, this.f369419e, 4, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderAdCommentConvert$refreshAdContainer$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
