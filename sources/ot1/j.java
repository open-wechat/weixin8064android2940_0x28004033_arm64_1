package ot1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final View f322273a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f322274b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f322275c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f322276d;

    public j(k kVar, View view) {
        this.f322276d = kVar;
        ImageView imageView = (ImageView) view.findViewById(R.id.def);
        this.f322274b = (ImageView) view.findViewById(R.id.ded);
        this.f322275c = (TextView) view.findViewById(R.id.dee);
        this.f322273a = view.findViewById(R.id.dbr);
        view.setAccessibilityDelegate(new h(this, kVar));
        imageView.setAccessibilityDelegate(new i(this, kVar));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = kVar.f322277d;
            view.setLayoutParams(layoutParams);
        }
    }
}
