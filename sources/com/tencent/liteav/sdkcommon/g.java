package com.tencent.liteav.sdkcommon;

import android.R;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import x61.a1;

/* loaded from: classes14.dex */
final class g {

    /* renamed from: c */
    final Context f28072c;

    /* renamed from: e */
    final ArrayAdapter<String> f28074e;

    /* renamed from: f */
    WindowManager f28075f;

    /* renamed from: g */
    View f28076g;

    /* renamed from: h */
    TextView f28077h;

    /* renamed from: i */
    TextView f28078i;

    /* renamed from: j */
    Spinner f28079j;

    /* renamed from: k */
    ScrollView f28080k;

    /* renamed from: l */
    String f28081l;

    /* renamed from: o */
    final a f28084o;

    /* renamed from: a */
    final DisplayMetrics f28070a = new DisplayMetrics();

    /* renamed from: b */
    final WindowManager.LayoutParams f28071b = new WindowManager.LayoutParams();

    /* renamed from: p */
    private final int f28085p = -65536;

    /* renamed from: q */
    private boolean f28086q = false;

    /* renamed from: m */
    boolean f28082m = false;

    /* renamed from: n */
    int f28083n = 1920;

    /* renamed from: d */
    final Handler f28073d = new Handler(Looper.getMainLooper());

    public interface a {
        void a(int i16);
    }

    public class b implements View.OnTouchListener {

        /* renamed from: b */
        private int f28088b;

        /* renamed from: c */
        private int f28089c;

        private b() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f28088b = (int) motionEvent.getRawX();
                this.f28089c = (int) motionEvent.getRawY();
            } else if (action == 2) {
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                int i16 = rawX - this.f28088b;
                int i17 = rawY - this.f28089c;
                WindowManager.LayoutParams layoutParams = g.this.f28071b;
                int i18 = layoutParams.x + i16;
                layoutParams.x = i18;
                layoutParams.y += i17;
                this.f28088b = rawX;
                this.f28089c = rawY;
                layoutParams.x = Math.max(i18, 0);
                WindowManager.LayoutParams layoutParams2 = g.this.f28071b;
                layoutParams2.y = Math.max(layoutParams2.y, 0);
                g gVar = g.this;
                WindowManager.LayoutParams layoutParams3 = gVar.f28071b;
                int i19 = layoutParams3.x;
                DisplayMetrics displayMetrics = gVar.f28070a;
                int i26 = displayMetrics.widthPixels;
                if (i19 + i26 > i26) {
                    layoutParams3.width = i26 - i19;
                } else {
                    layoutParams3.width = i26;
                }
                int i27 = gVar.f28083n;
                layoutParams3.height = i27;
                if (gVar.f28082m) {
                    layoutParams3.height = i27 / 2;
                }
                int i28 = layoutParams3.y;
                int i29 = layoutParams3.height + i28;
                int i36 = displayMetrics.heightPixels;
                if (i29 > i36) {
                    layoutParams3.height = i36 - i28;
                }
                ViewGroup.LayoutParams layoutParams4 = gVar.f28080k.getLayoutParams();
                layoutParams4.height = g.this.b();
                g.this.f28080k.setLayoutParams(layoutParams4);
                g gVar2 = g.this;
                gVar2.f28075f.updateViewLayout(view, gVar2.f28071b);
            }
            view.performClick();
            return false;
        }

        public /* synthetic */ b(g gVar, byte b16) {
            this();
        }
    }

    public class c implements AdapterView.OnItemSelectedListener {
        private c() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i16, long j16) {
            if (view == null) {
                return;
            }
            ((TextView) view).setTextColor(-65536);
            g gVar = g.this;
            gVar.f28081l = gVar.f28074e.getItem(i16);
            g.this.f28084o.a(i16);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }

        public /* synthetic */ c(g gVar, byte b16) {
            this();
        }
    }

    public g(Context context, a aVar) {
        this.f28072c = context;
        this.f28084o = aVar;
        this.f28074e = new ArrayAdapter<>(context, R.layout.simple_spinner_item);
    }

    public final void a(boolean z16) {
        if (z16 == this.f28086q) {
            return;
        }
        if (z16) {
            this.f28075f.addView(this.f28076g, this.f28071b);
        } else {
            this.f28075f.removeView(this.f28076g);
        }
        this.f28086q = z16;
    }

    public final void b(String str) {
        TextView textView = this.f28077h;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final int b() {
        return Math.max((this.f28071b.height - a(a1.CTRL_INDEX)) - a(20), 0);
    }

    public final void a(String str) {
        TextView textView = this.f28078i;
        if (textView != null) {
            textView.setText(str);
        }
        this.f28073d.post(h.a(this));
    }

    public final void a() {
        TextView textView;
        Spinner spinner = this.f28079j;
        if (spinner == null || (textView = (TextView) spinner.getChildAt(spinner.getSelectedItemPosition())) == null) {
            return;
        }
        textView.setTextColor(-65536);
    }

    public final int a(int i16) {
        return (int) ((i16 * this.f28072c.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
