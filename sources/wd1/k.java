package wd1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.AuthorizeItemListView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class k extends b {
    public AuthorizeItemListView X;
    public LinearLayout Y;
    public final Context Z;

    public k(Context context, List list, String str, String str2, f fVar) {
        super(context, R.style.wf);
        this.Z = context;
        boolean z16 = x8.f182599a;
        str = str == null ? "" : str;
        ArrayList arrayList = list instanceof ArrayList ? (ArrayList) list : new ArrayList(list);
        if (arrayList == null || arrayList.size() <= 0) {
            throw new IllegalArgumentException("scopeInfoList is empty or null");
        }
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.e9, (ViewGroup) null);
        setContentView(viewGroup);
        wt0.d0.f417016a.a((ImageView) viewGroup.findViewById(R.id.a17), str2, R.drawable.cbh, wt0.q0.f417042d);
        ((TextView) viewGroup.findViewById(R.id.a1p)).setText(context.getString(R.string.ghf, str));
        this.X = (AuthorizeItemListView) viewGroup.findViewById(R.id.a81);
        this.X.setAdapter((ListAdapter) new i(arrayList));
        if (arrayList.size() > 5) {
            this.X.f185631d = arrayList.size();
            LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(R.id.a8b);
            this.Y = linearLayout;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.a4b);
            this.Y.setLayoutParams(layoutParams);
        }
        ((Button) viewGroup.findViewById(R.id.ioc)).setOnClickListener(new c(this, arrayList, fVar, this));
        ((Button) viewGroup.findViewById(R.id.ipb)).setOnClickListener(new d(this, arrayList, fVar, this));
        setCanceledOnTouchOutside(false);
        setOnCancelListener(new e(this, fVar));
    }
}
