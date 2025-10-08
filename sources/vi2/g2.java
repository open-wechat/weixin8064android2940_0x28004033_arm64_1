package vi2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final /* synthetic */ class g2 extends kotlin.jvm.internal.m implements di5.a {
    public g2(Object obj) {
        super(0, obj, p2.class, "onClickDelete", "onClickDelete()V", 0);
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        p2 p2Var = (p2) this.receiver;
        p2Var.f382350v = true;
        p2Var.getIntent().putExtra("saveLocation", false);
        b32.j1 j1Var = p2Var.f382335d;
        if (j1Var == null) {
            kotlin.jvm.internal.o.o("locationWidget");
            throw null;
        }
        um2.b bVar = (um2.b) j1Var;
        bVar.f374331g = null;
        bVar.d(false);
        String string = p2Var.getActivity().getResources().getString(R.string.nrs);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        AppCompatActivity activity = p2Var.getActivity();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activity);
        b4Var.f198353c = string;
        b4Var.b(R.raw.check_mark_regular);
        b4Var.c();
        AppCompatActivity activity2 = p2Var.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        PostMainUIC postMainUIC = (PostMainUIC) d05.z.f207384a.a(activity2).a(PostMainUIC.class);
        postMainUIC.X3();
        postMainUIC.F3();
        return oh5.f0.f319900a;
    }
}
