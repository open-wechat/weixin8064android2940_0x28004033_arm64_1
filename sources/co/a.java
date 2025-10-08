package co;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes14.dex */
public class a extends Toast {

    /* renamed from: h */
    public static AtomicBoolean f25517h;

    /* renamed from: i */
    public static final e f25518i = new a$$a();

    /* renamed from: a */
    public final Context f25519a;

    /* renamed from: b */
    public int f25520b;

    /* renamed from: c */
    public CharSequence f25521c;

    /* renamed from: d */
    public View f25522d;

    /* renamed from: e */
    public d f25523e;

    /* renamed from: f */
    public c f25524f;

    /* renamed from: g */
    public final Toast f25525g;

    public a(Context context, CharSequence charSequence, int i16) {
        super(context);
        Context applicationContext = context.getApplicationContext();
        this.f25519a = applicationContext;
        this.f25521c = charSequence;
        this.f25520b = i16;
        this.f25525g = Toast.makeText(applicationContext, charSequence, i16);
    }

    public static Toast makeText(Context context, int i16, int i17) {
        return makeText(context, context.getResources().getText(i16), i17);
    }

    @Override // android.widget.Toast
    public void cancel() {
        try {
            this.f25525g.cancel();
        } catch (Throwable th6) {
            th6.getMessage();
        }
    }

    @Override // android.widget.Toast
    public void setDuration(int i16) {
        this.f25520b = i16;
        this.f25525g.setDuration(i16);
        super.setDuration(i16);
    }

    @Override // android.widget.Toast
    public void setGravity(int i16, int i17, int i18) {
        if (this.f25523e == null) {
            this.f25523e = new d(null);
        }
        d dVar = this.f25523e;
        dVar.f25529a = i16;
        dVar.f25530b = i17;
        dVar.f25531c = i18;
        this.f25525g.setGravity(i16, i17, i18);
        super.setGravity(i16, i17, i18);
    }

    @Override // android.widget.Toast
    public void setMargin(float f16, float f17) {
        if (this.f25524f == null) {
            this.f25524f = new c(null);
        }
        c cVar = this.f25524f;
        cVar.f25528b = f16;
        cVar.f25527a = f17;
        this.f25525g.setMargin(f16, f17);
        super.setMargin(f16, f17);
    }

    @Override // android.widget.Toast
    public void setText(CharSequence charSequence) {
        this.f25521c = charSequence;
        this.f25525g.setText(charSequence);
        try {
            super.setText(charSequence);
        } catch (RuntimeException unused) {
            TextView textView = new TextView(this.f25519a);
            textView.setText(charSequence);
            super.setView(textView);
        }
    }

    @Override // android.widget.Toast
    public void setView(View view) {
        this.f25522d = view;
        this.f25525g.setView(view);
        super.setView(view);
    }

    @Override // android.widget.Toast
    public void show() {
        Runnable runnable = new Runnable() { // from class: co.a$$b
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.f25526d;
                aVar.getClass();
                try {
                    aVar.f25525g.show();
                } catch (Throwable th6) {
                    th6.getMessage();
                    try {
                        ((a$$a) a.f25518i).a(aVar.f25519a, aVar.f25521c, aVar.f25522d, aVar.f25523e, aVar.f25524f, aVar.f25520b);
                    } catch (Throwable th7) {
                        th7.getMessage();
                    }
                }
            }
        };
        if (Looper.myLooper() == null) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.widget.Toast makeText(android.content.Context r2, java.lang.CharSequence r3, int r4) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = co.a.f25517h
            if (r0 == 0) goto L9
            boolean r0 = r0.get()
            goto L4b
        L9:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L3f
            android.content.pm.ApplicationInfo r0 = r2.getApplicationInfo()
            int r0 = r0.targetSdkVersion
            if (r0 < r1) goto L3f
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r1 = "vivo"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.util.List r1 = java.util.Arrays.asList(r1)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L3f
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            co.a.f25517h = r0
            boolean r0 = r0.get()
            goto L4b
        L3f:
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 1
            r0.<init>(r1)
            co.a.f25517h = r0
            boolean r0 = r0.get()
        L4b:
            if (r0 == 0) goto L56
            android.content.Context r2 = r2.getApplicationContext()
            android.widget.Toast r2 = android.widget.Toast.makeText(r2, r3, r4)
            return r2
        L56:
            co.a r0 = new co.a
            r0.<init>(r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: co.a.makeText(android.content.Context, java.lang.CharSequence, int):android.widget.Toast");
    }

    @Override // android.widget.Toast
    public void setText(int i16) {
        setText(this.f25519a.getText(i16));
    }
}
