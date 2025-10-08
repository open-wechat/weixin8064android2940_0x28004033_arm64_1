package hk3;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.text.SpannableString;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gk.g0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;
import kotlin.jvm.internal.o;
import wq4.h16;
import wq4.pe0;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f262447a = new i();

    /* JADX WARN: Removed duplicated region for block: B:26:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.util.LinkedList r28, int r29, gk.g0 r30) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hk3.i.a(java.util.LinkedList, int, gk.g0):void");
    }

    public final void b(LinkedList textItemList, int i16, g0 artists) {
        int color;
        int color2;
        String str;
        Iterator it;
        ve0 ve0Var;
        gf0.f fVarK;
        boolean z16;
        String str2 = "#FFFFFF";
        String str3 = "restoreEditorItemWithSnapShot: ";
        o.g(textItemList, "textItemList");
        o.g(artists, "artists");
        Iterator it5 = textItemList.iterator();
        while (it5.hasNext()) {
            ve0 ve0Var2 = (ve0) it5.next();
            try {
                String str4 = ve0Var2.f412435g;
                if (str4 == null) {
                    str4 = str2;
                }
                color = Color.parseColor(str4);
            } catch (IllegalArgumentException e16) {
                m2.e("MicroMsg.StickerEditor.InitWorker", str3 + e16, null);
                color = 0;
            }
            try {
                String str5 = ve0Var2.f412436h;
                if (str5 == null) {
                    str5 = str2;
                }
                color2 = Color.parseColor(str5);
            } catch (IllegalArgumentException e17) {
                m2.e("MicroMsg.StickerEditor.InitWorker", str3 + e17, null);
                color2 = -1;
            }
            String str6 = ve0Var2.f412439n;
            if (str6 == null) {
                str6 = "";
            }
            h16 h16Var = ve0Var2.f412442q;
            boolean z17 = h16Var != null && h16Var.f400458e > 0 && h16Var.f400459f > 0 && h16Var.f400457d;
            pe0 pe0Var = ve0Var2.f412443r;
            boolean z18 = pe0Var != null ? pe0Var.f407306d : false;
            boolean z19 = pe0Var != null ? pe0Var.f407307e : false;
            String str7 = str2;
            if (h16Var == null || !z17) {
                str = str3;
                Context context = a3.f181960a;
                o.f(context, "getContext(...)");
                Matrix matrixH = artists.h();
                o.f(matrixH, "getMainMatrix(...)");
                String str8 = ((ul.g) artists.d()).T(false) + "";
                Rect rectC = artists.c();
                o.f(rectC, "getBoardRect(...)");
                Rect rect = artists.f247724d;
                o.f(rect, "getMaxInteractRect(...)");
                it = it5;
                ve0Var = ve0Var2;
                fVarK = artists.K(context, matrixH, str8, rectC, rect, new SpannableString(str6), color, 0, "");
                hf0.a aVar = (hf0.a) fVarK;
                aVar.B = z19;
                aVar.A = z18;
            } else {
                Context context2 = a3.f181960a;
                o.f(context2, "getContext(...)");
                Matrix matrixH2 = artists.h();
                o.f(matrixH2, "getMainMatrix(...)");
                StringBuilder sb6 = new StringBuilder();
                str = str3;
                sb6.append(((ul.g) artists.d()).T(false));
                sb6.append("");
                String id6 = sb6.toString();
                Rect rectC2 = artists.c();
                o.f(rectC2, "getBoardRect(...)");
                Rect rect2 = artists.f247724d;
                o.f(rect2, "getMaxInteractRect(...)");
                SpannableString spannableString = new SpannableString(str6);
                h16 h16Var2 = ve0Var2.f412442q;
                o.d(h16Var2);
                int i17 = h16Var2.f400458e;
                h16 h16Var3 = ve0Var2.f412442q;
                o.d(h16Var3);
                int i18 = h16Var3.f400459f;
                o.g(id6, "id");
                fVarK = new gf0.b(context2, matrixH2, id6, rectC2, rect2, spannableString, color, 0, "", z18, z19, new Size(i17, i18));
                it = it5;
                ve0Var = ve0Var2;
            }
            if (fVarK instanceof gf0.o) {
                int i19 = ve0Var.f412434f;
                if (i19 == 2) {
                    ((gf0.o) fVarK).f237963J = true;
                } else if (i19 == 3) {
                    ((gf0.o) fVarK).I = color2;
                }
                gf0.o oVar = (gf0.o) fVarK;
                oVar.setTextSize(17.0f);
                oVar.K = false;
                oVar.G.f389090d = Integer.MAX_VALUE;
            }
            float fWidth = ve0Var.f412432d * artists.f247723c.width();
            float fHeight = ve0Var.f412433e * artists.f247723c.height();
            Rect rect3 = artists.f247724d;
            fVarK.h(fWidth, fHeight, ve0Var.f412438m, ve0Var.f412437i, 0);
            fVarK.z((artists.f247724d.width() * 0.5f) + rect3.left, (rect3.height() * 0.5f) + artists.f247724d.top);
            if (i16 != 1) {
                z16 = false;
                fVarK.f237925r = false;
            } else {
                z16 = false;
            }
            Stack stackE = ((ul.g) artists.d()).e(z16);
            if (stackE != null) {
                stackE.add(fVarK);
            }
            m2.j("MicroMsg.StickerEditor.InitWorker", "restoreEditorItemWithSnapShot: textItem x=" + fWidth + ", y=" + fHeight + ", x yPercent:[" + ve0Var.f412432d + ", " + ve0Var.f412433e + "], scale=" + fVarK.f237922o + ", rotate=" + fVarK.f237922o, null);
            it5 = it;
            str2 = str7;
            str3 = str;
        }
    }
}
