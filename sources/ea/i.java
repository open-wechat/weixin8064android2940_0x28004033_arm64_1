package ea;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes9.dex */
public class i {

    /* renamed from: a */
    public Object f219935a;

    /* renamed from: b */
    public Drawable f219936b;

    /* renamed from: c */
    public CharSequence f219937c;

    /* renamed from: d */
    public CharSequence f219938d;

    /* renamed from: e */
    public int f219939e = -1;

    /* renamed from: f */
    public View f219940f;

    /* renamed from: g */
    public TabLayout f219941g;

    /* renamed from: h */
    public k f219942h;

    public boolean a() {
        TabLayout tabLayout = this.f219941g;
        if (tabLayout != null) {
            return tabLayout.getSelectedTabPosition() == this.f219939e;
        }
        throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }

    public void b() {
        TabLayout tabLayout = this.f219941g;
        if (tabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        tabLayout.q(this, true);
    }

    public i c(CharSequence charSequence) {
        this.f219938d = charSequence;
        g();
        return this;
    }

    public i d(int i16) {
        this.f219940f = LayoutInflater.from(this.f219942h.getContext()).inflate(i16, (ViewGroup) this.f219942h, false);
        g();
        return this;
    }

    public i e(View view) {
        this.f219940f = view;
        g();
        return this;
    }

    public i f(CharSequence charSequence) {
        if (TextUtils.isEmpty(this.f219938d) && !TextUtils.isEmpty(charSequence)) {
            this.f219942h.setContentDescription(charSequence);
        }
        this.f219937c = charSequence;
        g();
        return this;
    }

    public void g() {
        k kVar = this.f219942h;
        if (kVar != null) {
            kVar.a();
        }
    }
}
