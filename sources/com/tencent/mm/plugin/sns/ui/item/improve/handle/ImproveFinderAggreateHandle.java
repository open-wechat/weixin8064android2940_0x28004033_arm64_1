package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import b32.j;
import com.tencent.mm.R;
import com.tencent.mm.modelstat.n0;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w6;
import d05.u;
import gj0.c;
import ij0.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.l;
import oh5.n;
import pp2.f5;
import wq4.po0;
import wq4.q84;
import wq4.r50;
import wq4.s84;
import wq4.wm2;
import y45.i2;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J0\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveFinderAggreateHandle;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle;", "", "getContentStyle", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "snsInfo", "Lcom/tencent/mm/protocal/protobuf/TimeLineObject;", "tlObj", "Landroid/view/ViewGroup;", "layout", "Loh5/l;", "", "handle", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveFinderAggreateHandle extends ImproveOtherTimelineItemHandle {
    public static final ImproveFinderAggreateHandle INSTANCE = new ImproveFinderAggreateHandle();

    private ImproveFinderAggreateHandle() {
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public int getContentStyle() {
        SnsMethodCalculate.markStartTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderAggreateHandle");
        SnsMethodCalculate.markEndTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderAggreateHandle");
        return 39;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public l handle(SnsInfo snsInfo, TimeLineObject tlObj, ViewGroup layout) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderAggreateHandle");
        o.g(snsInfo, "snsInfo");
        o.g(tlObj, "tlObj");
        o.g(layout, "layout");
        l lVarHandle = super.handle(snsInfo, tlObj, layout);
        Context context = layout.getContext();
        r50 r50Var = tlObj.ContentObj;
        int i16 = r50Var.f408760u;
        if (i16 == 3) {
            if (r50Var.f408761v != null) {
                String string = context.getString(R.string.f46411v3);
                if (tlObj.ContentObj.f408761v.getInteger(1) == 7 && ((po0) tlObj.ContentObj.f408761v.getCustom(6)) != null) {
                    string = n0.c((po0) tlObj.ContentObj.f408761v.getCustom(6));
                }
                TagImageView tagImageViewAccess$leftIv = ImproveOtherTimelineItemHandleKt.access$leftIv(layout);
                if (tagImageViewAccess$leftIv != null) {
                    tagImageViewAccess$leftIv.setVisibility(0);
                }
                if (x8.K0(tlObj.ContentObj.f408761v.getString(2))) {
                    l4.Na().T(ImproveOtherTimelineItemHandleKt.access$leftIv(layout), -1, R.raw.icon_filled_activity, layout.getContext().hashCode());
                } else {
                    q84 q84Var = new q84();
                    q84Var.f408102g = tlObj.ContentObj.f408761v.getString(2);
                    q84Var.f408104i = tlObj.ContentObj.f408761v.getString(2);
                    q84Var.f408100e = 2;
                    q84Var.f408106m = 1;
                    s84 s84Var = new s84();
                    q84Var.f408109p = s84Var;
                    q84Var.f408103h = 1;
                    s84Var.f409681d = 0.0f;
                    s84Var.f409682e = 0.0f;
                    q84Var.f408099d = snsInfo.getSnsId();
                    TagImageView tagImageViewAccess$leftIv2 = ImproveOtherTimelineItemHandleKt.access$leftIv(layout);
                    if (tagImageViewAccess$leftIv2 != null) {
                        tagImageViewAccess$leftIv2.setScaleType(i2.CENTER_CROP);
                    }
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    String string2 = tlObj.ContentObj.f408761v.getString(2);
                    TagImageView tagImageViewAccess$leftIv3 = ImproveOtherTimelineItemHandleKt.access$leftIv(layout);
                    o.d(tagImageViewAccess$leftIv3);
                    c cVarA = new m1((e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(string2, f40.f119621e));
                    cVarA.f247285d = new j(tagImageViewAccess$leftIv3);
                    cVarA.f();
                }
                l lVar = new l(string, tlObj.ContentObj.f408761v.getString(3));
                SnsMethodCalculate.markEndTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderAggreateHandle");
                return lVar;
            }
        } else if (i16 == 100000000 && r50Var.f408755p != null) {
            String string3 = context.getString(R.string.f46411v3);
            wm2 wm2Var = tlObj.ContentObj.f408755p;
            if (wm2Var != null) {
                string3 = wm2Var.getInteger(1) == 1 ? a3.f181960a.getString(R.string.jeq, tlObj.ContentObj.f408755p.getString(0)) : (tlObj.ContentObj.f408755p.getInteger(1) != 7 || ((po0) tlObj.ContentObj.f408755p.getCustom(6)) == null) ? tlObj.ContentObj.f408755p.getString(0) : n0.c((po0) tlObj.ContentObj.f408761v.getCustom(6));
            }
            TagImageView tagImageViewAccess$leftIv4 = ImproveOtherTimelineItemHandleKt.access$leftIv(layout);
            if (tagImageViewAccess$leftIv4 != null) {
                tagImageViewAccess$leftIv4.setVisibility(0);
            }
            if (!x8.K0(tlObj.ContentObj.f408755p.getString(2))) {
                q84 q84Var2 = new q84();
                q84Var2.f408102g = tlObj.ContentObj.f408755p.getString(2);
                q84Var2.f408104i = tlObj.ContentObj.f408755p.getString(2);
                q84Var2.f408100e = 2;
                q84Var2.f408106m = 1;
                s84 s84Var2 = new s84();
                q84Var2.f408109p = s84Var2;
                q84Var2.f408103h = 1;
                s84Var2.f409681d = 0.0f;
                s84Var2.f409682e = 0.0f;
                q84Var2.f408099d = snsInfo.getSnsId();
                i1 i1VarNa = l4.Na();
                String snsId = snsInfo.getSnsId();
                TagImageView tagImageViewAccess$leftIv5 = ImproveOtherTimelineItemHandleKt.access$leftIv(layout);
                int iHashCode = layout.getContext().hashCode();
                w6 w6VarD = w6.d();
                w6VarD.f183871b = tlObj.CreateTime;
                i1VarNa.b0(snsId, q84Var2, tagImageViewAccess$leftIv5, iHashCode, w6VarD);
            }
            l lVar2 = new l(string3, tlObj.ContentObj.f408755p.getString(3));
            SnsMethodCalculate.markEndTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderAggreateHandle");
            return lVar2;
        }
        SnsMethodCalculate.markEndTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderAggreateHandle");
        return lVarHandle;
    }
}
