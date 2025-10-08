package hn;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import bv4.n0;
import ct4.z;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import pe0.j;
import pe0.k;
import pe0.k0;

/* loaded from: classes7.dex */
public abstract class b {

    /* renamed from: a */
    public static final g f263381a = h.a(a.f263380d);

    public static final void a(iu0.a aVar, ImageView imageView, k kVar) {
        if (imageView == null || aVar == null || kVar == null) {
            return;
        }
        String strAa = ((wv.h) ((k0) n0.c(k0.class))).aa(kVar, aVar);
        z zVarYa = ((qy2.g) ((pe0.n0) n0.c(pe0.n0.class))).ya(strAa, kVar, imageView, aVar.f272437e);
        zVarYa.l("KeyCdnParams", aVar);
        zVarYa.l("KeyAppMsgSubType", 24);
        zVarYa.l("KeyFileMd5", aVar.f272438f);
        j.b((j) ((n) f263381a).getValue(), zVarYa, null, 2, null);
    }

    public static final void b(ViewGroup mask, int i16, int i17) {
        o.g(mask, "mask");
        int childCount = mask.getChildCount();
        boolean z16 = false;
        int i18 = 0;
        while (true) {
            if (i18 >= childCount) {
                z16 = true;
                break;
            }
            View childAt = mask.getChildAt(i18);
            if (childAt.getVisibility() == 0 || childAt.getVisibility() == 4) {
                break;
            } else {
                i18++;
            }
        }
        if (z16) {
            mask.setBackground(mask.getContext().getDrawable(i16));
        } else {
            mask.setBackground(mask.getContext().getDrawable(i17));
        }
    }
}
