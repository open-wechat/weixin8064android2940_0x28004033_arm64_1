package c35;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.os.ResultReceiver;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f19379d;

    public c(n nVar, x25.l0 l0Var) {
        this.f19379d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/uic/atsomeone/AtSomeOneTopMenuUIC$onCreate$1$10$1$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f19379d;
        nVar.getClass();
        Intent intent = new Intent();
        intent.putExtra("KSelectUserList", "notify@all");
        intent.putExtra("chatroomName", nVar.f19413h);
        nVar.I3(1);
        nVar.getActivity().setResult(-1, intent);
        Bundle bundle = new Bundle();
        bundle.putString("KSelectUserList", "notify@all");
        bundle.putString("chatroomName", nVar.f19413h);
        ResultReceiver resultReceiver = (ResultReceiver) ((oh5.n) nVar.f19419q).getValue();
        if (resultReceiver != null) {
            resultReceiver.b(-1, bundle);
        }
        nVar.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/uic/atsomeone/AtSomeOneTopMenuUIC$onCreate$1$10$1$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
