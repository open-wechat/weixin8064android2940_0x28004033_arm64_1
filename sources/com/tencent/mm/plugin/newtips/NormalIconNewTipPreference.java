package com.tencent.mm.plugin.newtips;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.newtips.model.a;
import com.tencent.mm.plugin.newtips.model.i;
import com.tencent.mm.plugin.newtips.model.q;
import com.tencent.mm.plugin.setting.ui.setting.SettingsUI;
import com.tencent.mm.plugin.setting.ui.setting.SettingsUI$$a;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.NormalIconPreference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.tools.tb;
import d30.l0;
import d30.m0;
import d30.z;
import i60.o;
import j60.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import jc3.f;
import jc3.g;
import jc3.h;
import je0.c;
import wq4.f96;
import yp3.o0;

/* loaded from: classes9.dex */
public class NormalIconNewTipPreference extends NormalIconPreference implements a {
    public final Context Q1;
    public View R1;
    public final String S1;
    public String T1;
    public WeakReference U1;
    public l0 V1;
    public g W1;
    public h X1;
    public final l0 Y1;
    public boolean Z1;

    public NormalIconNewTipPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.NormalIconPreference, com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        if (this.R1 == null) {
            this.R1 = viewG;
        }
        return viewG;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return this.S1;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        if (this.R1 == null) {
            this.R1 = new View(this.Q1);
        }
        return this.R1;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        if (z16) {
            i0(0);
        } else {
            i0(8);
            h0(8);
            d0(8);
            g0(8);
        }
        o0();
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        ((o) ((m) n0.c(m.class))).getClass();
        return i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        if (z16) {
            g0(0);
            String string = f96Var.f398894d + "";
            if (f96Var.f398894d > 99) {
                string = this.Q1.getString(R.string.f49068jo3);
            }
            int iB = tb.b(this.f186180d, f96Var.f398894d);
            this.U = string;
            this.V = iB;
        } else {
            i0(8);
            h0(8);
            d0(8);
            g0(8);
        }
        o0();
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, q qVar) {
        h hVar = this.X1;
        if (hVar != null) {
            SettingsUI$$a settingsUI$$a = (SettingsUI$$a) hVar;
            settingsUI$$a.getClass();
            int i16 = SettingsUI.C;
            m2.j("MicroMsg.SettingsUI", "plugin ShowNewTipsCallback = " + z16, null);
            NormalIconNewTipPreference normalIconNewTipPreference = settingsUI$$a.f151347a;
            if (z16) {
                normalIconNewTipPreference.P("");
                return;
            }
            String strC = o0.c();
            if (x8.K0(strC)) {
                return;
            }
            normalIconNewTipPreference.D = true;
            normalIconNewTipPreference.E = TextUtils.TruncateAt.END;
            normalIconNewTipPreference.P(strC);
        }
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        if (z16) {
            i0(8);
            h0(0);
            j0(f96Var.f398895e, -1, Color.parseColor("#8c8c8c"));
            k0(true);
            d0(8);
        } else {
            i0(8);
            h0(8);
            d0(8);
            g0(8);
        }
        o0();
        return true;
    }

    public void m0() {
        ((o) ((m) n0.c(m.class))).getClass();
        i.a(this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        Bitmap bitmapO0;
        if (z16) {
            i0(8);
            d0(0);
            a0(0);
            b0(0);
            k0(false);
            Context context = this.Q1;
            Resources resources = context.getResources();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(R.drawable.bhm));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/newtips/NormalIconNewTipPreference", "showRedPointIcon", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/newtips/NormalIconNewTipPreference", "showRedPointIcon", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            if (this.Z1) {
                Resources resources2 = context.getResources();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(R.drawable.bhp));
                arrayList2.add(resources2);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/newtips/NormalIconNewTipPreference", "showRedPointIcon", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
                ie0.a.e(obj2, bitmapDecodeResource, "com/tencent/mm/plugin/newtips/NormalIconNewTipPreference", "showRedPointIcon", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            }
            Y(bitmapDecodeResource);
            Bitmap bitmapFa = ((c30.i) ((z) n0.c(z.class))).fa(f96Var.f398896f);
            if (this.V1 != null) {
                if (bitmapFa != null) {
                    g gVar = this.W1;
                    if (gVar != null) {
                        gVar.a(null);
                    }
                    if (this instanceof CustomSizeIconNewTipPreference) {
                        p0(bitmapFa);
                    }
                    Y(bitmapFa);
                } else {
                    g gVar2 = this.W1;
                    if (gVar2 != null) {
                        gVar2.a(f96Var.f398896f);
                    }
                    ((c30.i) ((m0) n0.c(m0.class))).sa(f96Var.f398896f, this.V1);
                }
            } else if (bitmapFa != null) {
                this.T1 = null;
                if (this.Z1) {
                    bitmapO0 = x.o0(bitmapFa, false, bitmapFa.getWidth() / 2);
                } else if (this instanceof CustomSizeIconNewTipPreference) {
                    bitmapO0 = x.o0(bitmapFa, false, n0(bitmapFa));
                    p0(bitmapO0);
                } else {
                    bitmapO0 = x.o0(bitmapFa, false, bitmapFa.getWidth() * 0.1f);
                }
                Y(bitmapO0);
            } else {
                ((c30.i) ((m0) n0.c(m0.class))).sa(f96Var.f398896f, this.Y1);
                this.T1 = f96Var.f398896f;
            }
        } else {
            i0(8);
            h0(8);
            d0(8);
            g0(8);
        }
        o0();
        return true;
    }

    public final float n0(Bitmap bitmap) {
        return Math.max(this.Q1.getResources().getDimensionPixelOffset(R.dimen.f36461bk) * 1.0f, Math.min(bitmap.getHeight(), bitmap.getWidth()) * 0.1f);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        if (z16) {
            g0(0);
            this.U = this.Q1.getString(R.string.f46472wv);
            this.V = R.drawable.asx;
        } else {
            i0(8);
            h0(8);
            d0(8);
            g0(8);
        }
        o0();
        return true;
    }

    public void o0() {
        r rVar;
        WeakReference weakReference = this.U1;
        if (weakReference == null || (rVar = (r) weakReference.get()) == null) {
            return;
        }
        ((h0) rVar).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(q qVar, boolean z16) {
        ((o) ((m) n0.c(m.class))).getClass();
        i.b(this, qVar, z16);
    }

    public void p0(Bitmap bitmap) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        Bitmap bitmapO0;
        if (z16) {
            i0(8);
            d0(0);
            a0(0);
            b0(0);
            h0(0);
            k0(false);
            j0(f96Var.f398895e, -1, Color.parseColor("#8c8c8c"));
            Context context = this.Q1;
            Resources resources = context.getResources();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(R.drawable.bhm));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/newtips/NormalIconNewTipPreference", "showRedPointPointTitleIcon", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/newtips/NormalIconNewTipPreference", "showRedPointPointTitleIcon", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            if (this.Z1) {
                Resources resources2 = context.getResources();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(R.drawable.bhp));
                arrayList2.add(resources2);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/newtips/NormalIconNewTipPreference", "showRedPointPointTitleIcon", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
                ie0.a.e(obj2, bitmapDecodeResource, "com/tencent/mm/plugin/newtips/NormalIconNewTipPreference", "showRedPointPointTitleIcon", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            }
            Y(bitmapDecodeResource);
            Bitmap bitmapFa = ((c30.i) ((z) n0.c(z.class))).fa(f96Var.f398896f);
            if (this.V1 != null) {
                if (bitmapFa != null) {
                    g gVar = this.W1;
                    if (gVar != null) {
                        gVar.a(null);
                    }
                    if (this instanceof CustomSizeIconNewTipPreference) {
                        p0(bitmapFa);
                    }
                    Y(bitmapFa);
                } else {
                    ((c30.i) ((m0) n0.c(m0.class))).sa(f96Var.f398896f, this.V1);
                    g gVar2 = this.W1;
                    if (gVar2 != null) {
                        gVar2.a(f96Var.f398896f);
                    }
                }
            } else if (bitmapFa != null) {
                this.T1 = null;
                if (this.Z1) {
                    bitmapO0 = x.o0(bitmapFa, false, bitmapFa.getWidth() / 2);
                } else if (this instanceof CustomSizeIconNewTipPreference) {
                    bitmapO0 = x.o0(bitmapFa, false, n0(bitmapFa));
                    p0(bitmapO0);
                } else {
                    bitmapO0 = x.o0(bitmapFa, false, bitmapFa.getWidth() * 0.1f);
                }
                Y(bitmapO0);
            } else {
                ((c30.i) ((m0) n0.c(m0.class))).sa(f96Var.f398896f, this.Y1);
                this.T1 = f96Var.f398896f;
            }
        } else {
            i0(8);
            h0(8);
            d0(8);
            g0(8);
        }
        o0();
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }

    public void r0(r rVar) {
        this.U1 = new WeakReference(rVar);
    }

    public NormalIconNewTipPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NormalIconNewTipPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.T1 = null;
        this.U1 = null;
        this.Y1 = new f(this);
        this.Z1 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rc0.a.f344137a, i16, 0);
        String string = typedArrayObtainStyledAttributes.getString(0);
        this.S1 = string;
        this.Q1 = context;
        typedArrayObtainStyledAttributes.recycle();
        m2.j("MicroMsg.NewTips.NormalIconNewTipPreference", "NormalIconNewTipPreference() path:%s", string);
    }
}
