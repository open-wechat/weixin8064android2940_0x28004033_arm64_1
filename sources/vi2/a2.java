package vi2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import java.util.HashMap;
import java.util.Map;
import pp2.k9;
import wq4.al2;

/* loaded from: classes2.dex */
public final class a2 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f382179a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f382180b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p2 f382181c;

    public a2(View view, String str, p2 p2Var) {
        this.f382179a = view;
        this.f382180b = str;
        this.f382181c = p2Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String postId;
        Context context = this.f382179a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
        HashMap map = new HashMap();
        fk2.k2 k2Var = fk2.k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject == null || (postId = finderFeedReportObject.getPostId()) == null) {
            postId = "";
        }
        map.put("finder_post_sessionid", postId);
        if (kotlin.jvm.internal.o.b("post_poi_view", this.f382180b)) {
            p2 p2Var = this.f382181c;
            map.put("poi_exp_type", Integer.valueOf(p2Var.J3() ? 3 : (p2Var.K3() || p2Var.F3()) ? 2 : 1));
        }
        return fk2.x1.f230685a.b(al2VarJ3, map);
    }
}
