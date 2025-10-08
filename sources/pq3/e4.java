package pq3;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.SnsStarListUIC;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class e4 extends fy3.v {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ SnsStarListUIC f329927j;

    public e4(SnsStarListUIC snsStarListUIC) {
        this.f329927j = snsStarListUIC;
    }

    @Override // fy3.v
    public void a(int i16, String snsId, int i17) {
        SnsMethodCalculate.markStartTimeMs("onDetailsMaskClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        cy3.e eVar = cy3.e.f206849a;
        SnsInfo snsInfoG = eVar.g(com.tencent.mm.plugin.sns.storage.r2.n(snsId));
        if (snsInfoG == null) {
            SnsMethodCalculate.markEndTimeMs("onDetailsMaskClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListUIC", "click desc_count, localId = %d, position = %d, snsId = %s", Integer.valueOf(i16), Integer.valueOf(i17), snsId);
        SnsStarListUIC snsStarListUIC = this.f329927j;
        fy3.w wVarD3 = SnsStarListUIC.D3(snsStarListUIC);
        if (wVarD3 != null) {
            wVarD3.F(i16);
        }
        Intent intent = new Intent(snsStarListUIC.getActivity(), (Class<?>) SnsCommentDetailUI.class);
        intent.putExtra("INTENT_TALKER", SnsStarListUIC.E3(snsStarListUIC));
        intent.putExtra("INTENT_SNS_LOCAL_ID", eVar.j(snsInfoG));
        intent.putExtra("INTENT_FROMGALLERY", false);
        intent.putExtra("INTENT_NEED_RPT_FEED", true);
        intent.putExtra("INTENT_STAR_LIST", true);
        intent.putExtra("INTENT_ALBUM_COMMENT_SESSION_ID", SnsStarListUIC.B3(snsStarListUIC));
        AppCompatActivity activity = snsStarListUIC.getActivity();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/SnsStarListUIC$initData$1", "onDetailsMaskClick", "(ILjava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/sns/SnsStarListUIC$initData$1", "onDetailsMaskClick", "(ILjava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        gx3.y0.f256936a.a(snsInfoG);
        SnsMethodCalculate.markEndTimeMs("onDetailsMaskClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
    }

    @Override // fy3.v
    public void b(int i16, String snsId, int i17) {
        SnsMethodCalculate.markStartTimeMs("onFailLongClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        SnsMethodCalculate.markEndTimeMs("onFailLongClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
    }

    @Override // fy3.v
    public void c(int i16, String snsId, int i17) {
        SnsMethodCalculate.markStartTimeMs("onHBClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        cy3.e eVar = cy3.e.f206849a;
        SnsInfo snsInfoG = eVar.g(com.tencent.mm.plugin.sns.storage.r2.n(snsId));
        if (snsInfoG == null) {
            SnsMethodCalculate.markEndTimeMs("onHBClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
            return;
        }
        SnsStarListUIC snsStarListUIC = this.f329927j;
        fy3.w wVarD3 = SnsStarListUIC.D3(snsStarListUIC);
        if (wVarD3 != null) {
            wVarD3.F(i16);
        }
        Intent intent = new Intent();
        intent.setClass(snsStarListUIC.getActivity(), SnsCommentDetailUI.class);
        intent.putExtra("INTENT_TALKER", snsInfoG.getUserName());
        intent.putExtra("INTENT_NEED_RPT_FEED", true);
        intent.putExtra("INTENT_STAR_LIST", true);
        intent.putExtra("INTENT_SNS_LOCAL_ID", eVar.j(snsInfoG));
        intent.putExtra("INTENT_ALBUM_COMMENT_SESSION_ID", SnsStarListUIC.B3(snsStarListUIC));
        AppCompatActivity activity = snsStarListUIC.getActivity();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/SnsStarListUIC$initData$1", "onHBClick", "(ILjava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/sns/SnsStarListUIC$initData$1", "onHBClick", "(ILjava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        gx3.y0.f256936a.a(snsInfoG);
        SnsMethodCalculate.markEndTimeMs("onHBClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
    }

    @Override // fy3.v
    public void d(int i16, String snsId, int i17) {
        SnsMethodCalculate.markStartTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        SnsMethodCalculate.markStartTimeMs("access$isSelf$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        SnsStarListUIC snsStarListUIC = this.f329927j;
        boolean z16 = snsStarListUIC.f152794i;
        SnsMethodCalculate.markEndTimeMs("access$isSelf$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListUIC", "showImg snsinfo snslocalId:%d, pos:%d\uff0cmIsSelf:%b, ", numValueOf, numValueOf2, Boolean.valueOf(z16));
        SnsInfo snsInfoG = cy3.e.f206849a.g(com.tencent.mm.plugin.sns.storage.r2.n(snsId));
        if (snsInfoG == null) {
            SnsMethodCalculate.markEndTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
            return;
        }
        fy3.w wVarD3 = SnsStarListUIC.D3(snsStarListUIC);
        if (wVarD3 != null) {
            wVarD3.F(i16);
        }
        if (SnsStarListUIC.D3(snsStarListUIC) != null) {
            Intent intent = new Intent(snsStarListUIC.getActivity(), (Class<?>) SnsGalleryUI.class);
            intent.putExtra("sns_gallery_userName", SnsStarListUIC.E3(snsStarListUIC));
            SnsMethodCalculate.markStartTimeMs("access$isSelf$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            boolean z17 = snsStarListUIC.f152794i;
            SnsMethodCalculate.markEndTimeMs("access$isSelf$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            intent.putExtra("sns_gallery_is_self", z17);
            intent.putExtra("sns_gallery_localId", snsId);
            SnsMethodCalculate.markStartTimeMs("access$getSnsSource$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            int i18 = snsStarListUIC.f152795m;
            SnsMethodCalculate.markEndTimeMs("access$getSnsSource$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            intent.putExtra("sns_source", i18);
            fy3.w wVarD32 = SnsStarListUIC.D3(snsStarListUIC);
            kotlin.jvm.internal.o.d(wVarD32);
            intent.putExtra("sns_gallery_st_time", wVarD32.w());
            fy3.w wVarD33 = SnsStarListUIC.D3(snsStarListUIC);
            kotlin.jvm.internal.o.d(wVarD33);
            intent.putExtra("sns_gallery_ed_time", wVarD33.s());
            intent.putExtra("key_from_scene", 4);
            SnsMethodCalculate.markStartTimeMs("access$getSnsServer$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            d6 d6Var = snsStarListUIC.f152797o;
            SnsMethodCalculate.markEndTimeMs("access$getSnsServer$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            if (d6Var != null) {
                String strE3 = SnsStarListUIC.E3(snsStarListUIC);
                fy3.w wVarD34 = SnsStarListUIC.D3(snsStarListUIC);
                kotlin.jvm.internal.o.d(wVarD34);
                d6Var.s(strE3, wVarD34.H(snsId, i17));
            }
            fy3.w wVarD35 = SnsStarListUIC.D3(snsStarListUIC);
            kotlin.jvm.internal.o.d(wVarD35);
            SnsMethodCalculate.markStartTimeMs("getFixPosition", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
            int i19 = wVarD35.C;
            SnsMethodCalculate.markEndTimeMs("getFixPosition", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
            intent.putExtra("sns_gallery_position", i19);
            intent.putExtra("INTENT_ALBUM_COMMENT_SESSION_ID", SnsStarListUIC.B3(snsStarListUIC));
            intent.putExtra("INTENT_STAR_LIST", true);
            snsStarListUIC.getActivity().startActivityForResult(intent, 1);
        }
        gx3.y0.f256936a.a(snsInfoG);
        SnsMethodCalculate.markEndTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
    }

    @Override // fy3.v
    public void e(int i16, String snsId, int i17) {
        SnsMethodCalculate.markStartTimeMs("onSignClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        cy3.e eVar = cy3.e.f206849a;
        SnsInfo snsInfoG = eVar.g(com.tencent.mm.plugin.sns.storage.r2.n(snsId));
        if (snsInfoG == null) {
            SnsMethodCalculate.markEndTimeMs("onSignClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
            return;
        }
        SnsStarListUIC snsStarListUIC = this.f329927j;
        if (SnsStarListUIC.D3(snsStarListUIC) != null) {
            fy3.w wVarD3 = SnsStarListUIC.D3(snsStarListUIC);
            if (wVarD3 != null) {
                wVarD3.F(i16);
            }
            if (snsInfoG.field_type == 15) {
                Intent intent = new Intent(snsStarListUIC.getActivity(), (Class<?>) SnsGalleryUI.class);
                intent.putExtra("sns_gallery_userName", SnsStarListUIC.E3(snsStarListUIC));
                SnsMethodCalculate.markStartTimeMs("access$isSelf$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                boolean z16 = snsStarListUIC.f152794i;
                SnsMethodCalculate.markEndTimeMs("access$isSelf$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                intent.putExtra("sns_gallery_is_self", z16);
                intent.putExtra("sns_gallery_localId", snsId);
                SnsMethodCalculate.markStartTimeMs("access$getSnsSource$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                int i18 = snsStarListUIC.f152795m;
                SnsMethodCalculate.markEndTimeMs("access$getSnsSource$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                intent.putExtra("sns_source", i18);
                fy3.w wVarD32 = SnsStarListUIC.D3(snsStarListUIC);
                intent.putExtra("sns_gallery_st_time", wVarD32 != null ? Integer.valueOf(wVarD32.w()) : null);
                fy3.w wVarD33 = SnsStarListUIC.D3(snsStarListUIC);
                intent.putExtra("sns_gallery_ed_time", wVarD33 != null ? Integer.valueOf(wVarD33.s()) : null);
                intent.putExtra("sns_video_scene", 4);
                intent.putExtra("key_from_scene", 4);
                SnsMethodCalculate.markStartTimeMs("access$getSnsServer$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                d6 d6Var = snsStarListUIC.f152797o;
                SnsMethodCalculate.markEndTimeMs("access$getSnsServer$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                if (d6Var != null) {
                    String strE3 = SnsStarListUIC.E3(snsStarListUIC);
                    fy3.w wVarD34 = SnsStarListUIC.D3(snsStarListUIC);
                    kotlin.jvm.internal.o.d(wVarD34);
                    d6Var.s(strE3, wVarD34.H(snsId, i17));
                }
                fy3.w wVarD35 = SnsStarListUIC.D3(snsStarListUIC);
                kotlin.jvm.internal.o.d(wVarD35);
                SnsMethodCalculate.markStartTimeMs("getFixPosition", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                int i19 = wVarD35.C;
                SnsMethodCalculate.markEndTimeMs("getFixPosition", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                intent.putExtra("sns_gallery_position", i19);
                intent.putExtra("INTENT_ALBUM_COMMENT_SESSION_ID", SnsStarListUIC.B3(snsStarListUIC));
                intent.putExtra("INTENT_STAR_LIST", true);
                snsStarListUIC.getActivity().startActivityForResult(intent, 1);
            } else {
                Intent intent2 = new Intent();
                intent2.setClass(snsStarListUIC.getActivity(), SnsCommentDetailUI.class);
                intent2.putExtra("INTENT_TALKER", snsInfoG.getUserName());
                intent2.putExtra("INTENT_NEED_RPT_FEED", true);
                intent2.putExtra("INTENT_SNS_LOCAL_ID", eVar.j(snsInfoG));
                intent2.putExtra("INTENT_ALBUM_COMMENT_SESSION_ID", SnsStarListUIC.B3(snsStarListUIC));
                intent2.putExtra("INTENT_STAR_LIST", true);
                AppCompatActivity activity = snsStarListUIC.getActivity();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/SnsStarListUIC$initData$1", "onSignClick", "(ILjava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activity.startActivity((Intent) arrayList.get(0));
                ie0.a.f(activity, "com/tencent/mm/plugin/sns/SnsStarListUIC$initData$1", "onSignClick", "(ILjava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        gx3.y0.f256936a.a(snsInfoG);
        SnsMethodCalculate.markEndTimeMs("onSignClick", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$1");
    }
}
