package vi2;

import android.app.Activity;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.p5;
import java.util.ArrayList;
import java.util.Map;
import js0.m7;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class v3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382424d;

    public v3(PostMainUIC postMainUIC) {
        this.f382424d = postMainUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostMainUIC$initPostBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", "click post btn", null);
        PostMainUIC postMainUIC = this.f382424d;
        boolean[] zArr = postMainUIC.U;
        if (zArr[0]) {
            zArr[0] = false;
        } else {
            xc3.r rVar = xc3.r.INSTANCE;
            rVar.m7("ce_feed_publish", "<FeedPublish>");
            rVar.r2("ce_feed_publish", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
            rVar.G9("ce_feed_publish");
        }
        if (postMainUIC.c4()) {
            String string = postMainUIC.getActivity().getResources().getString(R.string.nfv);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = postMainUIC.getActivity().getResources().getString(R.string.nfu);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = postMainUIC.getActivity().getResources().getString(R.string.f46319sg);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            tw4.e1.C(postMainUIC.getActivity(), string, "", string2, string3, true, new l3(postMainUIC), m3.f382310d, R.color.f35460cg);
        } else {
            postMainUIC.T3();
            fk2.k2 k2Var = fk2.k2.f230402a;
            fk2.k2.K(k2Var, postMainUIC.getContext(), 66, postMainUIC.N3().P, 0L, 0, 24, null);
            postMainUIC.j4(postMainUIC.P3(), "post_icon");
            Map mapDa = ((m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).da();
            mapDa.put("view_id", "post_click");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("post_click", null, mapDa, 6, false);
            long jC = kc.c();
            fk2.k2.y(k2Var, "FirstToPostAction", "PostPage", null, 0, jC, 12, null);
            fk2.k2.y(k2Var, "RealWait", null, null, 0, jC, 14, null);
            k2Var.F("andr_Post_Page_Click", null);
            p5 p5Var = p5.f230556a;
            Activity context = postMainUIC.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "song_finish_publish", 1, (JSONObject) ((oh5.n) postMainUIC.N).getValue(), false, 16, null);
            postMainUIC.h4().P3();
            oh5.g gVar = c70.f119444a;
            ((o32.g) ((oh5.n) c70.f119443J).getValue()).j();
            ((o32.g) ((oh5.n) c70.K).getValue()).j();
            ((o32.g) ((oh5.n) c70.L).getValue()).j();
            ((o32.g) ((oh5.n) c70.M).getValue()).j();
            ((o32.g) ((oh5.n) c70.N).getValue()).j();
            ((o32.g) ((oh5.n) c70.O).getValue()).j();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostMainUIC$initPostBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
