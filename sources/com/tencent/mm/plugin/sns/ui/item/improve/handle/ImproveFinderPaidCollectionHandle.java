package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import ah0.v;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import b32.j;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import d05.u;
import dz0.a8;
import fk2.j0;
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
import pp2.i9;
import q90.b5;
import r90.t4;
import s65.a1;
import wq4.om2;
import wq4.r50;
import y45.i2;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J0\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveFinderPaidCollectionHandle;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle;", "", "getContentStyle", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "snsInfo", "Lcom/tencent/mm/protocal/protobuf/TimeLineObject;", "tlObj", "Landroid/view/ViewGroup;", "layout", "Loh5/l;", "", "handle", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveFinderPaidCollectionHandle extends ImproveOtherTimelineItemHandle {
    public static final ImproveFinderPaidCollectionHandle INSTANCE = new ImproveFinderPaidCollectionHandle();

    private ImproveFinderPaidCollectionHandle() {
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public int getContentStyle() {
        SnsMethodCalculate.markStartTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderPaidCollectionHandle");
        SnsMethodCalculate.markEndTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderPaidCollectionHandle");
        return 55;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public l handle(final SnsInfo snsInfo, final TimeLineObject tlObj, ViewGroup layout) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderPaidCollectionHandle");
        o.g(snsInfo, "snsInfo");
        o.g(tlObj, "tlObj");
        o.g(layout, "layout");
        l lVarHandle = super.handle(snsInfo, tlObj, layout);
        if (tlObj.ContentObj.E == null) {
            SnsMethodCalculate.markEndTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderPaidCollectionHandle");
            return lVarHandle;
        }
        TagImageView tagImageViewAccess$leftIv = ImproveOtherTimelineItemHandleKt.access$leftIv(layout);
        if (tagImageViewAccess$leftIv != null) {
            tagImageViewAccess$leftIv.setVisibility(0);
        }
        if (x8.K0(tlObj.ContentObj.E.getString(3))) {
            l4.Na().T(ImproveOtherTimelineItemHandleKt.access$leftIv(layout), -1, R.raw.app_attach_file_icon_webpage, hashCode());
        } else {
            TagImageView tagImageViewAccess$leftIv2 = ImproveOtherTimelineItemHandleKt.access$leftIv(layout);
            if (tagImageViewAccess$leftIv2 != null) {
                tagImageViewAccess$leftIv2.setScaleType(i2.CENTER_CROP);
                ((f5) n0.c(f5.class)).getClass();
                c cVarA = new m1((e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(tlObj.ContentObj.E.getString(3), f40.f119621e));
                cVarA.f247285d = new j(tagImageViewAccess$leftIv2);
                cVarA.f();
            }
        }
        String string = tlObj.ContentObj.E.getString(1);
        String string2 = layout.getContext().getString(R.string.o9u, Integer.valueOf(tlObj.ContentObj.E.getInteger(4)));
        o.f(string2, "getString(...)");
        a1.h(layout, new s65.n0() { // from class: com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderPaidCollectionHandle.handle.2
            @Override // s65.n0
            public void onViewExposed(View view, long j16, long j17, boolean z16) {
                om2 om2Var;
                om2 om2Var2;
                SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderPaidCollectionHandle$handle$2");
                o.g(view, "view");
                if (z16) {
                    ((a8) ((i9) n0.c(i9.class))).getClass();
                    j0 j0Var = j0.f230371d;
                    TimeLineObject timeLineObject = tlObj;
                    String str = timeLineObject.UserName;
                    if (str == null) {
                        str = "";
                    }
                    r50 r50Var = timeLineObject.ContentObj;
                    int integer = (r50Var == null || (om2Var2 = r50Var.E) == null) ? 0 : om2Var2.getInteger(13);
                    TimeLineObject timeLineObject2 = tlObj;
                    String str2 = timeLineObject2.UserName;
                    if (str2 == null) {
                        str2 = "";
                    }
                    r50 r50Var2 = timeLineObject2.ContentObj;
                    String strT = v.t((r50Var2 == null || (om2Var = r50Var2.E) == null) ? 0L : om2Var.getLong(0));
                    long j18 = tlObj.CreateTime;
                    t4 t4Var = (t4) n0.c(t4.class);
                    String localid = snsInfo.getLocalid();
                    String strGa = ((b5) t4Var).ga(localid != null ? localid : "");
                    o.f(strGa, "getSnsPublishId(...)");
                    j0Var.f(3, 7, str, null, "", integer, str2, strT, j18, strGa);
                }
                SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderPaidCollectionHandle$handle$2");
            }
        });
        l lVar = new l(string, string2);
        SnsMethodCalculate.markEndTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderPaidCollectionHandle");
        return lVar;
    }
}
