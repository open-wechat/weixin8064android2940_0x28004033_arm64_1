package rs2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class g1 extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ h1 f349052b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(h1 h1Var) {
        super(h1Var);
        this.f349052b = h1Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        h1 h1Var = (h1) gVar;
        f1 f1Var = (f1) eVar;
        View view = f1Var.f349044d;
        h1 h1Var2 = this.f349052b;
        e3.h(view, h1Var2.f283906d);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(f1Var.f349041a, h1Var.f349057r);
        TextView textView = f1Var.f349042b;
        fs2.i iVarA = fs2.i.a(h1Var.f349058s, h1Var2.f283907e);
        iVarA.f233073h = textView.getPaint();
        e3.a(es2.q.d(iVarA).f233078a, f1Var.f349042b);
        e3.b(context.getString(R.string.idv, Integer.valueOf(h1Var.f349059t)), f1Var.f349043c);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bd5, viewGroup, false);
        f1 f1Var = this.f349052b.f349061v;
        f1Var.f349041a = (ImageView) viewInflate.findViewById(R.id.a_4);
        f1Var.f349042b = (TextView) viewInflate.findViewById(R.id.kbq);
        f1Var.f349043c = (TextView) viewInflate.findViewById(R.id.jt4);
        f1Var.f349044d = viewInflate.findViewById(R.id.jt6);
        viewInflate.setTag(f1Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        Intent intent = new Intent();
        boolean z16 = x8.f182599a;
        intent.putExtra("Chat_User", "notifymessage");
        intent.putExtra("key_notify_message_real_username", ((h1) gVar).f349057r);
        intent.putExtra("finish_direct", true);
        intent.putExtra("chat_from_scene", 6);
        oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
        return true;
    }
}
