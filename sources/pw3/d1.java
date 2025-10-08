package pw3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;

/* loaded from: classes4.dex */
public abstract class d1 {

    /* renamed from: a */
    public static final c1 f331405a = new c1(null);

    public static final void a(SnsInfo snsInfo, CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        f331405a.g(snsInfo, charSequence);
        SnsMethodCalculate.markEndTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
    }

    public static final int b(TimeLineObject timeLineObject) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("getAddressLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        c1 c1Var = f331405a;
        SnsMethodCalculate.markStartTimeMs("getAddressLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (kx3.g.f294502d.y(timeLineObject)) {
            kx3.g.t();
            SnsMethodCalculate.markEndTimeMs("getAddressLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            i16 = R.color.af9;
        } else {
            c1Var.q();
            SnsMethodCalculate.markEndTimeMs("getAddressLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            i16 = R.color.Link_100;
        }
        SnsMethodCalculate.markEndTimeMs("getAddressLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        return i16;
    }

    public static final Drawable c(Context context, TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getCommentButtonIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        Drawable drawableK = f331405a.k(context, timeLineObject);
        SnsMethodCalculate.markEndTimeMs("getCommentButtonIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        return drawableK;
    }

    public static final int d(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getDeleteIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        int iM = f331405a.m(timeLineObject);
        SnsMethodCalculate.markEndTimeMs("getDeleteIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        return iM;
    }

    public static final int e(boolean z16) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("getGalleryUILikeIconResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        SnsMethodCalculate.markStartTimeMs("getGalleryUILikeIconResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("getGalleryUILikeIconResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            i16 = R.drawable.icon_soring_2024_firecracker_outlined;
        } else {
            SnsMethodCalculate.markEndTimeMs("getGalleryUILikeIconResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            i16 = R.raw.icons_outlined_like;
        }
        SnsMethodCalculate.markEndTimeMs("getGalleryUILikeIconResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        return i16;
    }

    public static final int f(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getGroupPermissionIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        int iO = f331405a.o(timeLineObject);
        SnsMethodCalculate.markEndTimeMs("getGroupPermissionIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        return iO;
    }

    public static final Drawable g(Context context, int i16, int i17, int i18, boolean z16) throws Resources.NotFoundException {
        Drawable drawable;
        SnsMethodCalculate.markStartTimeMs("getLikeIconTextLeftDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        c1 c1Var = f331405a;
        SnsMethodCalculate.markStartTimeMs("getLikeIconTextLeftDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        kotlin.jvm.internal.o.g(context, "context");
        int color = context.getResources().getColor(c1Var.l(z16));
        if (z16) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{kx3.g.s(color, i16, i17)});
            layerDrawable.setLayerInset(0, 0, 0, i18, 0);
            layerDrawable.setBounds(0, 0, i16 + i18, i17);
            SnsMethodCalculate.markEndTimeMs("getLikeIconTextLeftDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            drawable = layerDrawable;
        } else {
            Drawable drawableE = gk.e(context, R.drawable.at7, color);
            if (drawableE instanceof LayerDrawable) {
                ((LayerDrawable) drawableE).setLayerInset(0, 0, 0, i18, 0);
            }
            drawableE.setBounds(0, 0, i16 + i18, i17);
            SnsMethodCalculate.markEndTimeMs("getLikeIconTextLeftDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            drawable = drawableE;
        }
        SnsMethodCalculate.markEndTimeMs("getLikeIconTextLeftDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        return drawable;
    }

    public static final int h(TimeLineObject timeLineObject) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("getLinkSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        c1 c1Var = f331405a;
        SnsMethodCalculate.markStartTimeMs("getLinkSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        boolean zY = kx3.g.f294502d.y(timeLineObject);
        SnsMethodCalculate.markStartTimeMs("getLinkSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (zY) {
            kx3.g.t();
            i16 = R.color.af9;
        } else {
            c1Var.q();
            i16 = R.color.Link_100;
        }
        SnsMethodCalculate.markEndTimeMs("getLinkSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markEndTimeMs("getLinkSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markEndTimeMs("getLinkSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        return i16;
    }

    public static final Drawable i(SnsInfo snsInfo, int i16) {
        Drawable drawableI;
        SnsMethodCalculate.markStartTimeMs("getMsgContentBgDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        SnsMethodCalculate.markStartTimeMs("getMsgContentBgDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (snsInfo == null || !((i16 == 1 || i16 == 2) && x8.D0(snsInfo.getUserName(), l4.lb()) && kx3.g.x(snsInfo))) {
            drawableI = is4.a.i(a3.f181960a, R.drawable.q2);
            kotlin.jvm.internal.o.f(drawableI, "getDrawable(...)");
            SnsMethodCalculate.markEndTimeMs("getMsgContentBgDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        } else {
            drawableI = is4.a.i(a3.f181960a, R.drawable.c88);
            kotlin.jvm.internal.o.f(drawableI, "getDrawable(...)");
            SnsMethodCalculate.markEndTimeMs("getMsgContentBgDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("getMsgContentBgDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        return drawableI;
    }

    public static final int j(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getStarIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        int iS = f331405a.s(timeLineObject);
        SnsMethodCalculate.markEndTimeMs("getStarIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        return iS;
    }
}
