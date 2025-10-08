package w13;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class t extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388391d;

    public t(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI, j jVar) {
        this.f388391d = luckyMoneyF2FQRCodeUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f388391d.f136419u).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) ((ArrayList) this.f388391d.f136419u).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        s sVar;
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388391d;
        if (view == null) {
            view = LayoutInflater.from(luckyMoneyF2FQRCodeUI).inflate(R.layout.buh, (ViewGroup) null);
            ImageView imageView = (ImageView) view.findViewById(R.id.j1u);
            ImageView imageView2 = (ImageView) view.findViewById(R.id.j1n);
            sVar = new s(this);
            sVar.f388388a = imageView;
            sVar.f388389b = imageView2;
            view.setTag(sVar);
        } else {
            sVar = (s) view.getTag();
        }
        String str = (String) ((HashMap) luckyMoneyF2FQRCodeUI.f136421v).get((String) ((ArrayList) luckyMoneyF2FQRCodeUI.f136419u).get(i16));
        z4.b(sVar.f388388a, null, str);
        if (x8.K0(luckyMoneyF2FQRCodeUI.M) || !luckyMoneyF2FQRCodeUI.M.equals(str)) {
            sVar.f388389b.setVisibility(4);
        } else {
            sVar.f388389b.setVisibility(0);
        }
        return view;
    }
}
