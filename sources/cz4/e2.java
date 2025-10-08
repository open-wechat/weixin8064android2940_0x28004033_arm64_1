package cz4;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g2 f207100d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(g2 g2Var) {
        super(1);
        this.f207100d = g2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bundle bundle;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it instanceof TextView) {
            g2 g2Var = this.f207100d;
            AppCompatActivity activity = g2Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((k2) d05.z.f207384a.a(activity).a(k2.class)).B3();
            Object tag = ((TextView) it).getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) tag).intValue();
            if (!d3.E4(g2Var.f207113f)) {
                iIntValue++;
            }
            switch (iIntValue) {
                case 0:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSearchMemberDetail", null);
                    Intent intent = new Intent();
                    intent.putExtra("from_scene", 1);
                    intent.putExtra("RoomInfo_Id", g2Var.f207113f);
                    intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, g2Var.getActivity().getResources().getString(R.string.ic8));
                    oq4.l.u(g2Var.getActivity(), "com.tencent.mm.chatroom.ui.SeeMemberRecordUI", intent, null);
                    break;
                case 1:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSearchDateDetail", null);
                    Intent intent2 = new Intent();
                    intent2.putExtra("detail_username", g2Var.f207113f);
                    oq4.l.u(g2Var.getActivity(), "com.tencent.mm.chatroom.ui.SelectDateUI", intent2, null);
                    break;
                case 2:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSeeImageVideoHistory", null);
                    Intent intent3 = new Intent();
                    intent3.putExtra("kintent_talker", g2Var.f207113f);
                    intent3.putExtra("key_media_type", 1);
                    intent3.putExtra("key_gallery_enter_scene", 4);
                    intent3.setClass(g2Var.getActivity(), MediaHistoryGalleryUI.class);
                    intent3.addFlags(67108864);
                    g2Var.getActivity().startActivityForResult(intent3, 1);
                    break;
                case 3:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSeeFileHistory", null);
                    Intent intent4 = new Intent();
                    intent4.putExtra("kintent_talker", g2Var.f207113f);
                    intent4.putExtra("key_media_type", 2);
                    bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(g2Var.getActivity(), new Pair[0]).toBundle();
                    intent4.putExtra("detail_user_dismiss", g2Var.f207114g);
                    bz4.a.f18829a.h(9, 1);
                    oq4.l.u(g2Var.getActivity(), "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent4, bundle);
                    break;
                case 4:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSeeUrlHistory", null);
                    Intent intent5 = new Intent();
                    intent5.putExtra("kintent_talker", g2Var.f207113f);
                    intent5.putExtra("key_media_type", 3);
                    bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(g2Var.getActivity(), new Pair[0]).toBundle();
                    bz4.a.f18829a.h(9, 2);
                    intent5.putExtra("detail_user_dismiss", g2Var.f207114g);
                    oq4.l.u(g2Var.getActivity(), "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent5, bundle);
                    break;
                case 5:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSeeUrlHistory", null);
                    Intent intent6 = new Intent();
                    intent6.putExtra("kintent_talker", g2Var.f207113f);
                    intent6.putExtra("key_media_type", 4);
                    bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(g2Var.getActivity(), new Pair[0]).toBundle();
                    bz4.a.f18829a.h(9, 3);
                    intent6.putExtra("detail_user_dismiss", g2Var.f207114g);
                    oq4.l.u(g2Var.getActivity(), "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent6, bundle);
                    break;
                case 6:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSeePayHistory", null);
                    Intent intent7 = new Intent();
                    intent7.putExtra("kintent_talker", g2Var.f207113f);
                    intent7.putExtra("key_media_type", 5);
                    bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(g2Var.getActivity(), new Pair[0]).toBundle();
                    bz4.a.f18829a.h(9, 4);
                    intent7.putExtra("detail_user_dismiss", g2Var.f207114g);
                    oq4.l.u(g2Var.getActivity(), "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent7, bundle);
                    break;
                case 7:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSeeAppBrandHistory", null);
                    Intent intent8 = new Intent();
                    intent8.putExtra("kintent_talker", g2Var.f207113f);
                    intent8.putExtra("key_media_type", 6);
                    bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(g2Var.getActivity(), new Pair[0]).toBundle();
                    bz4.a.f18829a.h(9, 5);
                    intent8.putExtra("detail_user_dismiss", g2Var.f207114g);
                    oq4.l.u(g2Var.getActivity(), "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent8, bundle);
                    break;
                case 8:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSeeFinderFeedHistory", null);
                    Intent intent9 = new Intent();
                    intent9.putExtra("kintent_talker", g2Var.f207113f);
                    bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(g2Var.getActivity(), new Pair[0]).toBundle();
                    intent9.putExtra("detail_user_dismiss", g2Var.f207114g);
                    oq4.l.u(g2Var.getActivity(), "com.tencent.mm.ui.chatting.gallery.FinderFeedHistoryListUI", intent9, bundle);
                    break;
                case 9:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSeeShopAndProductHistory", null);
                    Intent intent10 = new Intent();
                    intent10.putExtra("kintent_talker", g2Var.f207113f);
                    intent10.putExtra("key_media_type", 102);
                    bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(g2Var.getActivity(), new Pair[0]).toBundle();
                    bz4.a.f18829a.h(9, 8);
                    intent10.putExtra("detail_user_dismiss", g2Var.f207114g);
                    oq4.l.u(g2Var.getActivity(), "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent10, bundle);
                    break;
                case 10:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "onSeeGiftHistory", null);
                    Intent intent11 = new Intent();
                    intent11.putExtra("kintent_talker", g2Var.f207113f);
                    intent11.putExtra("key_media_type", 103);
                    bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(g2Var.getActivity(), new Pair[0]).toBundle();
                    bz4.a.f18829a.h(9, 9);
                    intent11.putExtra("detail_user_dismiss", g2Var.f207114g);
                    oq4.l.u(g2Var.getActivity(), "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent11, bundle);
                    break;
            }
        }
        return oh5.f0.f319900a;
    }
}
