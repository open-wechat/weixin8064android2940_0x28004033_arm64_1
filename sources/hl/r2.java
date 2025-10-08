package hl;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class r2 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262902a;

    /* renamed from: b, reason: collision with root package name */
    public Button f262903b;

    /* renamed from: c, reason: collision with root package name */
    public View f262904c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f262905d;

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f262906e;

    /* renamed from: f, reason: collision with root package name */
    public Button f262907f;

    /* renamed from: g, reason: collision with root package name */
    public RecyclerView f262908g;

    /* renamed from: h, reason: collision with root package name */
    public ListView f262909h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f262910i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f262911j;

    /* renamed from: k, reason: collision with root package name */
    public RelativeLayout f262912k;

    /* renamed from: l, reason: collision with root package name */
    public RelativeLayout f262913l;

    public r2(View view) {
        this.f262902a = view;
    }

    public TextView a() {
        if (this.f262911j == null) {
            this.f262911j = (TextView) this.f262902a.findViewById(R.id.au7);
        }
        return this.f262911j;
    }

    public Button b() {
        if (this.f262907f == null) {
            this.f262907f = (Button) this.f262902a.findViewById(R.id.ct6);
        }
        return this.f262907f;
    }

    public Button c() {
        if (this.f262903b == null) {
            this.f262903b = (Button) this.f262902a.findViewById(R.id.g68);
        }
        return this.f262903b;
    }

    public ListView d() {
        if (this.f262909h == null) {
            this.f262909h = (ListView) this.f262902a.findViewById(R.id.mfg);
        }
        return this.f262909h;
    }

    public TextView e() {
        if (this.f262905d == null) {
            this.f262905d = (TextView) this.f262902a.findViewById(R.id.ttv);
        }
        return this.f262905d;
    }

    public RelativeLayout f() {
        if (this.f262913l == null) {
            this.f262913l = (RelativeLayout) this.f262902a.findViewById(R.id.tud);
        }
        return this.f262913l;
    }
}
