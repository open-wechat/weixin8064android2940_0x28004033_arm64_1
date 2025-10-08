package y22;

import ah0.v;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b22.q;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import f60.x;
import fk2.k2;
import java.util.HashMap;
import ph5.b1;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class h extends q {

    /* renamed from: g */
    public final long f428795g;

    /* renamed from: h */
    public final boolean f428796h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f428795g = getIntent().getLongExtra("key_ref_object_id", 0L);
        this.f428796h = getIntent().getBooleanExtra("KEY_IS_HIGH_LIGHT_TOPIC", false);
    }

    @Override // b22.q
    public void E3() throws Resources.NotFoundException {
        super.E3();
        FrameLayout frameLayout = this.f11290e;
        View viewFindViewById = frameLayout != null ? frameLayout.findViewById(R.id.qdr) : null;
        String stringExtra = getIntent().getStringExtra("key_topic_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (stringExtra.length() == 0) {
            vr2 vr2Var = (vr2) this.f11289d;
            String string = vr2Var != null ? vr2Var.getString(0) : null;
            stringExtra = string != null ? string : "";
        }
        k2.N(k2.f230402a, viewFindViewById, "topic_post_feed", 0, b1.d(new oh5.l("topic_name", stringExtra)), null, 20, null);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new g(this));
        }
        if (!this.f428796h || viewFindViewById == null) {
            return;
        }
        viewFindViewById.setBackgroundResource(R.drawable.wj);
        int color = getResources().getColor(R.color.an);
        WeImageView weImageView = (WeImageView) viewFindViewById.findViewById(R.id.qds);
        if (weImageView != null) {
            weImageView.setIconColor(color);
        }
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.qdt);
        if (textView != null) {
            textView.setText(getResources().getString(R.string.m19));
            textView.setTextColor(color);
        }
    }

    @Override // b22.q
    public void F3(com.tencent.mm.protobuf.f fVar) {
        View viewFindViewById;
        String string;
        vr2 vr2Var = (vr2) fVar;
        super.F3(vr2Var);
        String strT = v.t(vr2Var != null ? vr2Var.getLong(1) : 0L);
        FrameLayout frameLayout = this.f11290e;
        if (frameLayout != null && (viewFindViewById = frameLayout.findViewById(R.id.qdu)) != null) {
            x xVar = (x) n0.c(x.class);
            String strE = np2.c.e(getActivity());
            if (vr2Var == null || (string = vr2Var.getString(0)) == null) {
                string = "";
            }
            ((fc3.n0) xVar).getClass();
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(viewFindViewById, "topic_post_newlife");
            HashMap map = new HashMap();
            map.put("my_finder_username", strE);
            map.put("topic_text", string);
            map.put("topic_id", strT);
            kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
            aVar.Xd(viewFindViewById, map);
            aVar.xd(viewFindViewById, 40, 3, false);
        }
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Wd(getActivity(), "page_topicid", strT);
    }
}
