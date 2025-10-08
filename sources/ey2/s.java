package ey2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.cu4;

/* loaded from: classes4.dex */
public class s extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224579d;

    public s(HoneyPayCardManagerUI honeyPayCardManagerUI, n nVar) {
        this.f224579d = honeyPayCardManagerUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f224579d.G.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (cu4) this.f224579d.G.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        HoneyPayCardManagerUI honeyPayCardManagerUI = this.f224579d;
        if (view == null) {
            viewInflate = LayoutInflater.from(honeyPayCardManagerUI.getContext()).inflate(R.layout.bjn, viewGroup, false);
            t tVar = new t(honeyPayCardManagerUI, null);
            tVar.f224588a = (TextView) viewInflate.findViewById(R.id.h2k);
            WalletTextView walletTextView = (WalletTextView) viewInflate.findViewById(R.id.h2i);
            tVar.f224589b = walletTextView;
            walletTextView.b();
            tVar.f224590c = viewInflate.findViewById(R.id.h2j);
            viewInflate.setTag(tVar);
        } else {
            viewInflate = view;
        }
        cu4 cu4Var = (cu4) honeyPayCardManagerUI.G.get(i16);
        t tVar2 = (t) viewInflate.getTag();
        tVar2.f224588a.setText(cu4Var.f396778d);
        tVar2.f224589b.setText(dy2.h.a(cu4Var.f396779e));
        if (tVar2.f224591d.G.size() == 1) {
            View view2 = tVar2.f224590c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI$SettingViewHolder", "setCreditLine", "(Lcom/tencent/mm/protocal/protobuf/PayCreditLine;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI$SettingViewHolder", "setCreditLine", "(Lcom/tencent/mm/protocal/protobuf/PayCreditLine;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = tVar2.f224590c;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI$SettingViewHolder", "setCreditLine", "(Lcom/tencent/mm/protocal/protobuf/PayCreditLine;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI$SettingViewHolder", "setCreditLine", "(Lcom/tencent/mm/protocal/protobuf/PayCreditLine;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i16) {
        return !x8.K0(((cu4) this.f224579d.G.get(i16)).f396780f);
    }
}
