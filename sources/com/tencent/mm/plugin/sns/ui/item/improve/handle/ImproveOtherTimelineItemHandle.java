package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsOtherFeedClickEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.smiley.k0;
import com.tencent.mm.smiley.p0;
import dl.gw;
import gr1.f;
import ie0.a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.x;
import oh5.l;
import oz3.b0;
import pw3.x0;
import vc5.g;
import wq4.q64;
import wq4.r50;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H&J0\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0017J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0004J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\tH\u0014J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\tH\u0004J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\tH\u0014JH\u0010\u0019\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\r2\u0016\u0010\u0017\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\r2\u0016\u0010\u0018\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\rH\u0004\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle;", "", "Lcom/tencent/mm/protocal/protobuf/TimeLineObject;", "tlObj", "", "getDefaultTitle", "getDescStr", "", "getContentStyle", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "snsInfo", "Landroid/view/ViewGroup;", "layout", "Loh5/l;", "handle", "Lcom/tencent/mm/plugin/sns/ui/i2;", "getTagObject", "", "checkClickValid", "checkMediaValid", "Landroid/view/View;", "Loh5/f0;", "postClickEvent", "first", "second", "pickValidContent", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public abstract class ImproveOtherTimelineItemHandle {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/view/View;", "kotlin.jvm.PlatformType", "it", "Loh5/f0;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle$handle$2 */
    public static final class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ SnsInfo $snsInfo;
        private byte _hellAccFlag_;

        public AnonymousClass2(SnsInfo snsInfo) {
            snsInfo = snsInfo;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle$handle$2");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            a.b("com/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle$handle$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            ImproveOtherTimelineItemHandle improveOtherTimelineItemHandle = ImproveOtherTimelineItemHandle.this;
            o.d(view);
            improveOtherTimelineItemHandle.postClickEvent(view, snsInfo);
            a.h(this, "com/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle$handle$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle$handle$2");
        }
    }

    private final String getDefaultTitle(TimeLineObject tlObj) {
        SnsMethodCalculate.markStartTimeMs("getDefaultTitle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        String strConcat = tlObj.ContentObj.f408748f;
        if (strConcat != null && strConcat.length() > 40) {
            boolean z16 = p0.f182848d;
            String strSubstring = strConcat.substring(0, k0.f182819a.h(strConcat, 0, 40));
            o.f(strSubstring, "substring(...)");
            strConcat = strSubstring.concat("...");
        }
        SnsMethodCalculate.markEndTimeMs("getDefaultTitle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        return strConcat;
    }

    private final String getDescStr(TimeLineObject tlObj) {
        SnsMethodCalculate.markStartTimeMs("getDescStr", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        String strO = pp.r(tlObj) ? pp.o(tlObj.ContentObj.f408749g) : "";
        r50 r50Var = tlObj.ContentObj;
        int i16 = r50Var.f408747e;
        if (i16 == 9 || i16 == 14 || i16 == 12 || i16 == 13) {
            strO = r50Var.f408746d;
        }
        q64 q64Var = r50Var.f408753n;
        if (q64Var != null && q64Var.f408066q == 1) {
            strO = a3.f181960a.getString(R.string.gz4);
        }
        String str = strO != null ? strO : "";
        SnsMethodCalculate.markEndTimeMs("getDescStr", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        return str;
    }

    public boolean checkClickValid(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("checkClickValid", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        o.g(snsInfo, "snsInfo");
        SnsMethodCalculate.markEndTimeMs("checkClickValid", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        return true;
    }

    public final boolean checkMediaValid(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("checkMediaValid", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        o.g(snsInfo, "snsInfo");
        TimeLineObject timeLine = snsInfo.getTimeLine();
        o.f(timeLine, "getTimeLine(...)");
        boolean z16 = timeLine.ContentObj.f408750h.size() > 0;
        SnsMethodCalculate.markEndTimeMs("checkMediaValid", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        return z16;
    }

    public abstract int getContentStyle();

    public final i2 getTagObject(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getTagObject", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        o.g(snsInfo, "snsInfo");
        String localid = snsInfo.getLocalid();
        TimeLineObject timeLine = snsInfo.getTimeLine();
        o.f(timeLine, "getTimeLine(...)");
        i2 i2Var = new i2(timeLine, localid, snsInfo.getTypeFlag());
        SnsMethodCalculate.markEndTimeMs("getTagObject", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        return i2Var;
    }

    public l handle(SnsInfo snsInfo, TimeLineObject tlObj, ViewGroup layout) {
        SnsMethodCalculate.markStartTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        o.g(snsInfo, "snsInfo");
        o.g(tlObj, "tlObj");
        o.g(layout, "layout");
        layout.setTag(getTagObject(snsInfo));
        layout.setOnClickListener(null);
        if (checkClickValid(snsInfo)) {
            String strT0 = x0.t0(snsInfo.field_snsId);
            f fVar = (f) ((x) n0.c(x.class));
            fVar.fa(12076, "ClickFeedCount", 1);
            o.d(strT0);
            fVar.ga(12076, "ClickFeedId", strT0);
            layout.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle.handle.2
                final /* synthetic */ SnsInfo $snsInfo;
                private byte _hellAccFlag_;

                public AnonymousClass2(SnsInfo snsInfo2) {
                    snsInfo = snsInfo2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle$handle$2");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    a.b("com/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle$handle$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    ImproveOtherTimelineItemHandle improveOtherTimelineItemHandle = ImproveOtherTimelineItemHandle.this;
                    o.d(view);
                    improveOtherTimelineItemHandle.postClickEvent(view, snsInfo);
                    a.h(this, "com/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle$handle$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle$handle$2");
                }
            });
        }
        l lVar = new l(getDefaultTitle(tlObj), getDescStr(tlObj));
        SnsMethodCalculate.markEndTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        return lVar;
    }

    public final l pickValidContent(l first, l second) {
        SnsMethodCalculate.markStartTimeMs("pickValidContent", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        o.g(first, "first");
        o.g(second, "second");
        Object obj = first.f319907d;
        if (TextUtils.isEmpty((CharSequence) obj)) {
            obj = second.f319907d;
        }
        String str = (String) obj;
        Object obj2 = first.f319908e;
        if (TextUtils.isEmpty((CharSequence) obj2)) {
            obj2 = second.f319908e;
        }
        l lVar = new l(str, (String) obj2);
        SnsMethodCalculate.markEndTimeMs("pickValidContent", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        return lVar;
    }

    public void postClickEvent(View layout, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("postClickEvent", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
        o.g(layout, "layout");
        o.g(snsInfo, "snsInfo");
        g.c("MicroMsg.Improve.ImproveOtherTimelineItemHandle", "postClickEvent type:" + getContentStyle() + " snsid:" + snsInfo.getSnsId());
        b0 b0Var = b0.f323496a;
        String strT0 = x0.t0(snsInfo.field_snsId);
        o.f(strT0, "longToString(...)");
        b0Var.b(strT0);
        String strT02 = x0.t0(snsInfo.field_snsId);
        o.f(strT02, "longToString(...)");
        b0Var.c(strT02, 1);
        SnsOtherFeedClickEvent snsOtherFeedClickEvent = new SnsOtherFeedClickEvent();
        int contentStyle = getContentStyle();
        gw gwVar = snsOtherFeedClickEvent.f52166g;
        gwVar.f212965a = contentStyle;
        gwVar.f212966b = getTagObject(snsInfo);
        gwVar.f212967c = layout;
        snsOtherFeedClickEvent.e();
        SnsMethodCalculate.markEndTimeMs("postClickEvent", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle");
    }
}
