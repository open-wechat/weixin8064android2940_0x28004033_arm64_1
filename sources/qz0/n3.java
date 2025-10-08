package qz0;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class n3 {

    /* renamed from: a */
    public int f341078a;

    /* renamed from: b */
    public final ImageView f341079b;

    /* renamed from: c */
    public final TextView f341080c;

    /* renamed from: d */
    public final TextView f341081d;

    /* renamed from: e */
    public final View f341082e;

    /* renamed from: f */
    public final TextView f341083f;

    /* renamed from: g */
    public final ProgressBar f341084g;

    /* renamed from: h */
    public final /* synthetic */ o3 f341085h;

    public n3(o3 o3Var, View view) {
        this.f341085h = o3Var;
        this.f341079b = (ImageView) view.findViewById(R.id.gq6);
        this.f341080c = (TextView) view.findViewById(R.id.gq_);
        View viewFindViewById = view.findViewById(R.id.gqa);
        this.f341082e = viewFindViewById;
        this.f341083f = (TextView) view.findViewById(R.id.gqb);
        this.f341084g = (ProgressBar) view.findViewById(R.id.gq9);
        this.f341081d = (TextView) view.findViewById(R.id.gq7);
        viewFindViewById.setOnClickListener(new m3(this, o3Var));
    }
}
