package d35;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h1 f207858d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(h1 h1Var) {
        super(1);
        this.f207858d = h1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.c)) {
            LinkedList userNameList = state.f419610o;
            h1 h1Var = this.f207858d;
            h1Var.getClass();
            kotlin.jvm.internal.o.g(userNameList, "userNameList");
            com.tencent.mm.sdk.platformtools.m2.j("SelectContactConfirmResultUIC", "setResult() called with: action = 1, userNameList = " + userNameList.size(), null);
            AppCompatActivity activity = h1Var.getActivity();
            Intent intent = new Intent();
            ArrayList arrayList = new ArrayList();
            Iterator it = userNameList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((String) next).length() > 0) {
                    arrayList.add(next);
                }
            }
            intent.putExtra("Select_Conv_User", x8.c1(arrayList, ","));
            intent.putExtra("INTENT_KEY_ACTION", 1);
            activity.setResult(-1, intent);
            h1Var.getActivity().finish();
        }
        return oh5.f0.f319900a;
    }
}
