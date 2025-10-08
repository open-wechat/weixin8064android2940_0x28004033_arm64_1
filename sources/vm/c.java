package vm;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.ChatBoxGroupActionStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f384572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f384573e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f384574f;

    public c(i1 i1Var, Context context, String str) {
        this.f384572d = i1Var;
        this.f384573e = context;
        this.f384574f = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/util/ConvBoxTip$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f384572d.t();
        Intent intent = new Intent();
        intent.setClassName(this.f384573e, "com.tencent.mm.ui.LauncherUI");
        SharedPreferences sharedPreferencesD = a3.d();
        if (sharedPreferencesD != null) {
            sharedPreferencesD.edit().putBoolean("conversation_box_tip", true).apply();
        }
        intent.setFlags(67108864);
        Context context = this.f384573e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/chatroom/util/ConvBoxTip$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/chatroom/util/ConvBoxTip$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ChatBoxGroupActionStruct chatBoxGroupActionStruct = new ChatBoxGroupActionStruct();
        chatBoxGroupActionStruct.f52879d = chatBoxGroupActionStruct.b("roomUsername", this.f384574f, true);
        chatBoxGroupActionStruct.f52880e = 3L;
        chatBoxGroupActionStruct.k();
        ie0.a.h(this, "com/tencent/mm/chatroom/util/ConvBoxTip$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
