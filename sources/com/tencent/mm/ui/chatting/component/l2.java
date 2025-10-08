package com.tencent.mm.ui.chatting.component;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.HashMap;

@ym.c(exportInterface = hx4.f.class)
/* loaded from: classes7.dex */
public class l2 extends a implements hx4.f {

    /* renamed from: n */
    public static final HashMap f187695n = new HashMap();

    /* renamed from: e */
    public Bitmap f187696e;

    /* renamed from: f */
    public ImageView f187697f;

    /* renamed from: g */
    public ImageView f187698g;

    /* renamed from: h */
    public boolean f187699h = true;

    /* renamed from: i */
    public final ht4.o0 f187700i = new k2(this);

    /* renamed from: m */
    public com.tencent.mm.pluginsdk.ui.i0 f187701m = null;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        mv0.b bVarAa = mv0.r0.aa();
        ht4.o0 o0Var = this.f187700i;
        bVarAa.add(o0Var);
        mv0.r0.fa().add(o0Var);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBackgroundComponent", "[onChattingExitAnimEnd]", null);
        if (rg0.j1.a()) {
            mv0.b bVarAa = mv0.r0.aa();
            ht4.o0 o0Var = this.f187700i;
            bVarAa.remove(o0Var);
            mv0.r0.fa().remove(o0Var);
        }
        i0();
    }

    @Override // ym.d
    public void O(Configuration configuration) {
        int i16 = configuration.orientation;
        if (i16 == 1 && !this.f187699h) {
            k0();
        } else if (i16 == 2 && this.f187699h) {
            k0();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
    }

    public final void i0() {
        Bitmap bitmap = this.f187696e;
        if (bitmap != null && !bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBackgroundComponent", "recycle bitmap:%s", this.f187696e.toString());
            this.f187696e.recycle();
        }
        ImageView imageView = this.f187697f;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        ImageView imageView2 = this.f187698g;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    public boolean j0() {
        mv0.a aVarE0 = mv0.r0.aa().e0(this.f186947d.v());
        return (aVarE0 == null || aVarE0.f307163b == -2) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k0() {
        /*
            Method dump skipped, instructions count: 802
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.l2.k0():void");
    }

    public final void l0(int i16) {
        i0();
        ImageView imageView = this.f187697f;
        if (imageView != null) {
            imageView.setImageDrawable(new ColorDrawable(i16));
            return;
        }
        View viewC = this.f186947d.c(R.id.bkb);
        if (viewC != null) {
            viewC.setBackgroundColor(i16);
        }
    }

    public final boolean m0(Context context, String str) {
        HashMap map = f187695n;
        if (map.containsKey(str)) {
            this.f187701m = (com.tencent.mm.pluginsdk.ui.i0) map.get(str);
            return true;
        }
        try {
            String strD = com.tencent.mm.sdk.platformtools.x8.d(context.getAssets().open(str));
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
                com.tencent.mm.pluginsdk.ui.i0 i0Var = new com.tencent.mm.pluginsdk.ui.i0(strD, this.f186947d.g());
                this.f187701m = i0Var;
                map.put(str, i0Var);
            }
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.ChattingBackgroundComponent", e16, "", new Object[0]);
            return false;
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBackgroundComponent", "[onChattingEnterAnimStart]", null);
        k0();
    }
}
