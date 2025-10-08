package cm2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f25210d;

    /* renamed from: e */
    public final /* synthetic */ String f25211e;

    /* renamed from: f */
    public final /* synthetic */ w f25212f;

    public r(c75.s0 s0Var, String str, w wVar) {
        this.f25210d = s0Var;
        this.f25211e = str;
        this.f25212f = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f25210d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        em2.a aVar = ((com.tencent.mm.plugin.finder.uniComments.o0) this.f25212f.f25232e).f122552m;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        String userName = this.f25211e;
        kotlin.jvm.internal.o.g(userName, "userName");
        Intent intent = new Intent();
        intent.putExtra("Contact_User", userName);
        String str = aVar.f222073a;
        if (str == null) {
            str = "";
        }
        intent.putExtra("key_text_status_comment_id", str);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 60);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
