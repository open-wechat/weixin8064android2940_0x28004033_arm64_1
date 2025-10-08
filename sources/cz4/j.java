package cz4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes.dex */
public final class j extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public View f207152d;

    /* renamed from: e, reason: collision with root package name */
    public View f207153e;

    /* renamed from: f, reason: collision with root package name */
    public View f207154f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public static final void B3(j jVar) {
        jVar.getClass();
        bz4.a.f18829a.e(101);
        View viewInflate = ad.b(jVar.getActivity()).inflate(R.layout.bmc, (ViewGroup) null);
        o3 o3Var = new o3(jVar.getActivity(), 0, 0, false, false);
        ((TextView) viewInflate.findViewById(R.id.czv)).setTextColor(jVar.getColor(R.color.a0c));
        ((TextView) viewInflate.findViewById(R.id.cza)).setTextColor(jVar.getColor(R.color.BW_0_Alpha_0_5));
        TextView textView = (TextView) viewInflate.findViewById(R.id.f40701cz2);
        textView.setTextColor(jVar.getColor(R.color.Link_100));
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.f40702cz3);
        textView2.setTextColor(jVar.getColor(R.color.Link_100));
        ((Button) viewInflate.findViewById(R.id.czi)).setVisibility(8);
        ((Button) viewInflate.findViewById(R.id.czr)).setVisibility(8);
        Button button = (Button) viewInflate.findViewById(R.id.gfr);
        button.setVisibility(0);
        Button button2 = (Button) viewInflate.findViewById(R.id.gfs);
        button2.setVisibility(0);
        ((ImageView) viewInflate.findViewById(R.id.czg)).setImageResource(R.drawable.c69);
        o3Var.j(viewInflate);
        o3Var.A();
        button.setOnClickListener(new f(o3Var));
        button2.setOnClickListener(new g(o3Var, jVar));
        textView.setOnClickListener(new h(jVar));
        textView2.setOnClickListener(new i(jVar, o3Var));
    }
}
