package fq4;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.basis.ChatListController;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.d0;

/* loaded from: classes.dex */
public final class i extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ebm;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("IntentKey_MsgData");
        if (stringArrayListExtra == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(d0.q(stringArrayListExtra, 10));
        for (String str : stringArrayListExtra) {
            yn4.a aVar = new yn4.a();
            o.d(str);
            aVar.fromXml(str);
            arrayList.add(aVar);
        }
        AppCompatActivity activity = getActivity();
        BaseMvvmActivity baseMvvmActivity = activity instanceof BaseMvvmActivity ? (BaseMvvmActivity) activity : null;
        if (baseMvvmActivity != null) {
            Object[] objArr = new Object[1];
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!((yn4.a) obj).o()) {
                    arrayList2.add(obj);
                }
            }
            objArr[0] = Integer.valueOf(arrayList2.size());
            baseMvvmActivity.setMMTitle(baseMvvmActivity.getString(R.string.nu5, objArr));
            baseMvvmActivity.hideActionbarLine();
            baseMvvmActivity.setBackBtn(new h(this));
        }
        AppCompatActivity context = getActivity();
        View viewFindViewById = findViewById(R.id.lqa);
        o.f(viewFindViewById, "findViewById(...)");
        o.g(context, "context");
        ChatListController chatListController = new ChatListController(context, (RecyclerView) viewFindViewById);
        chatListController.bindItemTypeHelper(g.class);
        chatListController.bindMsg(arrayList);
    }
}
