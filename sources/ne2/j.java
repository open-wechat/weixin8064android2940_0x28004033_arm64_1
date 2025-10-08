package ne2;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import oh5.f0;
import wq4.jo1;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f310763d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar) {
        super(1);
        this.f310763d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        jo1 jo1Var;
        String string2;
        jo1 jo1Var2;
        String string3;
        String string4;
        jo1 jo1Var3;
        jo1 jo1Var4;
        me2.a aVar = (me2.a) obj;
        p pVar = this.f310763d;
        ConstraintLayout constraintLayout = pVar.f310781u;
        if (constraintLayout == null) {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw null;
        }
        int childCount = constraintLayout.getChildCount();
        LinkedHashMap linkedHashMap = pVar.f310778r;
        LinkedHashMap linkedHashMap2 = pVar.f310779s;
        String str = "NULL_ITEM";
        if (childCount != 3 || linkedHashMap2.containsKey("NULL_ITEM")) {
            if (aVar == null || (jo1Var2 = aVar.f304441a) == null || (string = jo1Var2.getString(0)) == null) {
                string = "NULL_ITEM";
            }
            me2.a aVar2 = (me2.a) linkedHashMap.remove(string);
            if (aVar2 != null && (jo1Var = aVar2.f304441a) != null && (string2 = jo1Var.getString(0)) != null) {
                str = string2;
            }
            i iVar = (i) linkedHashMap2.remove(str);
            if (iVar != null) {
                ConstraintLayout constraintLayout2 = pVar.f310781u;
                if (constraintLayout2 == null) {
                    kotlin.jvm.internal.o.o("giftPanelLayout");
                    throw null;
                }
                View rootView = iVar.f310754e;
                kotlin.jvm.internal.o.f(rootView, "rootView");
                constraintLayout2.removeView(rootView);
            }
        } else {
            StringBuilder sb6 = new StringBuilder("add view size = MAX: ");
            ConstraintLayout constraintLayout3 = pVar.f310781u;
            if (constraintLayout3 == null) {
                kotlin.jvm.internal.o.o("giftPanelLayout");
                throw null;
            }
            sb6.append(constraintLayout3.getChildCount());
            m2.j("WishEditPanelWidget", sb6.toString(), null);
            if (aVar == null || (jo1Var4 = aVar.f304441a) == null || (string3 = jo1Var4.getString(0)) == null) {
                string3 = "NULL_ITEM";
            }
            linkedHashMap.remove(string3);
            if (aVar == null || (jo1Var3 = aVar.f304441a) == null || (string4 = jo1Var3.getString(0)) == null) {
                string4 = "NULL_ITEM";
            }
            i iVar2 = (i) linkedHashMap2.remove(string4);
            if (iVar2 != null) {
                linkedHashMap.put("NULL_ITEM", null);
                iVar2.a(null);
                linkedHashMap2.put("NULL_ITEM", iVar2);
            }
        }
        ConstraintLayout constraintLayout4 = pVar.f310781u;
        if (constraintLayout4 == null) {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw null;
        }
        constraintLayout4.removeAllViews();
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            ConstraintLayout constraintLayout5 = pVar.f310781u;
            if (constraintLayout5 == null) {
                kotlin.jvm.internal.o.o("giftPanelLayout");
                throw null;
            }
            View rootView2 = ((i) entry.getValue()).f310754e;
            kotlin.jvm.internal.o.f(rootView2, "rootView");
            constraintLayout5.addView(rootView2);
        }
        pVar.D();
        pVar.z();
        return f0.f319900a;
    }
}
