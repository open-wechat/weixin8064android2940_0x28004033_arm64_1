package oz2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes10.dex */
public class w4 extends androidx.recyclerview.widget.h3 implements tz2.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final MMTextView f323463d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f323464e;

    /* renamed from: f, reason: collision with root package name */
    public final View f323465f;

    /* renamed from: g, reason: collision with root package name */
    public final CheckBox f323466g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f323467h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f323468i;

    /* renamed from: m, reason: collision with root package name */
    public final Context f323469m;

    public w4(View view) {
        super(view);
        this.f323469m = view.getContext();
        this.f323465f = view.findViewById(R.id.hzu);
        this.f323463d = (MMTextView) view.findViewById(R.id.hs8);
        this.f323464e = (TextView) view.findViewById(R.id.hs7);
        this.f323466g = (CheckBox) view.findViewById(R.id.c8j);
        this.f323467h = (WeImageView) view.findViewById(R.id.c8h);
        this.f323468i = (TextView) view.findViewById(R.id.hzv);
    }

    @Override // tz2.a0
    public void a() throws Resources.NotFoundException {
        this.f323465f.setBackground(this.f323469m.getResources().getDrawable(R.drawable.azm));
    }

    @Override // tz2.a0
    public void g() throws Resources.NotFoundException {
        this.f323465f.setBackgroundColor(this.f323469m.getResources().getColor(R.color.f35331b));
    }

    public w4(View view, int i16) {
        super(view);
    }
}
