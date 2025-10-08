package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.na3;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/ColorfulChatroomQRCodeUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
@rg0.a2
@tw4.a(32)
@p55.d(0)
/* loaded from: classes9.dex */
public final class ColorfulChatroomQRCodeUI extends MMSecDataActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f150736u = 0;

    /* renamed from: o, reason: collision with root package name */
    public byte[] f150744o;

    /* renamed from: p, reason: collision with root package name */
    public Bitmap f150745p;

    /* renamed from: q, reason: collision with root package name */
    public ProgressDialog f150746q;

    /* renamed from: s, reason: collision with root package name */
    public int f150748s;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f150737e = oh5.h.a(new o0(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f150738f = oh5.h.a(new w(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f150739g = oh5.h.a(new x(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f150740h = oh5.h.a(new y(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f150741i = oh5.h.a(new f0(this));

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f150742m = oh5.h.a(new t0(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f150743n = oh5.h.a(new u0(this));

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f150747r = oh5.h.a(new p0(this));

    /* renamed from: t, reason: collision with root package name */
    public final rp3.y f150749t = new rp3.y(this, new l0(this));

    public static final void L6(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        colorfulChatroomQRCodeUI.getClass();
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(colorfulChatroomQRCodeUI, new c0(colorfulChatroomQRCodeUI), new d0(colorfulChatroomQRCodeUI));
    }

    public final Bitmap M6() {
        Rect rect = new Rect();
        Object value = ((oh5.n) this.f150738f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((ImageView) value).getHitRect(rect);
        Rect rect2 = new Rect();
        Object value2 = ((oh5.n) this.f150741i).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((TextView) value2).getHitRect(rect2);
        Rect rect3 = new Rect();
        O6().getHitRect(rect3);
        int iMax = Math.max(Math.min(rect2.left, rect3.left) - R6(), 0);
        int iMax2 = Math.max(rect.top - R6(), 0);
        int iMax3 = Math.max(rect2.right, rect3.right) + R6();
        oh5.g gVar = this.f150737e;
        Object value3 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        int iMin = Math.min(iMax3, ((View) value3).getWidth());
        int iR6 = rect2.bottom + R6();
        Object value4 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        Rect rect4 = new Rect(iMax, iMax2, iMin, Math.min(iR6, ((View) value4).getHeight()));
        Object value5 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        Bitmap bitmapW = com.tencent.mm.sdk.platformtools.x.W((View) value5);
        kotlin.jvm.internal.o.f(bitmapW, "getBitmapFromView(...)");
        int i16 = rect4.left;
        int i17 = rect4.top;
        int iWidth = rect4.width();
        int iHeight = rect4.height();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iHeight));
        arrayList.add(Integer.valueOf(iWidth));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(bitmapW);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/ColorfulChatroomQRCodeUI", "createQRBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/setting/ui/setting/ColorfulChatroomQRCodeUI", "createQRBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        bitmapW.recycle();
        return bitmapCreateBitmap;
    }

    public final MMNeat7extView N6() {
        Object value = ((oh5.n) this.f150739g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (MMNeat7extView) value;
    }

    public final ImageView O6() {
        Object value = ((oh5.n) this.f150740h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final String P6(String str, String str2, String str3, MMNeat7extView mMNeat7extView, boolean z16) {
        if (this.f150748s == 0) {
            this.f150748s = ((int) mMNeat7extView.getPaint().measureText("a")) * 2;
        }
        if (z16) {
            if (mMNeat7extView.getPaint().measureText(str + str3) < (getResources().getDimensionPixelSize(R.dimen.f36513cu) - this.f150748s) * 2) {
                return str + str3;
            }
        }
        String str4 = str + str2 + str3;
        return mMNeat7extView.getPaint().measureText(str4) >= ((float) ((getResources().getDimensionPixelSize(R.dimen.f36513cu) - this.f150748s) * 2)) ? P6(str.subSequence(0, str.length() - 1).toString(), str2, str3, mMNeat7extView, false) : str4;
    }

    public final void Q6(int i16) {
        com.tencent.mm.modelbase.n1 wVar;
        if (com.tencent.mm.storage.d3.h4(getUserName())) {
            o60.y yVar = (o60.y) bv4.n0.c(o60.y.class);
            String userName = getUserName();
            ((n60.i) yVar).getClass();
            wVar = new ox0.w(userName);
            rg0.j1.d().g(wVar);
        } else {
            w80.n2 n2Var = (w80.n2) bv4.n0.c(w80.n2.class);
            String userName2 = getUserName();
            ((v80.q2) n2Var).getClass();
            nv0.a aVar = new nv0.a(userName2, i61.f1.CTRL_INDEX, i16);
            rg0.j1.d().g(aVar);
            wVar = aVar;
        }
        this.f150746q = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f48557hq2), true, true, new e0(wVar, this));
    }

    public final int R6() {
        return ((Number) ((oh5.n) this.f150747r).getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S6(int r3, int r4, java.lang.String r5, com.tencent.mm.plugin.setting.ui.setting.q2 r6) {
        /*
            r2 = this;
            qo4.q1 r0 = hp3.g.a()
            androidx.appcompat.app.AppCompatActivity r1 = r2.getContext()
            com.tencent.mm.app.f7 r0 = (com.tencent.mm.app.f7) r0
            r0.getClass()
            r0 = 7
            boolean r5 = com.tencent.mm.ui.ic.a(r1, r3, r4, r5, r0)
            if (r5 == 0) goto L15
            return
        L15:
            r5 = 0
            if (r3 != 0) goto Lb3
            if (r4 == 0) goto L1c
            goto Lb3
        L1c:
            byte[] r3 = r6.b()
            r2.f150744o = r3
            byte[] r3 = r6.b()
            r4 = 1
            if (r3 == 0) goto L3f
            byte[] r3 = r6.b()
            if (r3 == 0) goto L33
            int r3 = r3.length
            if (r3 != 0) goto L33
            r5 = r4
        L33:
            if (r5 == 0) goto L36
            goto L3f
        L36:
            byte[] r3 = r2.f150744o
            android.graphics.Bitmap r3 = com.tencent.mm.sdk.platformtools.x.C(r3)
            r2.f150745p = r3
            goto L69
        L3f:
            java.lang.String r3 = r6.c()
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 != 0) goto L69
            java.lang.Class<w80.v2> r3 = w80.v2.class
            bv4.m r3 = bv4.n0.c(r3)
            w80.v2 r3 = (w80.v2) r3
            java.lang.String r5 = r6.c()
            boolean r0 = com.tencent.mm.ui.oj.C()
            if (r0 == 0) goto L5d
            r0 = r4
            goto L5e
        L5d:
            r0 = 2
        L5e:
            v80.y2 r3 = (v80.y2) r3
            r3.getClass()
            android.graphics.Bitmap r3 = gc5.s0.a(r5, r0, r4)
            r2.f150745p = r3
        L69:
            java.lang.String r3 = r2.getUserName()
            boolean r3 = com.tencent.mm.storage.d3.E4(r3)
            if (r3 != 0) goto L8a
            java.lang.Class<yt.u2> r3 = yt.u2.class
            bv4.m r3 = bv4.n0.c(r3)
            yt.u2 r3 = (yt.u2) r3
            java.lang.String r5 = r2.getUserName()
            xt.o r3 = (xt.o) r3
            r3.getClass()
            boolean r3 = bu0.z.i(r5)
            if (r3 == 0) goto La9
        L8a:
            r2.enableOptionMenu(r4)
            java.lang.String r3 = r6.a()
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r4 != 0) goto La9
            oh5.g r4 = r2.f150741i
            oh5.n r4 = (oh5.n) r4
            java.lang.Object r4 = r4.getValue()
            java.lang.String r5 = "getValue(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r4.setText(r3)
        La9:
            android.widget.ImageView r3 = r2.O6()
            android.graphics.Bitmap r4 = r2.f150745p
            r3.setImageBitmap(r4)
            return
        Lb3:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            r4 = 2131768564(0x7f1034f4, float:1.9168378E38)
            java.lang.String r3 = r2.getString(r4, r3)
            android.widget.Toast r3 = co.a.makeText(r2, r3, r5)
            r3.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.ColorfulChatroomQRCodeUI.S6(int, int, java.lang.String, com.tencent.mm.plugin.setting.ui.setting.q2):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44765zo;
    }

    public final String getUserName() {
        return (String) ((oh5.n) this.f150743n).getValue();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Exception {
        qo4.l1.f(this);
        super.onCreate(bundle);
        yp3.d.a(yp3.d.f438354a, 1, 99, null, null, 12, null);
        if (com.tencent.mm.ui.oj.C()) {
            setActionbarColor(0);
        } else {
            setActionbarColor(-1);
        }
        hideActionbarLine();
        setMMTitle("");
        getWindow().getDecorView().setSystemUiVisibility(1792);
        s35.n.e(getWindow());
        getWindow().setFlags(201327616, 201327616);
        rg0.j1.d().a(x61.r0.CTRL_INDEX, this);
        rg0.j1.d().a(q51.o1.CTRL_INDEX, this);
        com.tencent.mm.ui.oj.p0(N6().getPaint());
        N6().l(0, is4.a.f(this, R.dimen.f36392r) * is4.a.m(this));
        Q6(1);
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        Object value = ((oh5.n) this.f150738f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((com.tencent.mm.feature.avatar.w) zVar).aa((ImageView) value, getUserName());
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(getUserName(), true);
        N6().setMaxLines(2);
        O6();
        N6().post(new g0(this));
        if (d3VarN != null) {
            String strS0 = d3VarN.S0();
            if (com.tencent.mm.sdk.platformtools.x8.K0(strS0)) {
                strS0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(getUserName()).field_displayname;
            }
            String string = getString(R.string.f46820b04, strS0);
            MMNeat7extView mMNeat7extViewN6 = N6();
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = N6().getTextSize();
            ((w90.e) xVar).getClass();
            mMNeat7extViewN6.b(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string, textSize));
        } else {
            N6().setVisibility(8);
        }
        addIconOptionMenu(0, R.raw.icons_outlined_more, new h0(this));
        setBackBtn(new i0(this));
        boolean zC = com.tencent.mm.ui.oj.C();
        oh5.g gVar = this.f150742m;
        if (zC) {
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((TextView) value2).setTextColor(getContext().getResources().getColorStateList(R.color.f36369ab3));
        } else {
            Object value3 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            ((TextView) value3).setTextColor(getContext().getResources().getColorStateList(R.color.f36140vr));
        }
        Object value4 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((TextView) value4).setOnClickListener(new j0(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        yp3.d.a(yp3.d.f438354a, 33, 99, null, null, 12, null);
        rg0.j1.d().s(x61.r0.CTRL_INDEX, this);
        rg0.j1.d().s(q51.o1.CTRL_INDEX, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ColorfulChatroomQRCodeUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        ProgressDialog progressDialog = this.f150746q;
        if (progressDialog != null) {
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            this.f150746q = null;
        }
        if (n1Var instanceof w80.a2) {
            if (str == null) {
                str = "";
            }
            S6(i16, i17, str, new n0((w80.a2) n1Var));
        } else if (n1Var instanceof o60.t) {
            if (str == null) {
                str = "";
            }
            com.tencent.mm.network.v0 reqResp = n1Var.getReqResp();
            kotlin.jvm.internal.o.e(reqResp, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
            com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) reqResp).f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetOpenIMChatRoomQRCodeResp");
            na3 na3Var = (na3) fVar;
            byte[] bArr = na3Var.f405533d.f181696a;
            kotlin.jvm.internal.o.f(bArr, "getBytes(...)");
            String footer_wording = na3Var.f405534e;
            kotlin.jvm.internal.o.f(footer_wording, "footer_wording");
            S6(i16, i17, str, new m0(bArr, footer_wording));
        }
    }
}
