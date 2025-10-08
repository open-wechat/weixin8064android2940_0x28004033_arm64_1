package qz0;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class g4 {

    /* renamed from: a */
    public int f341022a;

    /* renamed from: b */
    public String f341023b;

    /* renamed from: c */
    public int f341024c;

    /* renamed from: d */
    public final TextView f341025d;

    /* renamed from: e */
    public final TextView f341026e;

    /* renamed from: f */
    public final TextView f341027f;

    /* renamed from: g */
    public final ImageView f341028g;

    /* renamed from: h */
    public final View f341029h;

    /* renamed from: i */
    public final TextView f341030i;

    /* renamed from: j */
    public final ProgressBar f341031j;

    /* renamed from: k */
    public final /* synthetic */ h4 f341032k;

    public g4(h4 h4Var, View view) {
        this.f341032k = h4Var;
        this.f341025d = (TextView) view.findViewById(R.id.gel);
        this.f341028g = (ImageView) view.findViewById(R.id.gek);
        this.f341026e = (TextView) view.findViewById(R.id.gem);
        this.f341027f = (TextView) view.findViewById(R.id.gep);
        View viewFindViewById = view.findViewById(R.id.gej);
        this.f341029h = viewFindViewById;
        this.f341030i = (TextView) view.findViewById(R.id.geo);
        this.f341031j = (ProgressBar) view.findViewById(R.id.gen);
        viewFindViewById.setOnClickListener(new f4(this, h4Var));
    }
}
