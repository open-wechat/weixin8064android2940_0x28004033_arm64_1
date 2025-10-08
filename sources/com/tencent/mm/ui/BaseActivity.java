package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public abstract class BaseActivity extends AppCompatActivity {

    /* renamed from: z */
    public static final /* synthetic */ int f184991z = 0;
    private View actionbarView;

    /* renamed from: e */
    public androidx.appcompat.app.b f184992e;

    /* renamed from: f */
    public TextView f184993f;

    /* renamed from: g */
    public TextView f184994g;

    /* renamed from: h */
    public View f184995h;

    /* renamed from: i */
    public View f184996i;

    /* renamed from: m */
    public ImageView f184997m;

    /* renamed from: n */
    public Context f184998n;

    /* renamed from: p */
    public WeImageView f185000p;

    /* renamed from: q */
    public WeImageView f185001q;

    /* renamed from: r */
    public TextView f185002r;

    /* renamed from: s */
    public MenuItem f185003s;

    /* renamed from: t */
    public MenuItem f185004t;

    /* renamed from: u */
    public int f185005u;

    /* renamed from: v */
    public int f185006v;

    /* renamed from: w */
    public t1 f185007w;

    /* renamed from: o */
    public int f184999o = 0;

    /* renamed from: x */
    public boolean f185008x = false;

    /* renamed from: y */
    public final LinkedList f185009y = new LinkedList();

    private void J6() {
        TextView textView = this.f184993f;
        if (textView == null) {
            return;
        }
        if (this.f185008x) {
            textView.setTextColor(this.f184998n.getResources().getColor(R.color.by));
        } else {
            textView.setTextColor(this.f184998n.getResources().getColor(R.color.bx));
        }
    }

    public void F6(int i16, int i17, String str, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener, t1 t1Var) {
        LinkedList linkedList;
        s1 s1Var = new s1();
        s1Var.f196563a = i16;
        s1Var.f196564b = i17;
        s1Var.f196565c = str;
        s1Var.f196570h = onMenuItemClickListener;
        s1Var.f196571i = onLongClickListener;
        s1Var.f196569g = t1Var;
        if (i17 == R.drawable.bu_ && (str == null || str.length() <= 0)) {
            s1Var.f196565c = getString(R.string.cf);
        }
        int i18 = s1Var.f196563a;
        int i19 = 0;
        while (true) {
            linkedList = this.f185009y;
            if (i19 >= linkedList.size()) {
                break;
            }
            if (((s1) linkedList.get(i19)).f196563a == i18) {
                kk.a("BaseActivity", "match menu, id \uff1a" + i18 + ", remove it", new Object[0]);
                linkedList.remove(i19);
                break;
            }
            i19++;
        }
        linkedList.add(s1Var);
        new Handler().postDelayed(new q1(this), 200L);
    }

    public void G6(int i16) {
        if (this.f184992e == null) {
            return;
        }
        this.f184999o = i16;
        this.f185008x = gk.g(i16);
        this.f184992e.w(new ColorDrawable(this.f184999o));
        getWindow().setStatusBarColor(this.f184999o);
        View decorView = getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(this.f185008x ? systemUiVisibility & (-8193) : systemUiVisibility | 8192);
        if (this.f185008x) {
            this.f184997m.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        } else {
            this.f184997m.setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        }
        I6();
        J6();
        TextView textView = this.f184994g;
        if (textView != null) {
            if (this.f185008x) {
                textView.setTextColor(this.f184998n.getResources().getColor(R.color.bu));
            } else {
                textView.setTextColor(this.f184998n.getResources().getColor(R.color.bt));
            }
        }
        WeImageView weImageView = this.f185001q;
        if (weImageView == null) {
            return;
        }
        if (this.f185008x) {
            weImageView.setImageResource(R.drawable.bue);
        } else {
            weImageView.setImageResource(R.drawable.bua);
        }
    }

    public void H6(MenuItem.OnMenuItemClickListener onMenuItemClickListener, int i16, r1 r1Var) {
        androidx.appcompat.app.b bVar = this.f184992e;
        if (bVar == null) {
            return;
        }
        if (onMenuItemClickListener == null) {
            bVar.B(false);
        } else {
            bVar.B(false);
            View view = this.f184996i;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/BaseActivity", "setBackBtn", "(Landroid/view/MenuItem$OnMenuItemClickListener;ILcom/tencent/mm/ui/BaseActivity$LeftIconStyle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/BaseActivity", "setBackBtn", "(Landroid/view/MenuItem$OnMenuItemClickListener;ILcom/tencent/mm/ui/BaseActivity$LeftIconStyle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f184996i.setOnClickListener(new m1(this, onMenuItemClickListener));
            }
        }
        if (i16 != 0) {
            this.f185005u = i16;
        }
        if (r1Var == r1.NONE) {
            this.f185005u = 0;
        }
        if (r1Var == r1.BACK) {
            this.f185005u = R.drawable.bu7;
        } else if (r1Var == r1.CLOSE) {
            this.f185005u = R.drawable.bu9;
        }
        ImageView imageView = this.f184997m;
        if (imageView != null && this.f185005u != 0) {
            imageView.setVisibility(0);
            this.f184997m.setImageResource(this.f185005u);
        }
        if (this.f185008x) {
            this.f184997m.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        } else {
            this.f184997m.setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        }
    }

    public final void I6() {
        int i16;
        t1 t1Var = this.f185007w;
        if (t1Var == t1.TEXT) {
            TextView textView = this.f185002r;
            if (textView == null) {
                return;
            }
            if (this.f185008x) {
                textView.setTextColor(this.f184998n.getResources().getColorStateList(R.color.ab3));
                return;
            } else {
                textView.setTextColor(this.f184998n.getResources().getColorStateList(R.color.fd));
                return;
            }
        }
        if (t1Var == t1.ADD) {
            this.f185006v = R.drawable.bu6;
        } else if (t1Var == t1.MORE) {
            this.f185006v = R.drawable.bu_;
        } else if (t1Var == t1.SEARCH) {
            this.f185006v = R.drawable.bua;
        }
        WeImageView weImageView = this.f185000p;
        if (weImageView == null || (i16 = this.f185006v) == 0) {
            return;
        }
        weImageView.setImageResource(i16);
        if (this.f185008x) {
            this.f185000p.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        } else {
            this.f185000p.getDrawable().setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        }
    }

    public abstract int getLayoutId();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setTheme(getApplicationContext().getSharedPreferences("SETTING_COLOR", 0).getInt("APP_THEME_COLOR", -16777216));
        setContentView(getLayoutId());
        this.f184998n = this;
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        this.f184992e = supportActionBar;
        if (supportActionBar != null) {
            supportActionBar.I(new ColorDrawable(getResources().getColor(android.R.color.transparent)));
            this.f184992e.F(false);
            this.f184992e.B(false);
            this.f184992e.E(false);
            this.f184992e.D(true);
            this.f184992e.y(LayoutInflater.from(this).inflate(R.layout.bj, (ViewGroup) null));
            if (this.f184999o == 0) {
                this.f184999o = lk.c(this.f184998n, R.attr.aj);
            }
            this.f185008x = gk.g(this.f184999o);
            this.f184992e.w(new ColorDrawable(this.f184999o));
            this.f184993f = (TextView) findViewById(android.R.id.text1);
            this.f184994g = (TextView) findViewById(android.R.id.text2);
            this.f184995h = findViewById(R.id.oct);
            this.f184996i = findViewById(R.id.actionbar_up_indicator);
            this.f184997m = (ImageView) findViewById(R.id.actionbar_up_indicator_btn);
            H6(new l1(this), 0, r1.BACK);
        }
        lk.e(this.f184998n, R.dimen.ay);
        lk.e(this.f184998n, R.dimen.iu);
        if (this.f184999o == 0) {
            this.f184999o = lk.c(this.f184998n, R.attr.aj);
        }
        Window window = getWindow();
        window.clearFlags(201326592);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(this.f184999o);
        View decorView = getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(this.f185008x ? systemUiVisibility & (-8193) : systemUiVisibility | 8192);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        LinkedList linkedList = this.f185009y;
        kk.a("BaseActivity", "on create option menu, menuCache size:%d", Integer.valueOf(linkedList.size()));
        boolean z16 = false;
        if (this.f184992e == null || linkedList.size() == 0) {
            kk.f("BaseActivity", "error, mActionBar is null or cache size:%d", Integer.valueOf(linkedList.size()));
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                s1 s1Var = (s1) it.next();
                int i16 = s1Var.f196563a;
                if (i16 != 16908332) {
                    if (s1Var.f196569g == t1.SEARCH) {
                        this.f185003s = menu.add(0, i16, 0, s1Var.f196565c);
                        n1 n1Var = new n1(this, s1Var);
                        if (s1Var.f196568f == null) {
                            s1Var.f196568f = View.inflate(this.f184998n, R.layout.b9, null);
                        }
                        WeImageView weImageView = (WeImageView) s1Var.f196568f.findViewById(R.id.fq);
                        this.f185001q = weImageView;
                        weImageView.setVisibility(0);
                        WeImageView weImageView2 = this.f185001q;
                        if (weImageView2 != null) {
                            if (this.f185008x) {
                                weImageView2.setImageResource(R.drawable.bue);
                            } else {
                                weImageView2.setImageResource(R.drawable.bua);
                            }
                        }
                        this.f185001q.setOnClickListener(n1Var);
                        this.f185001q.setEnabled(true);
                        this.f185003s.setActionView(s1Var.f196568f);
                        this.f185003s.setEnabled(true);
                        this.f185003s.setVisible(true);
                    } else {
                        this.f185004t = menu.add(0, i16, 0, s1Var.f196565c);
                        o1 o1Var = new o1(this, s1Var);
                        p1 p1Var = new p1(this, s1Var);
                        t1 t1Var = s1Var.f196569g;
                        this.f185007w = t1Var;
                        t1 t1Var2 = t1.GREEN_TEXT;
                        if (t1Var == t1Var2 || t1Var == t1.TEXT) {
                            if (s1Var.f196566d == null) {
                                s1Var.f196566d = View.inflate(this.f184998n, R.layout.b9, null);
                            }
                            TextView textView = (TextView) s1Var.f196566d.findViewById(R.id.fu);
                            this.f185002r = textView;
                            textView.setVisibility(0);
                            this.f185002r.setText(s1Var.f196565c);
                            if (s1Var.f196569g == t1Var2) {
                                this.f185002r.setTextColor(this.f184998n.getResources().getColorStateList(R.color.fs));
                            } else {
                                I6();
                            }
                            this.f185002r.setOnClickListener(o1Var);
                            this.f185002r.setOnLongClickListener(p1Var);
                            this.f185002r.setEnabled(true);
                            this.f185004t.setActionView(s1Var.f196566d);
                        } else {
                            int i17 = s1Var.f196564b;
                            if (i17 != 0) {
                                this.f185006v = i17;
                            }
                            if (t1Var == t1.NONE) {
                                this.f185006v = 0;
                            }
                            if (s1Var.f196567e == null) {
                                s1Var.f196567e = View.inflate(this.f184998n, R.layout.b9, null);
                            }
                            this.f185000p = (WeImageView) s1Var.f196567e.findViewById(R.id.fq);
                            I6();
                            if (this.f185006v != 0) {
                                this.f185000p.setVisibility(0);
                                this.f185000p.setOnClickListener(o1Var);
                                this.f185000p.setOnLongClickListener(p1Var);
                                this.f185000p.setEnabled(true);
                                this.f185004t.setActionView(s1Var.f196567e);
                            }
                        }
                        this.f185004t.setEnabled(true);
                        this.f185004t.setVisible(true);
                        MenuItem menuItem = this.f185004t;
                        if (menuItem != null) {
                            menuItem.setShowAsAction(2);
                        }
                    }
                }
            }
            MenuItem menuItem2 = this.f185003s;
            if (menuItem2 != null) {
                menuItem2.setShowAsAction(2);
            }
            z16 = true;
        }
        if (z16) {
            return true;
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        TextView textView;
        if (this.f184992e == null || (textView = this.f184993f) == null) {
            return;
        }
        textView.setText(charSequence.toString());
        J6();
    }
}
