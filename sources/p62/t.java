package p62;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public final class t implements q {

    /* renamed from: d, reason: collision with root package name */
    public final View f325130d;

    /* renamed from: e, reason: collision with root package name */
    public final MMActivity f325131e;

    /* renamed from: f, reason: collision with root package name */
    public final View f325132f;

    /* renamed from: g, reason: collision with root package name */
    public final View f325133g;

    /* renamed from: h, reason: collision with root package name */
    public final View f325134h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f325135i;

    public t(View root, MMActivity activity, p pVar) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f325130d = root;
        this.f325131e = activity;
        this.f325132f = root.findViewById(R.id.hwy);
        this.f325133g = root.findViewById(R.id.hvh);
        this.f325134h = root.findViewById(R.id.hyx);
        ImageView imageView = (ImageView) root.findViewById(R.id.bys);
        if (imageView != null) {
            imageView.setOnClickListener(new s(this));
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f325131e;
    }
}
