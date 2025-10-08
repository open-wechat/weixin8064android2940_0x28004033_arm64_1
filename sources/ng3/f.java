package ng3;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileFollowMoreView;

/* loaded from: classes8.dex */
public final class f implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ BizProfileFollowMoreView f311158d;

    public f(BizProfileFollowMoreView bizProfileFollowMoreView) {
        this.f311158d = bizProfileFollowMoreView;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        hg3.a aVar = (hg3.a) holder.f20435i;
        Intent intent = new Intent();
        intent.putExtra("Contact_User", aVar.f261464d.f397238d.f415800e);
        intent.putExtra("Contact_Nick", aVar.f261464d.f397238d.f415799d);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("Contact_Scene", 251);
        intent.putExtra("KOpenArticleSceneFromScene", 126);
        BizProfileFollowMoreView bizProfileFollowMoreView = this.f311158d;
        oq4.l.j(bizProfileFollowMoreView.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        bizProfileFollowMoreView.getClickReporter().invoke(2303);
        lf0.g gVarA = aVar.a();
        gVarA.o("EventType", 2);
        gVarA.o("Pos", i16);
        sl3.r rVar = sl3.r.f357268a;
        String string = gVarA.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        rVar.a(0, string, new hg3.b(aVar), new hg3.c(aVar));
    }
}
