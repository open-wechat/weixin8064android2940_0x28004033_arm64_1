package com.tencent.mm.plugin.exdevice.model;

import android.app.Dialog;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.r6;
import dl.jt;
import dl.mt;
import gl.d4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class f3 {

    /* renamed from: a, reason: collision with root package name */
    public Context f93348a;

    /* renamed from: b, reason: collision with root package name */
    public int f93349b;

    /* renamed from: c, reason: collision with root package name */
    public View f93350c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f93351d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f93352e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f93353f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f93354g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f93355h;

    /* renamed from: i, reason: collision with root package name */
    public View f93356i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f93357j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f93358k;

    /* renamed from: l, reason: collision with root package name */
    public Dialog f93359l;

    public static boolean c(Context context, String str, String str2, String str3, String str4) throws IOException {
        ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).getClass();
        bu0.x2.Ka().getClass();
        com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.storage.d3.F2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getSpecialInternalBizUsernames sql %s", "select bizinfo.username from rcontact, bizinfo where bizinfo.specialType = 1 and rcontact.username = bizinfo.username and (rcontact.verifyFlag & 8) != 0  and (rcontact.type & 1) != 0 ");
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = rg0.j1.u().f345459f.a("select bizinfo.username from rcontact, bizinfo where bizinfo.specialType = 1 and rcontact.username = bizinfo.username and (rcontact.verifyFlag & 8) != 0  and (rcontact.type & 1) != 0 ", null, 2);
        int columnIndex = cursorA.getColumnIndex(d4.COL_USERNAME);
        while (cursorA.moveToNext()) {
            arrayList.add(cursorA.getString(columnIndex));
        }
        cursorA.close();
        String str5 = arrayList.size() > 0 ? (String) arrayList.get(0) : null;
        WXImageObject wXImageObject = new WXImageObject();
        wXImageObject.setImagePath(str2);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strC = nt0.x1.c(str5);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXImageObject;
        wXMediaMessage.title = strC;
        wXMediaMessage.description = str4;
        wXMediaMessage.setThumbImage(com.tencent.mm.sdk.platformtools.x.F(str2, null));
        SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
        jt jtVar = sendAppMsgEvent.f52091g;
        jtVar.f213309a = wXMediaMessage;
        jtVar.f213310b = "wx7fa037cc7dfabad5";
        jtVar.f213311c = context.getString(R.string.c5n);
        jtVar.f213312d = str;
        jtVar.f213313e = 2;
        if (x8.K0(str5)) {
            jtVar.f213316h = null;
        } else {
            jtVar.f213314f = str5;
            jtVar.f213315g = strC;
        }
        boolean zE = sendAppMsgEvent.e();
        if (!x8.K0(str3)) {
            SendMsgEvent sendMsgEvent = new SendMsgEvent();
            mt mtVar = sendMsgEvent.f52094g;
            mtVar.f213611a = str;
            mtVar.f213612b = str3;
            mtVar.f213613c = nt0.b2.A(str);
            mtVar.f213614d = 0;
            sendMsgEvent.e();
        }
        return zE;
    }

    public final String a(Bitmap bitmap) {
        int[] iArrC = bitmap != null ? oj.c(bitmap, 4, 4) : new int[]{-1, -16777216};
        d3 d3Var = new d3(this, iArrC);
        PaintDrawable paintDrawable = new PaintDrawable();
        paintDrawable.setShape(new RectShape());
        paintDrawable.setShaderFactory(d3Var);
        this.f93356i.setBackgroundDrawable(paintDrawable);
        this.f93351d.setTextColor(iArrC[1]);
        this.f93352e.setTextColor(iArrC[1]);
        this.f93353f.setTextColor(iArrC[1]);
        this.f93354g.setTextColor(iArrC[1]);
        this.f93355h.setTextColor(iArrC[1]);
        int i16 = this.f93349b;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/model/SportShareImageLogic", "createAndSaveBitmap", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/exdevice/model/SportShareImageLogic", "createAndSaveBitmap", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        this.f93350c.draw(new Canvas(bitmapCreateBitmap));
        r6 r6Var = new r6(new r6(this.f93348a.getCacheDir(), "sport_share_bitmap.jpg").o());
        if (r6Var.m()) {
            r6Var.l();
        }
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateBitmap, 100, Bitmap.CompressFormat.JPEG, r6Var.o(), true);
        } catch (IOException unused) {
        }
        return r6Var.o();
    }

    public void b(Context context, String str, String str2, String str3, e3 e3Var) {
        if (this.f93357j) {
            return;
        }
        this.f93357j = true;
        this.f93358k = false;
        if (this.f93359l == null && !x8.K0(str3)) {
            r3 r3VarP = tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.f47100c55), true, true, new a3(this));
            this.f93359l = r3VarP;
            r3VarP.show();
        }
        this.f93348a = context;
        this.f93349b = 1280;
        if (1280 > is4.a.B(context)) {
            this.f93349b = is4.a.B(context);
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a_k, (ViewGroup) null);
        this.f93350c = viewInflate;
        this.f93351d = (TextView) viewInflate.findViewById(R.id.djd);
        this.f93352e = (TextView) this.f93350c.findViewById(R.id.djb);
        this.f93353f = (TextView) this.f93350c.findViewById(R.id.djk);
        this.f93355h = (TextView) this.f93350c.findViewById(R.id.k3s);
        this.f93354g = (TextView) this.f93350c.findViewById(R.id.djj);
        this.f93356i = this.f93350c.findViewById(R.id.agq);
        this.f93351d.setText(str);
        this.f93353f.setText(str2);
        ImageView imageView = (ImageView) this.f93350c.findViewById(R.id.a9n);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(imageView, nt0.w1.s(), 0.5f);
        ImageView imageView2 = (ImageView) this.f93350c.findViewById(R.id.agd);
        this.f93350c.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f93350c.measure(View.MeasureSpec.makeMeasureSpec(this.f93349b, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f93349b, 1073741824));
        View view = this.f93350c;
        int i16 = this.f93349b;
        view.layout(0, 0, i16, i16);
        if (x8.K0(str3)) {
            imageView2.setImageResource(R.color.f35698jc);
            e3Var.a(a(null));
            this.f93357j = false;
        } else {
            if (l3.da().f93441t == null) {
                l3.da().f93441t = vu0.a.b();
            }
            l3.da().f93441t.m(str3, imageView2, new c3(this, e3Var));
        }
    }
}
