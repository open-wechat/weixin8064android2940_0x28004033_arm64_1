package l83;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.multitalk.model.u0;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.plugin.multitalk.ui.widget.avatar_view.MultiTalkAvatarLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.Collections;
import k83.g3;
import k83.v2;
import k83.w2;
import ph5.o1;
import r53.i3;
import rg0.j1;

/* loaded from: classes12.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f296665d;

    /* renamed from: e */
    public final /* synthetic */ MultiTalkAvatarLayout f296666e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(p pVar, MultiTalkAvatarLayout multiTalkAvatarLayout) {
        super(0);
        this.f296665d = pVar;
        this.f296666e = multiTalkAvatarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        d3 d3VarN;
        m83.b0 b0Var;
        p pVar = this.f296665d;
        boolean zA = pVar.f296659g.a();
        MultiTalkAvatarLayout multiTalkAvatarLayout = this.f296666e;
        if (zA) {
            x layoutAdapter = multiTalkAvatarLayout.getLayoutAdapter();
            if (layoutAdapter != null) {
                String username = pVar.f296659g.f141488b;
                kotlin.jvm.internal.o.g(username, "username");
                String strK2 = null;
                m2.j("MicroMsg.MT.MultiTalkAvatarLayoutAdapter", "openScreenCastBig: ".concat(username), null);
                layoutAdapter.a(o1.a(username), username);
                g3 g3Var = layoutAdapter.f296673a;
                g3Var.getClass();
                m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "openScreenCastBig: ".concat(username), null);
                View viewJ = g3Var.j();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewJ, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "openScreenCastBigVideo", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewJ.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewJ, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "openScreenCastBigVideo", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                g3Var.i().c(username);
                g3Var.i().setVisibility(0);
                g3Var.i().setOnClickListener(new v2(g3Var));
                g3Var.d().setVisibility(8);
                g3Var.r(true);
                g3Var.e().h(false, true);
                g3Var.f().setOnClickListener(new w2(g3Var));
                o83.a aVar = g3Var.f287411t;
                if (aVar != null && (b0Var = aVar.f317321f) != null) {
                    b0Var.g();
                }
                o83.a aVar2 = g3Var.f287411t;
                oh5.g gVar = g3Var.f287406o;
                if (aVar2 != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) ((oh5.n) gVar).getValue();
                    kotlin.jvm.internal.o.f(relativeLayout, "<get-screenCasePluginLayout>(...)");
                    aVar2.g(relativeLayout);
                }
                MultiTalkMainUI multiTalkMainUI = g3Var.f287392a;
                o83.a aVar3 = new o83.a(multiTalkMainUI);
                RelativeLayout relativeLayout2 = (RelativeLayout) ((oh5.n) gVar).getValue();
                kotlin.jvm.internal.o.f(relativeLayout2, "<get-screenCasePluginLayout>(...)");
                relativeLayout2.removeAllViews();
                m83.b0 b0Var2 = aVar3.f317321f;
                if (b0Var2 != null) {
                    b0Var2.e(relativeLayout2);
                }
                g3Var.f287411t = aVar3;
                g3Var.l().f141456p.observe(multiTalkMainUI, (androidx.lifecycle.k0) ((oh5.n) g3Var.f287414w).getValue());
                r83.j jVar = r83.j.f343390a;
                o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
                if (o3VarFa != null && (d3VarN = o3VarFa.n(username, true)) != null) {
                    strK2 = d3VarN.k2();
                }
                if (strK2 != null) {
                    username = strK2;
                }
                g3Var.f287409r = jVar.f(multiTalkMainUI, username);
                ((TextView) ((oh5.n) g3Var.f287407p).getValue()).setText(g3Var.f287409r);
            }
        } else {
            int i16 = MultiTalkAvatarLayout.f141553q;
            multiTalkAvatarLayout.b(pVar);
            if (multiTalkAvatarLayout.f141558h == -1) {
                u0.a(10);
            } else {
                u0.a(9);
            }
        }
        return oh5.f0.f319900a;
    }
}
