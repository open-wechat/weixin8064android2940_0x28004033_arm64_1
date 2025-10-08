package v44;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.textstatus.conversation.ui.TextStatusConversationFragment;
import com.tencent.mm.plugin.textstatus.conversation.ui.TextStatusGreetingActivity;
import com.tencent.mm.plugin.textstatus.ui.qe;
import d05.z;
import e54.x;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes9.dex */
public final class j implements di5.q {

    /* renamed from: d */
    public final TextStatusConversationFragment f378313d;

    public j(TextStatusConversationFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f378313d = fragment;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        ((Number) obj2).intValue();
        y44.a item = (y44.a) obj3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        boolean zA = z44.b.a(item);
        TextStatusConversationFragment textStatusConversationFragment = this.f378313d;
        if (zA) {
            int i16 = TextStatusGreetingActivity.f163306f;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Intent intent = new Intent(context, (Class<?>) TextStatusGreetingActivity.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/conversation/ui/TextStatusGreetingActivity$Companion", "start", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/textstatus/conversation/ui/TextStatusGreetingActivity$Companion", "start", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            x xVar = x.f218689d;
            c54.b bVarP = xVar.p();
            bVarP.getClass();
            String[] strArr = b64.i.f12824e;
            bVarP.f19700d.i("TextStatusLike", "update TextStatusGreetingItem set Read = 1 where Read != 1");
            bVarP.doNotify(c54.b.f19699f, 6, null);
            FragmentActivity activity = textStatusConversationFragment.getActivity();
            if (activity != null) {
                xVar.t();
                z zVar = z.f207384a;
                boolean z16 = activity instanceof AppCompatActivity;
                if (!z16) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
                ((qe) zVar.a(appCompatActivity).a(qe.class)).I3(1);
                if (!z16) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                c1 c1VarA = zVar.a(appCompatActivity).a(y44.m.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                f64.o.i(f64.o.f226133a, 51, null, y44.m.f429762g, 0, null, 0, 0, 0, 0, null, null, null, null, null, 16378, null);
            }
        } else {
            view.setSelected(true);
            String strA = tf1.a.a();
            wm.u uVar = textStatusConversationFragment.f61666u;
            if (uVar == null) {
                kotlin.jvm.internal.o.o("readyChattingUIC");
                throw null;
            }
            wm.t tVar = uVar.f393494d;
            if (tVar != null) {
                ((gx4.l) tVar).l(item.field_sessionId, strA, null, new i(item, this, view));
            }
        }
        return f0.f319900a;
    }
}
