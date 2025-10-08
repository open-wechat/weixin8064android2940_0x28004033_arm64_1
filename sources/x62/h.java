package x62;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class h extends o3 {
    public final ViewGroup L;
    public final EditText M;
    public final Button N;
    public final Context P;
    public final TextView Q;
    public View.OnClickListener R;
    public final z3 S;

    public h(Context context, String str, String str2, String str3, String str4) {
        super(context, 0, 0, false);
        this.P = context;
        i(R.layout.c8i);
        this.L = (ViewGroup) this.f198538g.findViewById(R.id.coi);
        EditText editText = (EditText) this.f198538g.findViewById(R.id.d98);
        this.M = editText;
        Button button = (Button) this.f198538g.findViewById(R.id.kao);
        this.N = button;
        button.setText(str4);
        this.Q = (TextView) this.f198538g.findViewById(R.id.dhl);
        ((TextView) this.f198538g.findViewById(R.id.odf)).setText(str);
        ((TextView) this.f198538g.findViewById(R.id.nqq)).setText(str2);
        Button button2 = (Button) this.f198538g.findViewById(R.id.f40719d23);
        button2.setText(str3);
        button2.setContentDescription(context.getResources().getString(R.string.b9a));
        button2.setOnClickListener(new a(this));
        View view = this.G;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/ui/NoticeCancelEditTipsDialog", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/ui/NoticeCancelEditTipsDialog", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        B();
        this.G.setOnClickListener(new b(this));
        button.setOnClickListener(new c(this));
        editText.addTextChangedListener(new d(this));
        y(48);
        z3 z3Var = new z3((Activity) context);
        this.S = z3Var;
        z3Var.f197543b = new e(this, context);
        z3Var.e();
        l(new f(this));
    }

    public void B() {
        Button button = this.N;
        button.setEnabled(true);
        Context context = this.P;
        button.setTextColor(context.getResources().getColor(R.color.f35675io));
        button.setBackground(context.getDrawable(R.drawable.f37860jk));
    }

    @Override // com.tencent.mm.ui.widget.dialog.o3
    public int c() {
        return R.layout.byn;
    }
}
