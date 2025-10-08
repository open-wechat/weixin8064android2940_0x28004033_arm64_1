package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import kotlin.Metadata;
import wq4.al2;
import wq4.jp1;
import wq4.mx3;
import wq4.q04;
import wq4.zg0;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0002R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/EasySimpleLivingCardView;", "Landroid/widget/RelativeLayout;", "Lij0/i;", "getImageLoadOption", "Lwq4/al2;", "d", "Lwq4/al2;", "getReportObj", "()Lwq4/al2;", "setReportObj", "(Lwq4/al2;)V", "reportObj", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class EasySimpleLivingCardView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public al2 reportObj;

    /* renamed from: e, reason: collision with root package name */
    public float f109379e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f109380f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasySimpleLivingCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109379e = 1.7776f;
        View viewFindViewById = View.inflate(context, R.layout.dmg, this).findViewById(R.id.k69);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109380f = (ViewGroup) viewFindViewById;
    }

    public static void e(EasySimpleLivingCardView easySimpleLivingCardView, FinderObject finderObject, int i16, float f16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderView");
        }
        if ((i18 & 8) != 0) {
            i17 = easySimpleLivingCardView.getWidth();
        }
        easySimpleLivingCardView.f109379e = f16;
        easySimpleLivingCardView.setOnClickListener(null);
        if (finderObject != null) {
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
            q04 q04Var = finderItemA.isLiveFeed() ? (q04) ph5.n0.V(finderItemA.getLiveMediaList()) : (q04) ph5.n0.V(finderItemA.getMediaList());
            ViewGroup viewGroup = easySimpleLivingCardView.f109380f;
            ImageView imageView = (ImageView) viewGroup.findViewById(R.id.e_e);
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            FinderContact contact = finderItemA.getFeedObject().getContact();
            String headUrl = contact != null ? contact.getHeadUrl() : null;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (headUrl == null) {
                headUrl = "";
            }
            oe2.w wVar = new oe2.w(headUrl, f40.X);
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
            TextView textView = (TextView) viewGroup.findViewById(R.id.fuv);
            textView.setText(finderItemA.getNickNameSpan());
            oj.o0(textView.getPaint(), 0.8f);
            FinderContact contact2 = finderItemA.getFeedObject().getContact();
            if (contact2 != null) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.g1 g1Var = b32.g1.f11555a;
                View viewFindViewById = viewGroup.findViewById(R.id.f40027a85);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                g1Var.b((ImageView) viewFindViewById, contact2.getAuthInfo(), 0);
            }
            try {
                easySimpleLivingCardView.a(q04Var, finderItemA, i17);
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.LivingConvert", "bindCover throw Throwable.", null);
            }
            FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) viewGroup.findViewById(R.id.f98);
            if (finderItemA.isLiveFeed()) {
                jp1 liveInfo = finderItemA.getLiveInfo();
                if (liveInfo != null && liveInfo.getInteger(2) == 1) {
                    finderLiveOnliveWidget.setVisibility(8);
                } else {
                    finderLiveOnliveWidget.setVisibility(0);
                }
            } else {
                finderLiveOnliveWidget.setVisibility(8);
            }
            easySimpleLivingCardView.c(finderItemA, i16);
            easySimpleLivingCardView.setOnClickListener(new a(easySimpleLivingCardView, finderItemA));
        }
    }

    private final ij0.i getImageLoadOption() {
        return oe2.p1.f319052a.h(oe2.o1.f319025d);
    }

    public final void a(q04 q04Var, FinderItem finderItem, int i16) {
        String string;
        ViewGroup viewGroup = this.f109380f;
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.f43475o70);
        View viewFindViewById = viewGroup.findViewById(R.id.icp);
        if (imageView == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.LivingConvert", "bindCover return for thumbIv is null.", null);
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = i16;
        float f16 = i16;
        layoutParams.height = (int) (this.f109379e * f16);
        imageView.setLayoutParams(layoutParams);
        viewFindViewById.getLayoutParams().width = layoutParams.width;
        viewFindViewById.getLayoutParams().height = layoutParams.height;
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = i16;
        }
        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.height = (int) (this.f109379e * f16);
        }
        viewGroup.requestLayout();
        String string2 = q04Var.getString(16);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (string2 == null) {
            string2 = "";
        }
        String string3 = q04Var.getString(20);
        if (string3 == null) {
            string3 = "";
        }
        String strConcat = string2.concat(string3);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strConcat)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(q04Var.getString(1));
            String string4 = q04Var.getString(19);
            sb6.append(string4 != null ? string4 : "");
            string = sb6.toString();
        } else {
            string = strConcat;
        }
        jp1 liveInfo = finderItem.getLiveInfo();
        if (liveInfo != null && liveInfo.getInteger(2) == 1) {
            new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).c(new oe2.z3(string, f40.f119621e), imageView, getImageLoadOption());
            return;
        }
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.qa.ye((dz0.qa) mVarC, imageView, string, 0, 4, null);
    }

    public void b(FinderItem item) {
        kotlin.jvm.internal.o.g(item, "item");
    }

    public void c(FinderItem item, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
    }

    public void d(FinderItem item, String contextId) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        Intent intent = new Intent();
        qb2.nc ncVar = qb2.nc.f334681a;
        xd2.n nVar = qb2.nc.D;
        if (nVar != null) {
            nVar.b(intent);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(item.getFeedObject());
        zg0 zg0Var = new zg0();
        zg0Var.set(0, contextId);
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        mx3Var.set(5, item.getFeedObject());
        zg0Var.set(6, mx3Var);
        zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((v52.f1) e0Var).ma(context, intent, arrayList, 0, zg0Var, null);
    }

    public final al2 getReportObj() {
        return this.reportObj;
    }

    public final void setReportObj(al2 al2Var) {
        this.reportObj = al2Var;
    }
}
