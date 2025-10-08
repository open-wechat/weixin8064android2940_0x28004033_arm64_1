package ko1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class x4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y4 f292544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanFilterDialog f292545e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a5 f292546f;

    public x4(y4 y4Var, CleanFilterDialog cleanFilterDialog, a5 a5Var) {
        this.f292544d = y4Var;
        this.f292545e = cleanFilterDialog;
        this.f292546f = a5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long[] jArrCopyOf;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$Adapter$ItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y4 y4Var = this.f292544d;
        b5 b5Var = (b5) y4Var.f292560e.f291832d.get(y4Var.getAdapterPosition());
        int adapterPosition = y4Var.getAdapterPosition();
        int i16 = b5Var.f291852c;
        CleanFilterDialog cleanFilterDialog = this.f292545e;
        if (i16 == cleanFilterDialog.f90374q && b5Var.f291853d == cleanFilterDialog.f90375r) {
            boolean z16 = b5Var.f291854e;
            com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(cleanFilterDialog.getContext());
            View viewInflate = LayoutInflater.from(cleanFilterDialog.getContext()).inflate(R.layout.f44268jc, (ViewGroup) null);
            Button button = (Button) viewInflate.findViewById(R.id.abp);
            TextView textView = (TextView) viewInflate.findViewById(R.id.abk);
            TextView[] textViewArr = {viewInflate.findViewById(R.id.abm), viewInflate.findViewById(R.id.ab8)};
            long[] jArr = cleanFilterDialog.f90373p;
            if (jArr != null) {
                jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
                kotlin.jvm.internal.o.f(jArrCopyOf, "copyOf(...)");
            } else {
                Calendar calendar = Calendar.getInstance();
                calendar.set(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, 0, 21, 0, 0, 0);
                calendar.clear(14);
                jArrCopyOf = new long[]{calendar.getTimeInMillis(), System.currentTimeMillis()};
            }
            v1Var.f198628s = new l5(v1Var);
            viewInflate.findViewById(R.id.f40426bz2).setOnClickListener(new m5(v1Var));
            p5 p5Var = new p5(textViewArr, cleanFilterDialog, jArrCopyOf, button, textView);
            textViewArr[0].setOnClickListener(p5Var);
            textViewArr[1].setOnClickListener(p5Var);
            button.setOnClickListener(new n5(v1Var, cleanFilterDialog, z16, jArrCopyOf, adapterPosition));
            CleanFilterDialog.c(jArrCopyOf, textViewArr, cleanFilterDialog, button, textView);
            v1Var.k(viewInflate);
            v1Var.q();
        } else {
            this.f292546f.v(adapterPosition);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$Adapter$ItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
