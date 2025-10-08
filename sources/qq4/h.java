package qq4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class h implements lh0.a {

    /* renamed from: a, reason: collision with root package name */
    public final View f339114a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f339115b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f339116c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f339117d;

    public h(n nVar) {
        this.f339117d = nVar;
        View rubbishView = nVar.f339129a.getRubbishView();
        this.f339114a = rubbishView;
        this.f339115b = (TextView) rubbishView.findViewById(R.id.m8h);
        this.f339116c = (ImageView) rubbishView.findViewById(R.id.m8f);
    }
}
