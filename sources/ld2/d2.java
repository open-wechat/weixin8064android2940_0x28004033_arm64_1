package ld2;

import android.graphics.Color;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.flow.g3;
import qb2.nc;
import wq4.ua4;
import wq4.xs1;
import zd2.r4;

/* loaded from: classes3.dex */
public abstract class d2 {
    public static final Integer a(int i16) {
        ua4 ua4Var;
        LinkedList linkedList;
        Object next;
        kotlinx.coroutines.flow.i2 i2Var;
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        xs1 xs1Var = (eVar == null || (i2Var = ((r4) eVar.a(r4.class)).f444052g) == null) ? null : (xs1) ((g3) i2Var).getValue();
        if (xs1Var == null || (linkedList = xs1Var.f414614n) == null) {
            ua4Var = null;
        } else {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ua4) next).f411443d == i16) {
                    break;
                }
            }
            ua4Var = (ua4) next;
        }
        if (ua4Var == null) {
            return null;
        }
        try {
            return Integer.valueOf(Color.parseColor(b(ua4Var.f411444e)));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("LiveMileStoneColorHelper", th6, "getColor for type " + i16 + " failed", new Object[0]);
            return null;
        }
    }

    public static final String b(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str.length() != 9) {
            return str;
        }
        char cCharAt = str.charAt(0);
        String strSubstring = str.substring(1, 3);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(3, 5);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        String strSubstring3 = str.substring(5, 7);
        kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
        String strSubstring4 = str.substring(7, 9);
        kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
        return cCharAt + strSubstring4 + strSubstring + strSubstring2 + strSubstring3;
    }

    public static final void c(WeImageView weImageView, int i16) {
        if (weImageView == null) {
            return;
        }
        Integer numA = a(i16);
        if (numA != null) {
            weImageView.setIconColor(numA.intValue());
        }
    }

    public static final boolean d(TextView textView, int i16, int i17) {
        if (textView == null) {
            return false;
        }
        Integer numA = a(i16);
        if (!(numA != null)) {
            return false;
        }
        float fB = is4.a.b(a3.f181960a, i17);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fB, fB, fB, fB, fB, fB, fB, fB}, null, null));
        shapeDrawable.getPaint().setColor(numA.intValue());
        textView.setBackground(shapeDrawable);
        return true;
    }

    public static final boolean e(TextView textView, int i16) {
        if (textView == null) {
            return false;
        }
        Integer numA = a(i16);
        if (!(numA != null)) {
            return false;
        }
        textView.setTextColor(numA.intValue());
        return true;
    }

    public static final boolean f(View view, int i16, int i17) {
        if (view == null) {
            return false;
        }
        Integer numA = a(i16);
        if (!(numA != null)) {
            return false;
        }
        float fB = is4.a.b(a3.f181960a, i17);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fB, fB, fB, fB, fB, fB, fB, fB}, null, null));
        shapeDrawable.getPaint().setColor(numA.intValue());
        view.setBackground(shapeDrawable);
        return true;
    }
}
