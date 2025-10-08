package j52;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tc;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import wq4.cv0;
import wq4.oj1;
import zd2.q6;

/* loaded from: classes.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f276970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cv0 f276971e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q6 f276972f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NeatTextView f276973g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Button f276974h;

    public e(l lVar, cv0 cv0Var, q6 q6Var, NeatTextView neatTextView, Button button) {
        this.f276970d = lVar;
        this.f276971e = cv0Var;
        this.f276972f = q6Var;
        this.f276973g = neatTextView;
        this.f276974h = button;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oj1 oj1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/uic/ChatRoomCustomUIC$beforeGotoLive$2$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        l lVar = this.f276970d;
        intent.putExtra("KEY_PARAMS_FIRST_ENTER_WHITE_LIST", lVar.f277078e);
        intent.putExtra("KEY_PARAMS_WHITE_LIST_UNSELECT", lVar.f277079f);
        intent.putExtra("KEY_PARAMS_WHITE_LIST_CHATROOM_ID", lVar.f277077d);
        cv0 cv0Var = this.f276971e;
        intent.putExtra("KEY_PARAMS_IS_SUPER_FANS_CLUB", (cv0Var == null || (oj1Var = cv0Var.A) == null) ? false : oj1Var.getBoolean(10));
        boolean z16 = lVar.f277078e;
        if (z16) {
            lVar.f277078e = !z16;
        }
        q6 q6Var = this.f276972f;
        q6Var.c(intent);
        intent.setClass(lVar.getContext(), FinderLiveVisitorWhiteListUI.class);
        AppCompatActivity activity = lVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        ((tc) ((MMFragmentActivity) activity).startActivityForResult(intent)).f196675a = new d(lVar, q6Var, this.f276973g, this.f276974h);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/uic/ChatRoomCustomUIC$beforeGotoLive$2$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
