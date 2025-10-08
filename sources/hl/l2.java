package hl;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes13.dex */
public class l2 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262776a;

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f262777b;

    /* renamed from: c, reason: collision with root package name */
    public FlowLayout f262778c;

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f262779d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f262780e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f262781f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f262782g;

    public l2(View view) {
        this.f262776a = view;
    }

    public WeImageView a() {
        if (this.f262779d == null) {
            this.f262779d = (WeImageView) this.f262776a.findViewById(R.id.sqw);
        }
        return this.f262779d;
    }

    public FlowLayout b() {
        if (this.f262778c == null) {
            this.f262778c = (FlowLayout) this.f262776a.findViewById(R.id.f42996tt3);
        }
        return this.f262778c;
    }
}
