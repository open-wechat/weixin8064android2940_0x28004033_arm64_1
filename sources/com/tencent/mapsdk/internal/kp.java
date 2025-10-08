package com.tencent.mapsdk.internal;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/* loaded from: classes11.dex */
public final class kp {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public Toast f31602a;

        /* renamed from: b, reason: collision with root package name */
        private int f31603b;

        /* renamed from: c, reason: collision with root package name */
        private int f31604c;

        /* renamed from: d, reason: collision with root package name */
        private int f31605d;

        /* renamed from: e, reason: collision with root package name */
        private String f31606e;

        /* renamed from: f, reason: collision with root package name */
        private String f31607f;

        /* renamed from: g, reason: collision with root package name */
        private TextView f31608g;

        /* renamed from: h, reason: collision with root package name */
        private TextView f31609h;

        /* renamed from: i, reason: collision with root package name */
        private TextView f31610i;

        /* renamed from: j, reason: collision with root package name */
        private Context f31611j;

        public a(Context context) {
            this.f31611j = context;
        }

        private a b(String str) {
            return a(str, 8388611);
        }

        private void c() {
            Toast toast = this.f31602a;
            if (toast != null) {
                toast.cancel();
            }
        }

        public final boolean b() {
            Toast toast = this.f31602a;
            if (toast == null) {
                return false;
            }
            toast.show();
            return true;
        }

        public final a a(Context context, View view, int i16) {
            Toast toast = new Toast(context);
            this.f31602a = toast;
            toast.setView(view);
            this.f31602a.setDuration(i16);
            this.f31603b = this.f31602a.getGravity();
            return this;
        }

        public final ViewGroup a(Context context, String str, String str2) {
            this.f31606e = str;
            this.f31607f = str2;
            LinearLayout linearLayout = new LinearLayout(context);
            int iA = kl.a(context, 5);
            int iA2 = kl.a(context, 10);
            linearLayout.setPadding(iA2, iA, iA2, iA);
            linearLayout.setBackgroundColor(-12303292);
            linearLayout.setOrientation(1);
            if (!TextUtils.isEmpty(str)) {
                this.f31609h = new TextView(context);
                int iA3 = kl.a(context, 5);
                this.f31609h.setPadding(iA3, iA3, iA3, iA3);
                this.f31609h.setText(str);
                this.f31609h.setTextColor(-1);
                this.f31609h.setTextSize(2, 18.0f);
                linearLayout.addView(this.f31609h, new ViewGroup.MarginLayoutParams(-1, -2));
            }
            if (!TextUtils.isEmpty(str2)) {
                TextView textView = new TextView(context);
                this.f31610i = textView;
                textView.setId(R.id.message);
                this.f31610i.setText(str2);
                this.f31610i.setTextColor(-1);
                this.f31610i.setTextSize(2, 16.0f);
                int iA4 = kl.a(context, 5);
                this.f31610i.setPadding(iA4, iA4, iA4, iA4);
                linearLayout.addView(this.f31610i, new ViewGroup.MarginLayoutParams(-1, -2));
            }
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(21);
            TextView textView2 = new TextView(context);
            int iA5 = kl.a(context, 5);
            int iA6 = kl.a(context, 10);
            textView2.setTextColor(-1);
            textView2.setBackgroundColor(-16776961);
            textView2.setPadding(iA6, iA5, iA6, iA5);
            textView2.setVisibility(8);
            this.f31608g = textView2;
            linearLayout2.addView(textView2, new ViewGroup.MarginLayoutParams(-2, -2));
            linearLayout.addView(linearLayout2, new ViewGroup.MarginLayoutParams(-1, -2));
            return linearLayout;
        }

        public final a a() {
            try {
                Object objA = hp.a(this.f31602a, "mTN");
                if (objA != null) {
                    Object objA2 = hp.a(objA, "mParams");
                    if (objA2 instanceof WindowManager.LayoutParams) {
                        ((WindowManager.LayoutParams) objA2).flags = 136;
                    }
                }
            } catch (Exception unused) {
            }
            return this;
        }

        public final a a(String str, View.OnClickListener onClickListener) {
            if (this.f31608g != null && !TextUtils.isEmpty(str) && onClickListener != null) {
                this.f31608g.setText(str);
                this.f31608g.setOnClickListener(onClickListener);
                this.f31608g.setVisibility(0);
            }
            return this;
        }

        private a a(String str) {
            TextView textView;
            this.f31606e = str;
            if (str != null && (textView = this.f31609h) != null) {
                textView.setText(str);
            }
            return this;
        }

        public final a a(String str, int i16) {
            TextView textView;
            this.f31607f = str;
            if (str != null && (textView = this.f31610i) != null) {
                textView.setText(str);
                this.f31610i.setGravity(i16);
            }
            return this;
        }

        private a a(int i16) {
            this.f31603b = i16;
            Toast toast = this.f31602a;
            if (toast != null) {
                toast.setGravity(i16, this.f31604c, this.f31605d);
            }
            return this;
        }

        private a a(int i16, int i17) {
            this.f31604c = i16;
            this.f31605d = i17;
            Toast toast = this.f31602a;
            if (toast != null) {
                toast.setGravity(this.f31603b, i16, i17);
            }
            return this;
        }
    }

    public static a a(Context context, String str, String str2, int i16) {
        if (context == null) {
            return null;
        }
        a aVar = new a(context);
        return aVar.a(context, aVar.a(context, str, str2), i16);
    }

    private static a b(Context context, String str) {
        return a(context, null, str, 0);
    }

    private static a a(Context context) {
        return a(context, null, " ", 0);
    }

    private static a a(Context context, String str) {
        return a(context, null, str, 0);
    }
}
