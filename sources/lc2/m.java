package lc2;

import android.content.Intent;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.z3;
import kotlin.jvm.internal.o;
import nz.r;
import wq4.ew1;
import wq4.ic2;
import wq4.xo1;

/* loaded from: classes.dex */
public final class m extends g {

    /* renamed from: f, reason: collision with root package name */
    public boolean f297463f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f297464g;

    /* renamed from: h, reason: collision with root package name */
    public String f297465h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ViewGroup root) {
        super(root);
        o.g(root, "root");
        this.f297464g = (TextView) root.findViewById(R.id.pr9);
        this.f297465h = "";
    }

    @Override // lc2.g
    public void a(ic2 response) {
        xo1 xo1Var;
        o.g(response, "response");
        this.f297457e = response;
        ew1 ew1Var = (ew1) response.getCustom(31);
        if (ew1Var == null || (xo1Var = (xo1) ew1Var.getCustom(0)) == null) {
            return;
        }
        ViewGroup viewGroup = this.f297456d;
        viewGroup.setVisibility(0);
        if (!this.f297463f) {
            this.f297463f = true;
            z3 z3Var = z3.f97244a;
            String strB = b();
            ((mz.m) ((r) n0.c(r.class))).getClass();
            z3Var.a(strB, "", fx1.b.c(), "person_page_reward_level", "");
        }
        String string = xo1Var.getString(3);
        if (string == null) {
            string = "";
        }
        this.f297465h = string;
        this.f297464g.setText(viewGroup.getContext().getResources().getString(R.string.d6i, Integer.valueOf(xo1Var.getInteger(0))));
    }

    @Override // lc2.g
    public int c() {
        return 8;
    }

    @Override // lc2.g
    public void d() {
        z3 z3Var = z3.f97244a;
        String strB = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.b(strB, fx1.b.c(), "person_page_reward_level", "");
        String str = this.f297465h;
        if (str == null || str.length() == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f297465h);
        oq4.l.n(this.f297456d.getContext(), "webview", ".ui.tools.WebViewUI", intent, 1016);
    }
}
