package lt1;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import com.tencent.mm.R;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public final class j implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300349d;

    public j(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300349d = springLuckyEggActivity;
    }

    @Override // androidx.lifecycle.k0
    public final void onChanged(Object obj) {
        j jVar;
        boolean z16;
        mv0.d0 d0Var = (mv0.d0) obj;
        if (d0Var == null) {
            return;
        }
        String str = cu1.j.c() + "/egg/";
        if (d0Var.f307200y == 0) {
            jVar = this;
            z16 = true;
        } else {
            jVar = this;
            z16 = false;
        }
        SpringLuckyEggActivity springLuckyEggActivity = jVar.f300349d;
        springLuckyEggActivity.getWindow().getDecorView().setSystemUiVisibility(z16 ? 9984 : 1792);
        springLuckyEggActivity.setBackBtnColorFilter(z16 ? R.color.BW_0 : R.color.an);
        z zVar = springLuckyEggActivity.f92064g;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar.f300396i.setText(d0Var.f307188m);
        z zVar2 = springLuckyEggActivity.f92064g;
        if (zVar2 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar2.f300397j.setImageFilePath(str + '/' + d0Var.f307187i);
        z zVar3 = springLuckyEggActivity.f92064g;
        if (zVar3 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar3.f300391d.setText(d0Var.f307183e);
        z zVar4 = springLuckyEggActivity.f92064g;
        if (zVar4 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar4.f300392e.setText(d0Var.f307185g);
        int iM6 = SpringLuckyEggActivity.M6(springLuckyEggActivity, d0Var.f307184f, R.color.a6y);
        int iM62 = SpringLuckyEggActivity.M6(springLuckyEggActivity, d0Var.f307186h, R.color.a6w);
        z zVar5 = springLuckyEggActivity.f92064g;
        if (zVar5 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar5.f300391d.setTextColor(SpringLuckyEggActivity.K6(springLuckyEggActivity, iM6, 0.6f));
        z zVar6 = springLuckyEggActivity.f92064g;
        if (zVar6 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar6.f300390c.r(iM6, 0.6f);
        ColorStateList colorStateListK6 = SpringLuckyEggActivity.K6(springLuckyEggActivity, iM62, 0.3f);
        z zVar7 = springLuckyEggActivity.f92064g;
        if (zVar7 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar7.f300392e.setTextColor(colorStateListK6);
        z zVar8 = springLuckyEggActivity.f92064g;
        if (zVar8 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        springLuckyEggActivity.getClass();
        zVar8.f300393f.setBackgroundColor(Color.argb((int) (255 * 0.3f), Color.red(iM62), Color.green(iM62), Color.blue(iM62)));
        z zVar9 = springLuckyEggActivity.f92064g;
        if (zVar9 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar9.f300394g.setTextColor(colorStateListK6);
        if (d0Var.f307190o == null) {
            z zVar10 = springLuckyEggActivity.f92064g;
            if (zVar10 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            zVar10.f300395h.setImageBitmap(null);
        } else {
            kotlinx.coroutines.l.d(springLuckyEggActivity.f92062e, null, null, new n(springLuckyEggActivity, str, d0Var, null), 3, null);
        }
        String str2 = str + '/' + d0Var.f307195t;
        if (w6.k(str2)) {
            z zVar11 = springLuckyEggActivity.f92064g;
            if (zVar11 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            zVar11.f300389b.setImageFilePath(str2);
        } else {
            String str3 = dz.a.f217039g;
            if (w6.k(str3)) {
                z zVar12 = springLuckyEggActivity.f92064g;
                if (zVar12 == null) {
                    kotlin.jvm.internal.o.o("viewBinding");
                    throw null;
                }
                zVar12.f300389b.setImageFilePath(str3);
            } else {
                z zVar13 = springLuckyEggActivity.f92064g;
                if (zVar13 == null) {
                    kotlin.jvm.internal.o.o("viewBinding");
                    throw null;
                }
                zVar13.f300389b.setImageResource(R.drawable.c8e);
            }
        }
        z zVar14 = springLuckyEggActivity.f92064g;
        if (zVar14 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        int[][] iArr = {new int[]{-16842910}, StateSet.WILD_CARD};
        Object obj2 = u3.j.f369215a;
        zVar14.f300402o.setTextColor(new ColorStateList(iArr, new int[]{u3.f.a(springLuckyEggActivity, R.color.UN_BW_0_Alpha_0_3), SpringLuckyEggActivity.M6(springLuckyEggActivity, d0Var.f307197v, R.color.an)}));
        z zVar15 = springLuckyEggActivity.f92064g;
        if (zVar15 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        int iM63 = SpringLuckyEggActivity.M6(springLuckyEggActivity, d0Var.f307196u, R.color.Red_90);
        springLuckyEggActivity.getClass();
        int iA = u3.f.a(springLuckyEggActivity, R.color.UN_BW_0_Alpha_0_0_5);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, springLuckyEggActivity.O6(iA));
        stateListDrawable.addState(StateSet.WILD_CARD, springLuckyEggActivity.O6(iM63));
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        stateListDrawable2.addState(new int[]{android.R.attr.state_pressed}, springLuckyEggActivity.O6(u3.f.a(springLuckyEggActivity, R.color.UN_BW_0_Alpha_0_1)));
        stateListDrawable2.addState(StateSet.WILD_CARD, springLuckyEggActivity.O6(0));
        zVar15.f300402o.setBackground(new LayerDrawable(new StateListDrawable[]{stateListDrawable, stateListDrawable2}));
    }
}
