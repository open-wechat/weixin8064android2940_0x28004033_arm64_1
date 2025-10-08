package hl;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262852a;

    /* renamed from: b, reason: collision with root package name */
    public Button f262853b;

    /* renamed from: c, reason: collision with root package name */
    public EditText f262854c;

    /* renamed from: d, reason: collision with root package name */
    public Button f262855d;

    /* renamed from: e, reason: collision with root package name */
    public Button f262856e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerView f262857f;

    public p1(View view) {
        this.f262852a = view;
    }

    public Button a() {
        if (this.f262853b == null) {
            this.f262853b = (Button) this.f262852a.findViewById(R.id.str);
        }
        return this.f262853b;
    }

    public WxRecyclerView b() {
        if (this.f262857f == null) {
            this.f262857f = (WxRecyclerView) this.f262852a.findViewById(R.id.lqa);
        }
        return this.f262857f;
    }

    public Button c() {
        if (this.f262855d == null) {
            this.f262855d = (Button) this.f262852a.findViewById(R.id.ty7);
        }
        return this.f262855d;
    }
}
