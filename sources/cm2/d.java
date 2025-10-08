package cm2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f25142d;

    /* renamed from: e */
    public final /* synthetic */ String f25143e;

    /* renamed from: f */
    public final /* synthetic */ k f25144f;

    public d(c75.s0 s0Var, String str, k kVar) {
        this.f25142d = s0Var;
        this.f25143e = str;
        this.f25144f = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f25142d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        em2.a aVar = ((com.tencent.mm.plugin.finder.uniComments.o0) this.f25144f.f25178e).f122552m;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        String userName = this.f25143e;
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
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
