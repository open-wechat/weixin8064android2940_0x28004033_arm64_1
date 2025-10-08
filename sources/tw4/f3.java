package tw4;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class f3 extends com.tencent.mm.ui.widget.dialog.o3 {
    public final TextView L;
    public final EditText M;
    public final Button N;
    public final Context P;
    public final int Q;
    public final TextView R;

    public f3(Context context, boolean z16) {
        super(context, 0, 0, z16);
        this.Q = 36;
        this.P = context;
        i(R.layout.bit);
        this.L = (TextView) this.f198538g.findViewById(R.id.f43510ob2);
        EditText editText = (EditText) this.f198538g.findViewById(R.id.d98);
        this.M = editText;
        Button button = (Button) this.f198538g.findViewById(R.id.kao);
        this.N = button;
        this.R = (TextView) this.f198538g.findViewById(R.id.dhl);
        ImageView imageView = (ImageView) this.f198538g.findViewById(R.id.f40719d23);
        imageView.setImageDrawable(gk.e(context, R.raw.icons_filled_close, context.getResources().getColor(R.color.f35552f5)));
        imageView.setContentDescription(context.getResources().getString(R.string.b9a));
        imageView.setOnClickListener(new z2(this));
        View view = this.G;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMHalfBottomEditDialog", "<init>", "(Landroid/content/Context;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/base/MMHalfBottomEditDialog", "<init>", "(Landroid/content/Context;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        button.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_2));
        button.setBackground(context.getDrawable(R.drawable.f37871jy));
        button.setEnabled(false);
        this.G.setOnClickListener(new a3(this));
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(36), new e3(this)});
        editText.addTextChangedListener(new b3(this));
        y(48);
    }

    public void B() {
        Button button = this.N;
        button.setEnabled(false);
        Context context = this.P;
        button.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_2));
        button.setBackground(context.getDrawable(R.drawable.f37871jy));
    }

    @Override // com.tencent.mm.ui.widget.dialog.o3
    public int c() {
        return R.layout.byn;
    }
}
