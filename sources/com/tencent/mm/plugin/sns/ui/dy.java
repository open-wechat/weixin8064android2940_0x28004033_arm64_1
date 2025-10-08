package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class dy {

    /* renamed from: a, reason: collision with root package name */
    public final Context f158438a;

    /* renamed from: b, reason: collision with root package name */
    public final pp f158439b;

    /* renamed from: c, reason: collision with root package name */
    public final FrameLayout f158440c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f158441d;

    /* renamed from: e, reason: collision with root package name */
    public SnsCommentShowAbLayout f158442e = null;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f158443f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f158444g;

    public dy(Context context, pp ppVar, FrameLayout frameLayout, View view) {
        this.f158441d = false;
        this.f158438a = context;
        this.f158439b = ppVar;
        this.f158440c = frameLayout;
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_USE_NEW_GALLERY_FOOTER_INT_SYNC, 0);
        this.f158441d = (iR == 0 ? ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_enhance_like_gallery, 2) : iR) == 2;
    }

    public boolean a(View view) {
        SnsMethodCalculate.markStartTimeMs("addCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
        if (!(view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineCommentHelper", "showCommentBtn err2", null);
            SnsMethodCalculate.markEndTimeMs("addCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
            return false;
        }
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
        String str = baseViewHolder.f159366g;
        SnsCommentShowAbLayout snsCommentShowAbLayout = this.f158442e;
        if (snsCommentShowAbLayout != null) {
            if (snsCommentShowAbLayout.getTag() instanceof cy) {
                cy cyVar = (cy) this.f158442e.getTag();
                if (cyVar.f158335a.equals(str)) {
                    c(cyVar.f158336b);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineCommentHelper", "snsCommentFix closeCommentView.", null);
                    SnsMethodCalculate.markEndTimeMs("addCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
                    return true;
                }
            }
            d();
            this.f158442e = null;
        }
        Context context = this.f158438a;
        SnsCommentShowAbLayout snsCommentShowAbLayout2 = new SnsCommentShowAbLayout(context);
        this.f158442e = snsCommentShowAbLayout2;
        boolean z16 = com.tencent.mm.sdk.platformtools.l1.f182313a;
        snsCommentShowAbLayout2.setId(R.id.f39474md);
        new FrameLayout.LayoutParams(-1, -1);
        this.f158440c.addView(this.f158442e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineCommentHelper", "snsCommentFix addView(ablayout).", null);
        int iD = com.tencent.mm.sdk.platformtools.j.d(context, 76.0f);
        int iD2 = com.tencent.mm.sdk.platformtools.j.d(context, 12.0f);
        int iD3 = com.tencent.mm.sdk.platformtools.j.d(context, 16.0f);
        int iD4 = com.tencent.mm.sdk.platformtools.j.d(context, 40.0f);
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.cqy, (ViewGroup) null);
        int[] iArr = new int[2];
        int iB = is4.a.b(context, 1);
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        this.f158442e.getLocationInWindow(iArr2);
        iArr[1] = iArr[1] - iArr2[1];
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineCommentHelper", "addCommentView getLocationInWindow " + iArr[0] + "  " + iArr[1] + " height: " + iB + " height_hardcode:" + iD, null);
        AbsoluteLayout.LayoutParams layoutParams = new AbsoluteLayout.LayoutParams(-1, -2, iD2 - iD3, (iArr[1] - iB) - ((iD4 / 2) - (view.getMeasuredHeight() / 2)));
        this.f158442e.setTag(new cy(this, str, viewInflate));
        LinearLayout linearLayout = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        linearLayout.setHorizontalGravity(8388613);
        layoutParams.width = iArr[0];
        linearLayout.addView(viewInflate, layoutParams2);
        this.f158442e.addView(linearLayout, layoutParams);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineCommentHelper", "snsCommentFix addView(commentView, apar).", null);
        if (baseViewHolder.f159356b == 10) {
            viewInflate.findViewById(R.id.f39563oz).setBackgroundResource(R.drawable.f38623cj2);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/TimeLineCommentHelper", "addCommentView", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/sns/ui/TimeLineCommentHelper", "addCommentView", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineCommentHelper", "snsCommentFix comment gone.", null);
        new com.tencent.mm.sdk.platformtools.q3().post(new zx(this, view, viewInflate));
        SnsMethodCalculate.markEndTimeMs("addCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
        return true;
    }

    public void b(View view) {
        SnsMethodCalculate.markStartTimeMs("closeComment", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
        if (!(view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            SnsMethodCalculate.markEndTimeMs("closeComment", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
            return;
        }
        String str = ((BaseTimeLineItem.BaseViewHolder) view.getTag()).f159366g;
        SnsCommentShowAbLayout snsCommentShowAbLayout = this.f158442e;
        if (snsCommentShowAbLayout != null && (snsCommentShowAbLayout.getTag() instanceof cy)) {
            cy cyVar = (cy) this.f158442e.getTag();
            if (cyVar.f158335a.equals(str)) {
                c(cyVar.f158336b);
            }
        }
        SnsMethodCalculate.markEndTimeMs("closeComment", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
    }

    public final void c(View view) {
        SnsMethodCalculate.markStartTimeMs("closeCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
        view.clearAnimation();
        pp ppVar = this.f158439b;
        view.startAnimation(ppVar.f160258p);
        ppVar.f160258p.setAnimationListener(new ay(this, view));
        SnsMethodCalculate.markEndTimeMs("closeCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
    }

    public boolean d() {
        SnsMethodCalculate.markStartTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
        if (this.f158442e == null) {
            SnsMethodCalculate.markEndTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineCommentHelper", "snsCommentFix removeCommentView.", null);
        this.f158440c.removeView(this.f158442e);
        this.f158442e = null;
        SnsMethodCalculate.markEndTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
        return true;
    }
}
