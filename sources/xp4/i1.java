package xp4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import com.tencent.mm.ui.y9;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import tw4.d5;
import vj.p6;
import vj.q6;

/* loaded from: classes7.dex */
public abstract class i1 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f425988a = {R.id.ocd, R.id.oce, R.id.ocf, R.id.ocg, R.id.och, R.id.oci, R.id.ocj, R.id.ock, R.id.ocl};

    public static String a(View view) {
        EditText editText = (EditText) view.findViewById(R.id.c_l);
        if (editText == null) {
            return null;
        }
        return editText.getText().toString();
    }

    public static int b(View view) {
        EditText editText = (EditText) view.findViewById(R.id.c_l);
        if (editText instanceof PasterEditText) {
            return ((PasterEditText) editText).getPasterLen();
        }
        return 0;
    }

    public static void c(View view, com.tencent.mm.ui.widget.dialog.g gVar, d5 d5Var) {
        ((Button) view.findViewById(R.id.c_6)).setOnClickListener(new r0(gVar, view, d5Var));
        Button button = (Button) view.findViewById(R.id.c_7);
        if (button != null) {
            button.setOnClickListener(new s0(gVar, d5Var));
        }
    }

    public static void d(Context context, com.tencent.mm.ui.widget.dialog.g0 g0Var, String str, String str2, com.tencent.mm.ui.widget.dialog.g gVar, com.tencent.mm.ui.widget.dialog.g gVar2) throws Resources.NotFoundException {
        if (x8.K0(str) || str.length() == 0) {
            str = context.getResources().getString(R.string.f46914bb3);
        }
        if (x8.K0(str2) || str2.length() == 0) {
            str2 = context.getResources().getString(R.string.f46319sg);
        }
        g0Var.x(str, true, new c1(g0Var, gVar));
        g0Var.u(str2, true, new d1(g0Var, gVar2));
    }

    public static void e(y9 y9Var, com.tencent.mm.ui.widget.dialog.f0 f0Var, com.tencent.mm.ui.widget.dialog.g gVar, View view, String str) {
        if (x8.K0(str) || str.length() == 0) {
            str = y9Var.x().getResources().getString(R.string.f46914bb3);
        }
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.f198338v = str;
        aVar.E = new n0(gVar, view);
        f0Var.e(R.string.f46319sg);
        f0Var.f198396b.F = new o0(gVar);
    }

    public static void f(View view, int i16, String str, boolean z16, int i17) {
        TextView textView = (TextView) view.findViewById(i16);
        nh5.a.g(null, textView != null);
        if (z16 && x8.K0(str)) {
            textView.setVisibility(i17);
        } else {
            textView.setText(str);
        }
    }

    public static void g(Context context, com.tencent.mm.ui.widget.dialog.f0 f0Var, Object obj) {
        if (obj != null) {
            List<String> listP1 = obj instanceof String ? x8.P1(((String) obj).split(",")) : obj instanceof List ? (List) obj : null;
            if (x8.L0(listP1)) {
                return;
            }
            if (listP1.size() != 1) {
                View viewInflate = View.inflate(context, R.layout.a09, null);
                int i16 = 0;
                for (String str : listP1) {
                    if (i16 <= 8 && viewInflate != null) {
                        ImageView imageView = (ImageView) viewInflate.findViewById(f425988a[i16]);
                        if (str != null) {
                            imageView.setVisibility(0);
                            x05.a.a(imageView, str);
                            i16++;
                        }
                    }
                }
                f0Var.f198396b.M = viewInflate;
                String string = context.getString(R.string.h0p);
                com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
                aVar.f198315a = string;
                aVar.S = 3;
                return;
            }
            String str2 = (String) listP1.get(0);
            is4.a.b(context, (int) (is4.a.q(context) * 20.0f));
            SpannableString spannableStringDa = ((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).da(context, context.getString(R.string.i27).toString());
            com.tencent.mm.ui.widget.dialog.a aVar2 = f0Var.f198396b;
            aVar2.f198315a = spannableStringDa;
            aVar2.S = 3;
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(str2);
            is4.a.b(context, (int) (is4.a.q(context) * 14.0f));
            boolean zE4 = com.tencent.mm.storage.d3.E4(str2);
            com.tencent.mm.ui.widget.dialog.a aVar3 = f0Var.f198396b;
            if (!zE4) {
                f0Var.c(str2, ((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).da(context, strC.toString()), Boolean.FALSE, null, new a1());
                aVar3.f198328l = new b1(str2, context);
                return;
            }
            ((nt0.t1) ((ao1.e) bv4.n0.c(ao1.e.class))).getClass();
            SpannableString spannableStringDa2 = ((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).da(context, (strC + context.getString(R.string.ifo, Integer.valueOf(nt0.s1.o(str2)))).toString());
            View viewInflate2 = ad.b(context).inflate(R.layout.a48, (ViewGroup) null);
            GridView gridView = (GridView) viewInflate2.findViewById(R.id.bgk);
            ArrayList arrayList = new ArrayList();
            ((nt0.t1) ((ao1.e) bv4.n0.c(ao1.e.class))).getClass();
            List listM = nt0.s1.m(str2);
            f0Var.c(str2, spannableStringDa2, Boolean.TRUE, new t0(viewInflate2, arrayList, str2, listM), new x0());
            aVar3.f198329m = new z0(f0Var, context, str2);
            gridView.setAdapter((ListAdapter) new m2(context, listM, arrayList));
            gridView.setSelector(new ColorDrawable(context.getResources().getColor(R.color.a9e)));
            if (listM != null) {
                if (((LinkedList) listM).size() > 16) {
                    gridView.setLayoutParams(new LinearLayout.LayoutParams(-1, is4.a.h(context, R.dimen.f36450ba)));
                    gridView.setPadding(is4.a.h(context, R.dimen.f36447b7), 0, is4.a.h(context, R.dimen.f36447b7), 0);
                } else {
                    gridView.setPadding(0, 0, 0, is4.a.h(context, R.dimen.f36444b4));
                }
            }
            aVar3.N = viewInflate2;
        }
    }

    public static void h(y9 y9Var, d5 d5Var) {
        try {
            if (y9Var.x().isFinishing()) {
                return;
            }
            d5Var.setInputMethodMode(1);
            d5Var.setSoftInputMode(16);
            d5Var.setFocusable(true);
            d5Var.setTouchable(true);
            d5Var.showAtLocation(y9Var.x().getWindow().getDecorView(), 17, 0, 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "show dialog fail: %s", e16.getMessage());
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMConfirmDialog", e16, "", new Object[0]);
        }
    }

    public static com.tencent.mm.ui.widget.dialog.g0 i(y9 y9Var, String str, View view, String str2, com.tencent.mm.ui.widget.dialog.h hVar) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "showDialogItem1 fail, title message both are empty", null);
            return null;
        }
        AppCompatActivity appCompatActivityX = y9Var.x();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.A = false;
        aVar.B = false;
        AppCompatActivity appCompatActivityX2 = y9Var.x();
        aVar.f198315a = str;
        aVar.O = appCompatActivityX2.getResources().getColor(R.color.a0c);
        aVar.P = 2;
        if (x8.K0(str2) || str2.length() == 0) {
            str2 = y9Var.x().getResources().getString(R.string.f46914bb3);
        }
        aVar.f198338v = str2;
        aVar.E = new p0(hVar);
        aVar.f198339w = c05.b.a(appCompatActivityX).getString(R.string.f46319sg);
        aVar.F = new q0(hVar);
        aVar.L = view;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(appCompatActivityX, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.y(y9Var.x().getResources().getColor(R.color.f35572fp));
        g0Var.show();
        return g0Var;
    }

    public static com.tencent.mm.ui.widget.dialog.g0 j(y9 y9Var, String str, String str2, String str3, String str4, boolean z16, String str5, com.tencent.mm.ui.widget.dialog.g gVar) {
        EditText editText;
        if ((str == null || str.length() == 0) && (str3 == null || str3.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "showDialogItem1 fail, title message both are empty", null);
            return null;
        }
        View viewInflate = View.inflate(y9Var.x(), R.layout.f44780a03, null);
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(y9Var.x());
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.A = false;
        aVar.B = false;
        AppCompatActivity appCompatActivityX = y9Var.x();
        aVar.f198315a = str;
        aVar.O = appCompatActivityX.getResources().getColor(R.color.a0c);
        aVar.P = 2;
        if (viewInflate != null && (editText = (EditText) viewInflate.findViewById(R.id.c_l)) != null) {
            editText.setVisibility(z16 ? 0 : 8);
        }
        e(y9Var, f0Var, gVar, viewInflate, str5);
        TextView textView = (TextView) viewInflate.findViewById(R.id.c_k);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity appCompatActivityX2 = y9Var.x();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(appCompatActivityX2, str3, textSize));
        if (str4 == null || str4.length() == 0) {
            View viewFindViewById = viewInflate.findViewById(R.id.c_f);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog", "showDialogItem1", "(Lcom/tencent/mm/ui/MMActivityController;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/tencent/mm/ui/widget/dialog/IConfirmDialog$IOnDialogClick;)Lcom/tencent/mm/ui/widget/dialog/MMAlertDialog;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog", "showDialogItem1", "(Lcom/tencent/mm/ui/MMActivityController;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/tencent/mm/ui/widget/dialog/IConfirmDialog$IOnDialogClick;)Lcom/tencent/mm/ui/widget/dialog/MMAlertDialog;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ((TextView) viewInflate.findViewById(R.id.c_f)).setText(str4);
        }
        int iD = com.tencent.mm.sdk.platformtools.j.d(y9Var.x(), 120.0f);
        CdnImageView cdnImageView = (CdnImageView) viewInflate.findViewById(R.id.c_m);
        if (cdnImageView != null) {
            cdnImageView.b(str2, iD, iD, -1);
        }
        aVar.L = viewInflate;
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
        g0VarA.show();
        return g0VarA;
    }

    public static com.tencent.mm.ui.widget.dialog.g0 k(y9 y9Var, String str, byte[] bArr, String str2, String str3, boolean z16, String str4, com.tencent.mm.ui.widget.dialog.g gVar) throws Resources.NotFoundException {
        String string = y9Var.x().getResources().getString(R.string.f46561za);
        if ((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "showDialogItem1 fail, title message both are empty", null);
            return null;
        }
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(y9Var.x());
        String string2 = y9Var.x().getIntent().getExtras().getString("Select_Conv_User", null);
        if (string2 != null) {
            g(y9Var.x(), f0Var, x8.P1(string2.split(",")));
        }
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.C = true;
        aVar.f198336t = string + str;
        aVar.A = false;
        aVar.B = false;
        if (z16) {
            aVar.f198322f = true;
        }
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
        d(y9Var.x(), g0VarA, str4, null, gVar, gVar);
        g0VarA.show();
        return g0VarA;
    }

    public static com.tencent.mm.ui.widget.dialog.g0 l(y9 y9Var, String str, String str2, boolean z16, String str3, com.tencent.mm.ui.widget.dialog.g gVar) throws Resources.NotFoundException {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "showDialogItem2 fail, message is empty", null);
            return null;
        }
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(y9Var.x());
        String string = y9Var.x().getIntent().getExtras().getString("Select_Conv_User", null);
        if (string != null) {
            g(y9Var.x(), f0Var, x8.P1(string.split(",")));
        }
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.C = true;
        aVar.f198336t = str;
        aVar.A = false;
        aVar.B = false;
        if (z16) {
            aVar.f198322f = true;
        }
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
        d(y9Var.x(), g0VarA, str3, null, gVar, gVar);
        g0VarA.show();
        return g0VarA;
    }

    public static com.tencent.mm.ui.widget.dialog.g0 m(y9 y9Var, String str, String str2, boolean z16, String str3, com.tencent.mm.ui.widget.dialog.g gVar) throws Resources.NotFoundException {
        if (str == null || !w6.k(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "showDialogItem3 fail, img does not exist", null);
            return null;
        }
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(y9Var.x());
        String string = y9Var.x().getIntent().getExtras().getString("Select_Conv_User", null);
        if (string != null) {
            g(y9Var.x(), f0Var, x8.P1(string.split(",")));
        }
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.C = true;
        aVar.A = false;
        aVar.B = false;
        if (z16) {
            aVar.f198322f = true;
        }
        if (!x8.K0(str)) {
            Bitmap bitmapD0 = com.tencent.mm.sdk.platformtools.x.d0(str);
            int iA = com.tencent.mm.sdk.platformtools.l.a(str);
            if (bitmapD0 != null) {
                if (iA != 0) {
                    bitmapD0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapD0, iA);
                }
                aVar.f198333q = bitmapD0;
                aVar.D = true;
                aVar.T = 3;
                aVar.H = new v0(bitmapD0);
                aVar.C = false;
            }
        }
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
        d(y9Var.x(), g0VarA, str3, null, gVar, gVar);
        g0VarA.show();
        return g0VarA;
    }

    public static com.tencent.mm.ui.widget.dialog.g0 n(y9 y9Var, byte[] bArr, String str, boolean z16, String str2, com.tencent.mm.ui.widget.dialog.g gVar) throws Resources.NotFoundException {
        if (bArr == null || bArr.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "showDialogItem3 fail, imgData is null", null);
            return null;
        }
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(y9Var.x());
        String string = y9Var.x().getIntent().getExtras().getString("Select_Conv_User", null);
        if (string != null) {
            g(y9Var.x(), f0Var, x8.P1(string.split(",")));
        }
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.C = true;
        aVar.A = false;
        aVar.B = false;
        if (z16) {
            aVar.f198322f = true;
        }
        if (bArr.length > 0) {
            int length = bArr.length;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(length));
            arrayList.add(0);
            arrayList.add(bArr);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog", "showDialogItem3", "(Lcom/tencent/mm/ui/MMActivityController;[BLjava/lang/String;ZLjava/lang/String;Lcom/tencent/mm/ui/widget/dialog/IConfirmDialog$IOnDialogClick;)Lcom/tencent/mm/ui/widget/dialog/MMAlertDialog;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
            ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog", "showDialogItem3", "(Lcom/tencent/mm/ui/MMActivityController;[BLjava/lang/String;ZLjava/lang/String;Lcom/tencent/mm/ui/widget/dialog/IConfirmDialog$IOnDialogClick;)Lcom/tencent/mm/ui/widget/dialog/MMAlertDialog;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Exif exif = new Exif();
            exif.parseFrom(bArr);
            int orientationInDegree = exif.getOrientationInDegree();
            if (bitmapDecodeByteArray != null) {
                if (orientationInDegree != 0) {
                    bitmapDecodeByteArray = com.tencent.mm.sdk.platformtools.x.s0(bitmapDecodeByteArray, orientationInDegree);
                }
                aVar.f198333q = bitmapDecodeByteArray;
                aVar.D = true;
                aVar.T = 3;
                aVar.H = new v0(bitmapDecodeByteArray);
                aVar.C = false;
            }
        }
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
        d(y9Var.x(), g0VarA, str2, null, gVar, gVar);
        g0VarA.show();
        return g0VarA;
    }

    public static com.tencent.mm.ui.widget.dialog.g0 o(y9 y9Var, int i16, String str, String str2, String str3, boolean z16, com.tencent.mm.ui.widget.dialog.g gVar) {
        return p(y9Var, i16, str, str2, str3, z16, "", gVar);
    }

    public static com.tencent.mm.ui.widget.dialog.g0 p(y9 y9Var, int i16, String str, String str2, String str3, boolean z16, String str4, com.tencent.mm.ui.widget.dialog.g gVar) throws Resources.NotFoundException {
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(y9Var.x());
        String string = y9Var.x().getIntent().getExtras().getString("Select_Conv_User", null);
        if (string != null) {
            g(y9Var.x(), f0Var, x8.P1(string.split(",")));
        }
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.C = true;
        aVar.f198336t = (i16 == R.raw.app_attach_file_icon_file ? y9Var.x().getResources().getString(R.string.f46404uv) : i16 == R.raw.app_attach_file_icon_music ? y9Var.x().getResources().getString(R.string.f46465wn) : i16 == R.raw.app_attach_file_icon_video ? y9Var.x().getResources().getString(R.string.f46568zi) : y9Var.x().getResources().getString(R.string.f45983ic)) + str;
        aVar.A = false;
        aVar.B = false;
        if (z16) {
            aVar.f198322f = true;
        }
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
        d(y9Var.x(), g0VarA, str4, null, gVar, gVar);
        g0VarA.show();
        return g0VarA;
    }

    public static com.tencent.mm.ui.widget.dialog.g0 q(y9 y9Var, byte[] bArr, String str, String str2, String str3, boolean z16, int i16, com.tencent.mm.ui.widget.dialog.g gVar) {
        return r(y9Var, bArr, str, str2, str3, z16, i16, "", gVar);
    }

    public static com.tencent.mm.ui.widget.dialog.g0 r(y9 y9Var, byte[] bArr, String str, String str2, String str3, boolean z16, int i16, String str4, com.tencent.mm.ui.widget.dialog.g gVar) throws Resources.NotFoundException {
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(y9Var.x());
        String string = y9Var.x().getIntent().getExtras().getString("Select_Conv_User", null);
        g(y9Var.x(), f0Var, string != null ? x8.P1(string.split(",")) : null);
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.C = true;
        StringBuffer stringBuffer = new StringBuffer(i16 != 1 ? i16 != 2 ? y9Var.x().getResources().getString(R.string.f45983ic) : y9Var.x().getResources().getString(R.string.f46465wn) : y9Var.x().getResources().getString(R.string.f46568zi));
        stringBuffer.append(str);
        aVar.f198336t = stringBuffer.toString();
        aVar.A = false;
        aVar.B = false;
        if (z16) {
            aVar.f198322f = true;
        }
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
        d(y9Var.x(), g0VarA, str4, null, gVar, gVar);
        g0VarA.show();
        return g0VarA;
    }

    public static d5 s(y9 y9Var, long j16, String str, String str2, String str3, String str4, com.tencent.mm.ui.widget.dialog.g gVar) {
        String str5;
        String str6;
        String str7;
        View viewInflate = ((LayoutInflater) y9Var.x().getSystemService("layout_inflater")).inflate(R.layout.a06, (ViewGroup) null);
        d5 d5Var = new d5(viewInflate, -1, -1);
        c(viewInflate, gVar, d5Var);
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "showDialogItem8 fail,title or  message is empty", null);
            return null;
        }
        f(viewInflate, R.id.c_o, str, false, 0);
        NoMeasuredTextView noMeasuredTextView = (NoMeasuredTextView) viewInflate.findViewById(R.id.c_k);
        noMeasuredTextView.setShouldEllipsize(true);
        noMeasuredTextView.i(0, y9Var.x().getResources().getDimension(R.dimen.f36385k) * is4.a.q(y9Var.x()));
        noMeasuredTextView.setTextColor(is4.a.e(y9Var.x(), R.color.a0c));
        ((nt0.w) ((p6) bv4.n0.c(p6.class))).getClass();
        cu0.h hVarG0 = bu0.x2.ya().G0(j16);
        if (hVarG0.G0()) {
            str5 = hVarG0.field_chatName;
            str6 = hVarG0.field_headImageUrl;
            str7 = hVarG0.field_brandUserName;
        } else {
            q6 q6Var = (q6) bv4.n0.c(q6.class);
            String str8 = hVarG0.field_bizChatServId;
            ((nt0.b0) q6Var).getClass();
            cu0.a0 a0VarX0 = bu0.x2.Ba().x0(str8);
            if (a0VarX0 == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMConfirmDialog", "showDialogItem8 userInfo is null", null);
                return null;
            }
            str5 = a0VarX0.field_userName;
            str6 = a0VarX0.field_headImageUrl;
            str7 = a0VarX0.field_brandUserName;
        }
        if (str5 == null) {
            str5 = str2;
        }
        if (x8.K0(str5)) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity appCompatActivityX = y9Var.x();
            float textSize = noMeasuredTextView.getTextSize();
            ((w90.e) xVar).getClass();
            noMeasuredTextView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(appCompatActivityX, str2, textSize));
        } else {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity appCompatActivityX2 = y9Var.x();
            float textSize2 = noMeasuredTextView.getTextSize();
            ((w90.e) xVar2).getClass();
            noMeasuredTextView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(appCompatActivityX2, str5, textSize2));
        }
        f(viewInflate, R.id.c_g, str3, true, 8);
        Button button = (Button) viewInflate.findViewById(R.id.c_6);
        if (!x8.K0(str4)) {
            button.setText(str4);
        }
        button.setOnClickListener(new f1(gVar, viewInflate, d5Var));
        wu0.f fVar = new wu0.f();
        fVar.f417286g = vj.b.a(str7);
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417294o = R.raw.default_avatar;
        wu0.g gVarA = fVar.a();
        if (!x8.K0(str6)) {
            vu0.a.b().h(str6, (ImageView) viewInflate.findViewById(R.id.c_m), gVarA);
        }
        h(y9Var, d5Var);
        return d5Var;
    }
}
