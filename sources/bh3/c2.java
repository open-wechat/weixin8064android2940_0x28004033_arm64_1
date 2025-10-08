package bh3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.MailAddrListUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class c2 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f15958d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f15959e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MailAddrListUI f15960f;

    public c2(MailAddrListUI mailAddrListUI, Context context) {
        this.f15960f = mailAddrListUI;
        this.f15958d = context;
    }

    public final String a(xg3.u uVar) {
        if (uVar == null) {
            return null;
        }
        String str = uVar.f423521h;
        char cCharAt = str.length() > 1 ? str.charAt(0) : '~';
        if (cCharAt != '{') {
            return (cCharAt == '~' || !x8.y0(cCharAt)) ? "~" : String.valueOf(cCharAt);
        }
        char cCharAt2 = str.charAt(1);
        return x8.O0(cCharAt2) ? String.valueOf(cCharAt2) : "~";
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f15960f.f145661m.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (xg3.u) this.f15960f.f145661m.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        b2 b2Var;
        if (view == null || view.getTag() == null) {
            b2Var = new b2(this);
            view = View.inflate(this.f15958d, R.layout.cbe, null);
            b2Var.f15945a = (TextView) view.findViewById(R.id.ldv);
            b2Var.f15946b = (TextView) view.findViewById(R.id.ldx);
            b2Var.f15947c = (TextView) view.findViewById(R.id.ldu);
            b2Var.f15948d = (CheckBox) view.findViewById(R.id.ldy);
            view.setTag(b2Var);
        } else {
            b2Var = (b2) view.getTag();
        }
        MailAddrListUI mailAddrListUI = this.f15960f;
        xg3.u uVar = (xg3.u) mailAddrListUI.f145661m.get(i16);
        xg3.u uVar2 = i16 > 0 ? (xg3.u) mailAddrListUI.f145661m.get(i16 - 1) : null;
        String strA = a(uVar);
        String strA2 = a(uVar2);
        if (strA == null || strA.equals(strA2)) {
            b2Var.f15945a.setVisibility(8);
        } else {
            b2Var.f15945a.setText(strA.toUpperCase());
            b2Var.f15945a.setVisibility(0);
        }
        b2Var.f15946b.setText(uVar.f423518e);
        b2Var.f15947c.setText(uVar.f423519f);
        b2Var.f15948d.setChecked(((HashMap) this.f15959e).get(uVar.f423519f) != null);
        return view;
    }
}
