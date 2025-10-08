package cl3;

import android.content.ContentValues;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.tencent.mm.plugin.repairer.ui.RepairerChatroomDebugUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f24745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RepairerChatroomDebugUI f24746e;

    public a0(String str, RepairerChatroomDebugUI repairerChatroomDebugUI) {
        this.f24745d = str;
        this.f24746e = repairerChatroomDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerChatroomDebugUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lt4.i0 i0Var = gl.v1.M;
        ContentValues contentValues = new ContentValues();
        contentValues.put("spamStatus", (Integer) 1);
        lt4.h0 h0VarJ = gl.v1.P.j(this.f24745d);
        lt4.c1 c1VarJ = gl.v1.M.j(contentValues);
        c1VarJ.b(h0VarJ);
        int iF = c1VarJ.a().f(gl.v1.P1.L2());
        RepairerChatroomDebugUI repairerChatroomDebugUI = this.f24746e;
        if (iF > 0) {
            Toast.makeText((Context) repairerChatroomDebugUI, (CharSequence) "\u672c\u5730\u5c01\u7981\u6210\u529f", 0).show();
        } else {
            Toast.makeText((Context) repairerChatroomDebugUI, (CharSequence) "\u672c\u5730\u5c01\u7981\u5931\u8d25", 0).show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerChatroomDebugUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
