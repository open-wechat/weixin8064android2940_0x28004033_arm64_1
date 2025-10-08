package qt2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class p5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f339966d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f339967e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f339968f;

    public p5(View view, int i16) {
        super(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.f39580ph);
        this.f339966d = imageView;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = i16;
        layoutParams.height = i16;
        imageView.setLayoutParams(layoutParams);
        this.f339967e = (TextView) view.findViewById(R.id.f39620qm);
        this.f339968f = (TextView) view.findViewById(R.id.f39552op);
    }
}
