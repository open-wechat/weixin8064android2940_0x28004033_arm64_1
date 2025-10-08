package tw4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes9.dex */
public class u7 extends Toast {

    /* renamed from: h */
    public static Boolean f367813h;

    /* renamed from: a */
    public int f367814a;

    /* renamed from: b */
    public int f367815b;

    /* renamed from: c */
    public long f367816c;

    /* renamed from: d */
    public final Context f367817d;

    /* renamed from: e */
    public final View f367818e;

    /* renamed from: f */
    public final TextView f367819f;

    /* renamed from: g */
    public final com.tencent.mm.sdk.platformtools.e4 f367820g;

    public u7(Context context) {
        super(context);
        this.f367820g = new com.tencent.mm.sdk.platformtools.e4(new p7(this), true);
        this.f367817d = context;
        this.f367814a = 1;
        this.f367816c = 2000L;
        this.f367815b = ((int) 28) + 1;
        View viewInflate = View.inflate(context, R.layout.d1e, null);
        this.f367818e = viewInflate;
        setView(viewInflate);
        setGravity(55, 0, com.tencent.mm.sdk.platformtools.j.d(context, 40.0f));
        setDuration(0);
        TextView textView = (TextView) viewInflate.findViewById(R.id.oe4);
        this.f367819f = textView;
        int i16 = this.f367814a;
        if (i16 == 1) {
            textView.setTextColor(-1);
        } else {
            if (i16 != 2) {
                return;
            }
            textView.setTextColor(context.getResources().getColor(R.color.a93));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(android.content.Context r3) {
        /*
            boolean r0 = r3 instanceof androidx.appcompat.app.AppCompatActivity
            r1 = 2131165357(0x7f0700ad, float:1.7944929E38)
            if (r0 == 0) goto L19
            r0 = r3
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            androidx.appcompat.app.b r2 = r0.getSupportActionBar()
            if (r2 == 0) goto L19
            androidx.appcompat.app.b r0 = r0.getSupportActionBar()
            int r0 = r0.l()
            goto L3b
        L19:
            android.content.res.Resources r0 = r3.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r2 = r0.widthPixels
            int r0 = r0.heightPixels
            if (r2 <= r0) goto L33
            android.content.res.Resources r0 = r3.getResources()
            r2 = 2131165356(0x7f0700ac, float:1.7944927E38)
            int r0 = r0.getDimensionPixelSize(r2)
            goto L3b
        L33:
            android.content.res.Resources r0 = r3.getResources()
            int r0 = r0.getDimensionPixelSize(r1)
        L3b:
            if (r0 != 0) goto L45
            android.content.res.Resources r3 = r3.getResources()
            int r0 = r3.getDimensionPixelSize(r1)
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tw4.u7.a(android.content.Context):int");
    }

    public static void b(Context context, CharSequence charSequence) {
        if ((context instanceof Activity) && d()) {
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = charSequence;
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            return;
        }
        Intent intent = new Intent("com.tencent.mm.Intent.ACTION_SHOW_TOAST");
        intent.putExtra("toast_text", charSequence);
        intent.putExtra("toast_icon", R.raw.icons_filled_info);
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent);
    }

    public static Toast c(Context context, String str) {
        Toast toastMakeText = Toast.makeText(context, "", 0);
        View viewInflate = View.inflate(context, R.layout.d0k, null);
        ((TextView) viewInflate.findViewById(R.id.oe3)).setText(str);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewInflate);
        toastMakeText.show();
        return toastMakeText;
    }

    public static boolean d() {
        if (f367813h == null) {
            try {
                int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
                if (com.tencent.mm.sdk.platformtools.x8.O(qy1.d.g().j("clicfg_open_wetoast", Integer.toString((((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) || com.tencent.mm.sdk.platformtools.y8.a(com.tencent.mm.sdk.platformtools.z.f182623h)) ? 1 : 0), false, true), 1) > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMToast", "open wetoast!!", null);
                    f367813h = Boolean.TRUE;
                } else {
                    f367813h = Boolean.FALSE;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMToast", e16, "wetoast Exception", new Object[0]);
                f367813h = Boolean.FALSE;
            }
        }
        return f367813h.booleanValue();
    }

    public static void e(Context context, CharSequence charSequence, int i16) {
        if ((context instanceof Activity) && d()) {
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = charSequence;
            b4Var.b(i16);
            b4Var.c();
            return;
        }
        Intent intent = new Intent("com.tencent.mm.Intent.ACTION_SHOW_TOAST");
        intent.putExtra("toast_text", charSequence);
        intent.putExtra("toast_icon", i16);
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent);
    }

    public static void f(Context context, String str, t7 t7Var) {
        Toast toastMakeText = Toast.makeText(context, "", 0);
        View viewInflate = View.inflate(context, R.layout.rq, null);
        ((WeImageView) viewInflate.findViewById(R.id.oe2)).setImageResource(R.raw.icons_filled_error);
        ((TextView) viewInflate.findViewById(R.id.oe3)).setText(str);
        t7Var.a(viewInflate);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewInflate);
        toastMakeText.show();
    }

    public static void g(Context context, String str) {
        if ((context instanceof Activity) && d()) {
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = str;
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            return;
        }
        Intent intent = new Intent("com.tencent.mm.Intent.ACTION_SHOW_TOAST");
        intent.putExtra("toast_text", str);
        intent.putExtra("toast_icon", R.raw.icons_filled_info);
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent);
    }

    public static void h(Context context, String str) {
        if (!(context instanceof Activity) || !d()) {
            Intent intent = new Intent("com.tencent.mm.Intent.ACTION_SHOW_TOAST");
            intent.putExtra("toast_text", str);
            intent.putExtra("toast_icon", R.raw.check_mark_regular);
            intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
            com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent);
            return;
        }
        Activity activity = (Activity) context;
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = str;
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
            return;
        }
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMToast", "showCenterSuccToastOld!! context:%s", context2);
        Toast toastMakeText = Toast.makeText(context2, "", 0);
        View viewInflate = View.inflate(context2, R.layout.dig, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.oe3);
        textView.setText(str);
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new n7(textView, context2));
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewInflate);
        toastMakeText.show();
    }

    public static void i(Context context, String str, int i16) {
        if ((context instanceof Activity) && d()) {
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = str;
            b4Var.b(i16);
            b4Var.c();
            return;
        }
        Intent intent = new Intent("com.tencent.mm.Intent.ACTION_SHOW_TOAST");
        intent.putExtra("toast_text", str);
        intent.putExtra("toast_icon", i16);
        intent.putExtra("toast_ignore", false);
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent);
    }

    public static void j(Context context, String str) {
        Toast toastMakeText = Toast.makeText(context, "", 0);
        View viewInflate = View.inflate(context, R.layout.bdg, null);
        ((TextView) viewInflate.findViewById(R.id.oe3)).setText(str);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewInflate);
        toastMakeText.show();
    }

    public static void k(Context context, View view) {
        String str;
        if (!(context instanceof Activity) || u3.j.a((Activity) context, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            if (!wn.a.f393991b) {
                return;
            }
            l(context);
            str = "Toast";
        } else {
            if (!wn.a.f393991b) {
                return;
            }
            String string = context.getString(R.string.hhs);
            String string2 = context.getString(R.string.ye);
            m7 m7Var = new m7(context);
            new com.tencent.mm.ui.widget.snackbar.i(context, view, 0);
            com.tencent.mm.ui.widget.snackbar.j.b(string, string2, context, m7Var, null);
            str = "SnackBar";
        }
        zn.a.a(CodecError.CONFIG_SURFACE_NULL, "SdcardCompat", new Throwable(), null, "showNoSdcard", str);
    }

    public static void l(Context context) {
        if (eo.m.c().equals("mounted_ro")) {
            s7.a(context, 3);
        } else {
            s7.a(context, 1);
        }
    }

    public static void m(Context context, String str) {
        if ((context instanceof Activity) && d()) {
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = str;
            b4Var.c();
            return;
        }
        Intent intent = new Intent("com.tencent.mm.Intent.ACTION_SHOW_TOAST");
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        intent.putExtra("toast_text", str);
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent);
    }

    public static Toast makeText(Context context, int i16, int i17) {
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        return co.a.makeText(context, i16, i17);
    }

    public static void n(Context context, String str) {
        Toast toastMakeText = Toast.makeText(context, "", 1);
        View viewInflate = View.inflate(context, R.layout.d0k, null);
        ((TextView) viewInflate.findViewById(R.id.oe3)).setText(str);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewInflate);
        toastMakeText.show();
    }

    public static d5 o(Activity activity, String str, long j16) {
        View viewInflate = View.inflate(activity, R.layout.d1e, null);
        ((TextView) viewInflate.findViewById(R.id.oe4)).setText(str);
        d5 d5Var = new d5(viewInflate);
        d5Var.setWidth(-1);
        d5Var.setHeight(-2);
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        d5Var.showAtLocation(activity.getWindow().getDecorView(), 48, 0, rect.top + a(activity));
        new q7(d5Var).sendEmptyMessageDelayed(0, j16);
        return d5Var;
    }

    public static d5 p(Activity activity, int i16, String str, long j16) {
        View viewInflate = View.inflate(activity, R.layout.bpw, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.i3u);
        textView.setText(str);
        textView.setOnClickListener(null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.i3t);
        if (i16 == 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(i16);
        }
        d5 d5Var = new d5(viewInflate);
        d5Var.setWidth(-1);
        d5Var.setHeight(-2);
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int iA = rect.top;
        int iA2 = a(activity);
        if (iA == 0) {
            Rect rect2 = oj.f196301a;
            iA = eo.j0.a(activity, 25);
        }
        com.tencent.mm.sdk.platformtools.x3.h(new r7(d5Var, activity, iA + iA2));
        com.tencent.mm.sdk.platformtools.x3.i(new i7(d5Var), j16);
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.i3s);
        imageButton.setVisibility(8);
        imageButton.setOnClickListener(new j7(d5Var));
        return d5Var;
    }

    @Override // android.widget.Toast
    public void setText(CharSequence charSequence) {
        this.f367819f.setText(charSequence);
    }

    @Override // android.widget.Toast
    public void setText(int i16) throws Resources.NotFoundException {
        this.f367819f.setText(c05.b.a(this.f367817d).getString(i16));
    }

    public static Toast makeText(Context context, CharSequence charSequence, int i16) {
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        return co.a.makeText(context, charSequence, i16);
    }
}
